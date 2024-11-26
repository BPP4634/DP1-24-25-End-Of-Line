package es.us.dp1.l2_03_24_25.endofline.card;

import java.time.LocalDateTime;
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
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@Service
public class CardService {

    CardRepository cardRepository;

    RawCardRepository rawCardRepository;

    CardBuilderDirector builder;

    @Autowired
    public CardService(CardRepository cardRepository, RawCardRepository rawCardRepository,
            CardBuilderDirector builder) {
        this.cardRepository = cardRepository;
        this.rawCardRepository = rawCardRepository;
        this.builder = builder;
    }

    @Transactional(readOnly = true)
    public List<Card> getAll() {
        return cardRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Card getLastCardPlaced(Integer matchId, Integer playerId) {
        return cardRepository.findLastCardPlacedOfPlayer(matchId, playerId);
    }

    @Transactional(readOnly = true)
    public List<Card> getAllCardsPlaced(Integer matchId) {
        return cardRepository.findAllCardsPlacedOfMatch(matchId);
    }

    @Transactional
    public void chargeHand(Match match, User player) {
        for (long i = cardRepository.findNumberOfCardsNotPlacedOfPlayer(player.getId()); i < 5; i++) {
            Random r = new Random();
            Card c = new Card();
            c.setMatch(match);
            c.setPlayer(player);
            RawCard rc = new RawCard();
            rc.setId(1 + r.nextInt(8));
            c.setRawCard(rc);
            cardRepository.save(c);
        }
    }

    @Transactional
    public void validateTurn(List<Card> cards, Card lastPlacedCard, List<Card> allCardsPlaced,
            Integer maxNumberOfCardsToPlaceByRound, Integer boardSize) {
        Boolean isValidTurn = false;
        Collections.sort(cards, Comparator.comparing(Card::getPlacedDate));
        if (cards.size() <= maxNumberOfCardsToPlaceByRound) {
            for (Card card : cards) {
                Set<Integer> impossiblePositions = getImpossiblePositions(allCardsPlaced, lastPlacedCard, boardSize);
                if (impossiblePositions.size() == 4)
                    break;
                Integer realInput = (2 + card.getRotation()) % 4;
                List<Integer> outputsLastPlacedCard = lastPlacedCard.getRawCard().getOutputs();
                for (Integer output : outputsLastPlacedCard) {
                    Integer realOutput = (lastPlacedCard.getRotation() + output) % 4;
                    Boolean harmonize = Math.abs(realOutput - realInput) == 2;
                    if (harmonize && !impossiblePositions.contains(realOutput)) {
                        switch (realOutput) {
                            case 0:
                                isValidTurn = card.getX() == lastPlacedCard.getX()
                                        && card.getY() == inBoard(lastPlacedCard.getY() - 1, boardSize);
                                break;
                            case 1:
                                isValidTurn = card.getX() == inBoard(lastPlacedCard.getX() + 1, boardSize)
                                        && card.getY() == lastPlacedCard.getY();
                                break;
                            case 2:
                                isValidTurn = card.getX() == lastPlacedCard.getX()
                                        && card.getY() == inBoard(lastPlacedCard.getY() + 1, boardSize);
                                break;
                            default:
                                isValidTurn = card.getX() == inBoard(lastPlacedCard.getX() - 1, boardSize)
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
        for (int i = 0; i < numPlayers; i++) {
            cardRepository.save(builder.ofType(mode).withMatch(match).withPlayer(players.get(i)).withRawCard(initial)
                    .build(numPlayers, i));
        }

        /*
         * switch (numPlayers) {
         * // TODO: case 1 no existe, solo está para pruebas
         * case 1:
         * cardRepository.save(new Card(match, players.get(0), 3, 3, 0, initial,
         * actualDateTime));
         * break;
         * case 2:
         * cardRepository.save(new Card(match, players.get(0), 3, 2, 0, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(1), 3, 4, 0, initial,
         * actualDateTime));
         * break;
         * case 3:
         * cardRepository.save(new Card(match, players.get(0), 3, 2, 3, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(1), 3, 4, 1, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(2), 2, 3, 0, initial,
         * actualDateTime));
         * break;
         * case 4:
         * cardRepository.save(new Card(match, players.get(0), 4, 3, 3, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(1), 4, 5, 1, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(2), 3, 4, 0, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(3), 5, 4, 2, initial,
         * actualDateTime));
         * break;
         * case 5:
         * cardRepository.save(new Card(match, players.get(0), 3, 3, 0, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(1), 3, 5, 0, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(2), 5, 3, 2, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(3), 5, 5, 2, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(4), 4, 6, 1, initial,
         * actualDateTime));
         * break;
         * case 6:
         * cardRepository.save(new Card(match, players.get(0), 5, 3, 3, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(1), 4, 4, 0, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(2), 4, 6, 0, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(3), 6, 4, 2, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(4), 6, 6, 2, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(5), 5, 7, 1, initial,
         * actualDateTime));
         * break;
         * case 7:
         * cardRepository.save(new Card(match, players.get(0), 5, 4, 3, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(1), 3, 4, 0, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(2), 3, 6, 0, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(3), 4, 7, 1, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(4), 6, 7, 1, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(5), 7, 6, 2, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(6), 7, 4, 2, initial,
         * actualDateTime));
         * break;
         * case 8:
         * cardRepository.save(new Card(match, players.get(0), 7, 4, 3, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(1), 5, 4, 3, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(2), 4, 5, 0, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(3), 4, 7, 0, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(4), 5, 8, 1, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(5), 7, 8, 1, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(6), 8, 7, 2, initial,
         * actualDateTime));
         * cardRepository.save(new Card(match, players.get(7), 8, 5, 2, initial,
         * actualDateTime));
         * break;
         * }
         */
    }

}
