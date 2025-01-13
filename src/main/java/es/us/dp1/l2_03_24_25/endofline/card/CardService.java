package es.us.dp1.l2_03_24_25.endofline.card;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.card.builder.CardBuilderDirector;
import es.us.dp1.l2_03_24_25.endofline.exceptions.AccessDeniedException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.InvalidCardException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.InvalidStateException;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.state.EnergyType;
import es.us.dp1.l2_03_24_25.endofline.state.State;
import es.us.dp1.l2_03_24_25.endofline.state.StateService;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@Service
public class CardService {

    CardRepository cardRepository;

    RawCardRepository rawCardRepository;

    StateService stateService;

    CardBuilderDirector builder;

    @Autowired
    public CardService(CardRepository cardRepository, RawCardRepository rawCardRepository, StateService stateService,
            CardBuilderDirector builder) {
        this.cardRepository = cardRepository;
        this.rawCardRepository = rawCardRepository;
        this.stateService = stateService;
        this.builder = builder;
    }

    @Transactional(readOnly = true)
    public Card getLastCardPlaced(Match match, User player, Boolean ultima) {
        Card card;
        List<Card> allCardsPlacedOfPlayer = cardRepository.findAllCardsPlacedOfPlayer(match.getId(), player.getId());
        Integer chosenCard = allCardsPlacedOfPlayer.size() - 1;
        if (!ultima) {
            card = allCardsPlacedOfPlayer.get(chosenCard - 1);
        } else {
            card = allCardsPlacedOfPlayer.get(chosenCard);
        }
        return card;
    }

    @Transactional(readOnly = true)
    public List<Card> getAllCards(Match match, Boolean placed) {
        List<Card> cards;
        if (placed) {
            cards = cardRepository.findAllCardsPlacedOfMatch(match.getId());
        } else {
            cards = cardRepository.findAllCardsNotPlacedOfMatch(match.getId());
        }
        return cards;
    }

    @Transactional(readOnly = true)
    public List<Card> getAllCardsOfPlayer(Match match, User user, Boolean placed) {
        List<Card> cards;
        if (placed) {
            cards = cardRepository.findAllCardsPlacedOfPlayer(match.getId(), user.getId());
        } else {
            cards = cardRepository.findAllCardsNotPlacedOfPlayer(match.getId(), user.getId());
        }
        return cards;
    }

    @Transactional(readOnly = true)
    public List<Card> getAllCardsOfPlayer(Match match, User user) {
        return cardRepository.findByMatchIdAndPlayerId(match.getId(),user.getId());
    }

    @Transactional(readOnly = true)
    public List<Card> getAllCardsOfPlayer(User user) {
        return cardRepository.findByPlayerId(user.getId());
    }

    @Transactional(readOnly = true)
    public void saveCard(Card card) {
        cardRepository.save(card);
    }

    @Transactional
    public void chargeHand(Match match, User player) {
        for (long i = cardRepository.findNumberOfCardsNotPlacedOfPlayer(match.getId(), player.getId()); i < 5; i++) {
            createNewCard(match, player);
        }
    }

    @Transactional
    public List<Card> initialHandCard(Match match) {
        List<Card> result = new ArrayList<>();
        for (User player : match.getPlayers()) {
            Card c = createNewCard(match, player);
            result.add(c);
        }
        return result;
    }

    @Transactional
    public Card createNewCard(Match match, User player) {
        Random r = new Random();
        Integer rcId = 1 + r.nextInt(8);
        RawCard rc = rawCardRepository.findById(rcId).get();
        Card card = cardRepository
                .save(builder.getBuilder().withMatch(match).withPlayer(player).withRawCard(rc).build());
        return card;
    }

    @Transactional(rollbackFor = { AccessDeniedException.class, InvalidCardException.class })
    public Boolean validateTurn(List<Card> cards, Match match, User player) {
        List<Card> allCardsPlaced = getAllCards(match, true);
        State state = stateService.getTurnOfPlayer(match, player);
        Boolean ultima = true;
        if (state.getEnergyType() != null && state.getEnergyType().equals(EnergyType.REVERSE)) {
            ultima = false;
            state.setEnergyType(null);
        }
        Card lastPlacedCard = getLastCardPlaced(match, player, ultima);
        Integer boardSize = match.getBoardSize();
        LocalDateTime tiempoMaximo = state.getStartTime().plusSeconds(60);
        LocalDateTime tiempoReal = LocalDateTime.now();
        Integer maxNumberOfCardsToPlace = match.getMaxNumberOfCardsToPlaceByRound();
        maxNumberOfCardsToPlace = stateService.validateSelectedEnergy(state, maxNumberOfCardsToPlace);
        Boolean isValidTurn = false;
        Boolean playerInMatchIsOwnerOfNewCards = cards.stream()
                .allMatch(c -> c.getMatch().getId().equals(match.getId())
                        && c.getPlayer().getId().equals(player.getId()));
        cards = cards.stream().sorted(Comparator.comparing(Card::getPlacedDate)).toList();
        if (playerInMatchIsOwnerOfNewCards) {
            if (cards.size() <= maxNumberOfCardsToPlace) {
                for (Card c : cards) {
                    Card card = findExistingCard(c);
                    Integer desp = 1;
                    isValidTurn = calculateValidTurnWithThisCard(card, allCardsPlaced, lastPlacedCard, boardSize, desp,
                            isValidTurn, player);
                    if (!isValidTurn && state.getEnergyType() != null
                            && state.getEnergyType().equals(EnergyType.JUMP_TEAMMATE)) {
                        desp = 2;
                        isValidTurn = calculateValidTurnWithThisCard(card, allCardsPlaced, lastPlacedCard, boardSize,
                                desp, isValidTurn, player);
                    }
                    if (isValidTurn) {
                        cardRepository.save(card);
                        lastPlacedCard = card;
                        isValidTurn = (cards.indexOf(c) == cards.size() - 1 && isValidTurn) ? true : false;
                        if (desp == 2) {
                            state.setEnergyType(null);
                        }
                    } else {
                        throw new InvalidCardException(
                                player.getUsername() + "'s card could not be placed in " + match.getName() + " match");
                    }
                }
                Integer rot = lastPlacedCard.getRotation();
                if (cards.size() < maxNumberOfCardsToPlace &&
                        !tiempoReal.isAfter(tiempoMaximo) &&
                        !getImpossiblePositions(allCardsPlaced, lastPlacedCard, boardSize, 1)
                                .containsAll(lastPlacedCard.getRawCard().getOutputs().stream()
                                        .map(o -> (rot + o) % 4).collect(Collectors.toSet()))) {
                    throw new InvalidCardException(
                            player.getUsername() + "has not placed enough cards in " + match.getName() + " match");
                }
            } else {
                throw new InvalidCardException(
                        player.getUsername() + " placed more cards than allowed in " + match.getName() + " match");
            }
        } else {
            throw new AccessDeniedException(
                    player.getUsername() + "does not own these cards in " + match.getName() + " match");
        }
        return isValidTurn;
    }

    private Boolean calculateValidTurnWithThisCard(Card card, List<Card> allCardsPlaced, Card lastPlacedCard,
            Integer boardSize, Integer desp, Boolean isValidTurn, User player) {
        Set<Integer> impossiblePositions = new HashSet<>();
        if (desp == 1) {
            impossiblePositions = getImpossiblePositions(allCardsPlaced, lastPlacedCard, boardSize, desp);
        } else {
            List<Card> allCardsPlacedOfSameColor = allCardsPlaced.stream()
                    .filter(e -> !e.getPlayer().getId().equals(player.getId())
                            && e.getColor().equals(lastPlacedCard.getColor()))
                    .collect(Collectors.toList());
            impossiblePositions = getImpossiblePositionsCooperative(allCardsPlaced, allCardsPlacedOfSameColor,
                    lastPlacedCard, boardSize);
        }
        if (impossiblePositions.size() == 4)
            return isValidTurn;
        Integer realInput = (2 + card.getRotation()) % 4;
        List<Integer> outputsLastPlacedCard = lastPlacedCard.getRawCard().getOutputs();
        for (Integer output : outputsLastPlacedCard) {
            Integer realOutput = (lastPlacedCard.getRotation() + output) % 4;
            Boolean harmonize = Math.abs(realOutput - realInput) == 2;
            if (harmonize && !impossiblePositions.contains(realOutput)) {
                switch (realOutput) {
                    case 0:
                        isValidTurn = card.getX() == lastPlacedCard.getX()
                                && card.getY() == inBoard(lastPlacedCard.getY() - desp, boardSize);
                        break;
                    case 1:
                        isValidTurn = card.getX() == inBoard(lastPlacedCard.getX() + desp, boardSize)
                                && card.getY() == lastPlacedCard.getY();
                        break;
                    case 2:
                        isValidTurn = card.getX() == lastPlacedCard.getX()
                                && card.getY() == inBoard(lastPlacedCard.getY() + desp, boardSize);
                        break;
                    default:
                        isValidTurn = card.getX() == inBoard(lastPlacedCard.getX() - desp, boardSize)
                                && card.getY() == lastPlacedCard.getY();
                        break;
                }
            }
            if (isValidTurn) {
                break;
            }
        }
        return isValidTurn;
    }

    private Integer inBoard(Integer coor, Integer boardSize) {
        if (coor >= boardSize) {
            coor -= boardSize;
        } else if (coor < 0) {
            coor += boardSize;
        }
        return coor;
    }

    @Transactional(rollbackFor = InvalidCardException.class)
    public Card findExistingCard(Card card) {
        Card result = null;
        Card savedCard = cardRepository.findById(card.getId()).orElse(null);
        if (savedCard != null) {
            result = savedCard;
            result.setX(card.getX());
            result.setY(card.getY());
            result.setRotation(card.getRotation());
            result.setPlacedDate(card.getPlacedDate());
        } else {
            throw new InvalidCardException("The card does not exist");
        }
        return result;
    }

    public Set<Integer> getImpossiblePositions(List<Card> allCardsPlaced, Card lastPlacedCard, Integer boardSize,
            Integer desp) {
        Set<Integer> impossiblePositions = new HashSet<>();
        Integer posX = lastPlacedCard.getX();
        Integer posY = lastPlacedCard.getY();
        for (Card placed : allCardsPlaced) {
            if (placed.getX() == posX && placed.getY() == inBoard(posY - desp, boardSize)) {
                impossiblePositions.add(0);
            } else if (placed.getX() == inBoard(posX + desp, boardSize) && placed.getY() == posY) {
                impossiblePositions.add(1);
            } else if (placed.getX() == posX && placed.getY() == inBoard(posY + desp, boardSize)) {
                impossiblePositions.add(2);
            } else if (placed.getX() == inBoard(posX - desp, boardSize) && placed.getY() == posY) {
                impossiblePositions.add(3);
            }
        }
        return impossiblePositions;
    }

    public Set<Integer> getImpossiblePositionsCooperative(List<Card> allCardsPlaced,
            List<Card> allCardsPlacedOfSameColor, Card lastPlacedCard, Integer boardSize) {
        Set<Integer> possiblePositions = getImpossiblePositions(allCardsPlacedOfSameColor, lastPlacedCard, boardSize,
                1);
        Set<Integer> impossiblePositions = getImpossiblePositions(allCardsPlaced, lastPlacedCard, boardSize, 2);
        possiblePositions.removeAll(impossiblePositions);
        Set<Integer> res = new HashSet<>(List.of(0, 1, 2, 3));
        res.removeAll(possiblePositions);
        return res;
    }

    @Transactional
    public void initialCards(Match match, List<User> players) {
        Integer numPlayers = players.size();
        RawCard initial = rawCardRepository.findById(9).get();
        cardRepository
                .saveAll(builder.getBuilder().withMatch(match).withRawCard(initial).buildBoard(numPlayers, players));
    }

    @Transactional(rollbackFor = InvalidStateException.class)
    public void changeFirstCards(Match match, User player) {
        List<Card> cards = cardRepository.findAllCardsNotPlacedOfPlayer(match.getId(), player.getId());
        State state = stateService.getTurnOfPlayer(match, player);
        if (state.getHasReloadedHand().equals(false) && match.getRound() == 1) {
            cardRepository.deleteAll(cards);
            state.setHasReloadedHand(true);
            stateService.saveState(state);
            chargeHand(match, player);
        } else {
            throw new InvalidStateException(player.getUsername()
                    + " can only change your first cards once in the first round of " + match.getName() + " match");
        }

    }

}
