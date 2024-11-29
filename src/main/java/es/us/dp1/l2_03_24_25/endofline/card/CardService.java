package es.us.dp1.l2_03_24_25.endofline.card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.card.builder.CardBuilderDirector;
import es.us.dp1.l2_03_24_25.endofline.exceptions.InvalidCardException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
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
    public List<Card> getAll() {
        return (List<Card>) cardRepository.findAll();
    }

    @Transactional(readOnly = true)
	public Card findCardById(Integer id) {
		return cardRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Card", "id", id));
	}

    @Transactional(readOnly = true)
    public Card getLastCardPlaced(Match match, User player) {
        Card card;
        State state = stateService.getTurnOfPlayer(match, player);
        EnergyType energyType = state.getEnergyType();
        if (energyType != null && energyType.equals(EnergyType.REVERSE)) {
            card = cardRepository.findPenultimateCardPlacedOfPlayer(match.getId(), player.getId());
            state.setEnergyType(null);
        } else {
            card = cardRepository.findLastCardPlacedOfPlayer(match.getId(), player.getId());
        }
        return card;
    }

    @Transactional(readOnly = true)
    public List<Card> getAllCardsPlaced(Integer matchId) {
        return cardRepository.findAllCardsPlacedOfMatch(matchId);
    }

    @Transactional(readOnly = true)
    public List<Card> getAllCards(Integer matchId, Boolean placed, String orderBy) {
        List<Card> cards;
        if (placed) {
            cards = cardRepository.findAllCardsPlacedOfMatch(matchId);
        } else {
            cards = cardRepository.findAllCardsNotPlacedOfMatch(matchId);
        }
        return cards;
    }

    @Transactional(readOnly = true)
    public List<Card> getAllCardsOfPlayer(Integer matchId, Integer userId, Boolean placed, String orderBy) {
        List<Card> cards;
        if (placed) {
            cards = cardRepository.findAllCardsPlacedOfPlayer(matchId, userId);
        } else {
            cards = cardRepository.findAllCardsNotPlacedOfPlayer(matchId, userId);
        }
        return cards;
    }

    @Transactional(readOnly = true)
    public List<Card> getAllCardsNotPlacedOrderByParam(Integer matchId, String orderBy) {
        return cardRepository.findAllCardsNotPlacedOfMatch(matchId);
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

    private Card createNewCard(Match match, User player) {
        Random r = new Random();
        MatchMode mode = match.getMode();
        Integer rcId = 1 + r.nextInt(8);
        RawCard rc = rawCardRepository.findById(rcId).get();
        Card card = cardRepository
                .save(builder.ofType(mode).withMatch(match).withPlayer(player).withRawCard(rc).build());
        return card;
    }

    @Transactional
    public void validateTurn(List<Card> cards, Match match, User player) {
        List<Card> allCardsPlaced = getAllCardsPlaced(match.getId());
        Card lastPlacedCard = getLastCardPlaced(match, player);
        Integer boardSize = match.getBoardSize();
        State state = stateService.getTurnOfPlayer(match, player);
        Integer maxNumberOfCardsToPlace = match.getMaxNumberOfCardsToPlaceByRound();
        maxNumberOfCardsToPlace = stateService.validateSelectedEnergy(state, maxNumberOfCardsToPlace);
        Boolean isValidTurn = false;
        Collections.sort(cards, Comparator.comparing(Card::getPlacedDate));
        if (cards.size() <= maxNumberOfCardsToPlace) {
            for (Card card : cards) {
                if (cardDoesNotExist(card))
                    break;
                Set<Integer> impossiblePositions = getImpossiblePositions(allCardsPlaced, lastPlacedCard, boardSize);
                if (impossiblePositions.size() == 4)
                    break;
                Integer realInput = (2 + card.getRotation()) % 4;
                Integer desp = 1;
                if (state.getEnergyType() != null && state.getEnergyType().equals(EnergyType.JUMP_TEAMMATE)) {
                    // TODO: saltar al compañero en cooperativo. Habria que:
                    // -Setear desp a 2, para que mire una posicion mas alla de lo normal
                    // -Que solo ocurra el salto cuando el adyacente es del mismo color
                    // -Puede ocurrir cuando vas a colocar la primera o la segunda carta del turno,
                    // esto esta puesto
                    // como si fuera para la primera
                    // -Aplicar Metrica V3
                    // -No se, me duelen los ojos de tanto mirar la pantalla
                    // Seguramente haga falta una funcion auxiliar para esto porque va a ser un
                    // tochaco enorme
                    state.setEnergyType(null);
                }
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
                if (isValidTurn) {
                    cardRepository.save(card);
                    lastPlacedCard = card;
                } else {
                    throw new InvalidCardException();
                }
            }
        } else {
            throw new InvalidCardException();
        }
    }

    private Integer inBoard(Integer coor, Integer boardSize) {
        if (coor >= boardSize) {
            coor -= boardSize;
        } else if (coor < 0) {
            coor += boardSize;
        }
        return coor;
    }

    private Boolean cardDoesNotExist(Card card) {
        Boolean doesNotExists = true;
        Card savedCard = cardRepository.findById(card.getId()).orElse(null);
        if (savedCard != null && savedCard.getMatch().equals(card.getMatch())
                && savedCard.getPlayer().equals(card.getPlayer())
                && savedCard.getRawCard().equals(card.getRawCard())) {
            doesNotExists = true;
        }
        return doesNotExists;
    }

    public Set<Integer> getImpossiblePositions(List<Card> allCardsPlaced, Card lastPlacedCard, Integer boardSize) {
        Set<Integer> impossiblePositions = new HashSet<>();
        Integer posX = lastPlacedCard.getX();
        Integer posY = lastPlacedCard.getY();
        for (Card placed : allCardsPlaced) {
            if (placed.getX() == posX && placed.getY() == inBoard(posY - 1, boardSize)) {
                impossiblePositions.add(0);
            } else if (placed.getX() == inBoard(posX + 1, boardSize) && placed.getY() == posY) {
                impossiblePositions.add(1);
            } else if (placed.getX() == posX && placed.getY() == inBoard(posY + 1, boardSize)) {
                impossiblePositions.add(2);
            } else if (placed.getX() == inBoard(posX - 1, boardSize) && placed.getY() == posY) {
                impossiblePositions.add(3);
            }
        }
        return impossiblePositions;
    }

    @Transactional
    public void initialCards(Match match, List<User> players) {
        Integer numPlayers = players.size();
        RawCard initial = rawCardRepository.findById(9).get();
        MatchMode mode = match.getMode();
        cardRepository
                .saveAll(builder.ofType(mode).withMatch(match).withRawCard(initial).buildBoard(numPlayers, players));
    }

}
