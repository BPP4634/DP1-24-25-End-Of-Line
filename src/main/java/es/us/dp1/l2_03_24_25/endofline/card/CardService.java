package es.us.dp1.l2_03_24_25.endofline.card;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.exceptions.InvalidCardException;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@Service
public class CardService {

    CardRepository cardRepository;

    RawCardRepository rawCardRepository;

    @Autowired
    public CardService(CardRepository cardRepository, RawCardRepository rawCardRepository) {
        this.cardRepository = cardRepository;
        this.rawCardRepository = rawCardRepository;
    }

    @Transactional(readOnly = true)
    public List<Card> getAll() {
        return cardRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Card getLastCardPlaced(Integer matchId, Integer playerId) {
        return cardRepository.findLastCardPlacedOfPlayer(matchId, playerId);
    }

    @Transactional
    public void validateTurn(List<Card> cards, Card lastPlacedCard, Integer maxNumberOfCardsToPlaceByRound) {
        Boolean isValidTurn = false;
        Collections.sort(cards, Comparator.comparing(Card::getPlacedDate));
        for (Card card : cards) {
            List<Integer> outputsLastPlacedCard = lastPlacedCard.getRawCard().getOutputs();
            Integer realInput = (2 + card.getRotation()) % 4;
            for (Integer output : outputsLastPlacedCard) {
                Integer realOutput = (lastPlacedCard.getRotation() + output) % 4;
                Boolean harmonize = Math.abs(realOutput - realInput) == 2;
                if (harmonize) {
                    switch (realOutput) {
                        case 0:
                            isValidTurn = card.getX() == lastPlacedCard.getX()
                                    && card.getY() == lastPlacedCard.getY() - 1;
                            break;
                        case 1:
                            isValidTurn = card.getX() == lastPlacedCard.getX() + 1
                                    && card.getY() == lastPlacedCard.getY();
                            break;
                        case 2:
                            isValidTurn = card.getX() == lastPlacedCard.getX()
                                    && card.getY() == lastPlacedCard.getY() + 1;
                            break;
                        default:
                            isValidTurn = card.getX() == lastPlacedCard.getX() - 1
                                    && card.getY() == lastPlacedCard.getY();
                            break;
                    }
                }
                if (isValidTurn) {
                    break;
                }
            }
            if (isValidTurn && cards.size()<=maxNumberOfCardsToPlaceByRound) {
                cardRepository.save(card);
                lastPlacedCard = card;
            } else {
                throw new InvalidCardException();
            }
        }
    }

    @Transactional
    public void initialCards(Match match, List<User> players) {
        Integer numPlayers = players.size();
        RawCard initial = rawCardRepository.findById(9).get();
        LocalDateTime actualDateTime = LocalDateTime.now();
        switch (numPlayers) {
            // TODO: case 1 no existe, solo está para pruebas
            case 1:
                cardRepository.save(new Card(match, players.get(0), 3, 3, 0, initial, actualDateTime));
                break;
            case 2:
                cardRepository.save(new Card(match, players.get(0), 3, 2, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(1), 3, 4, 0, initial, actualDateTime));
                break;
            case 3:
                cardRepository.save(new Card(match, players.get(0), 3, 2, 3, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(1), 3, 4, 1, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(2), 2, 3, 0, initial, actualDateTime));
                break;
            case 4:
                cardRepository.save(new Card(match, players.get(0), 4, 3, 3, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(1), 4, 5, 1, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(2), 3, 4, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(3), 5, 4, 2, initial, actualDateTime));
                break;
            case 5:
                cardRepository.save(new Card(match, players.get(0), 3, 3, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(1), 3, 5, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(2), 5, 3, 2, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(3), 5, 5, 2, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(4), 4, 6, 1, initial, actualDateTime));
                break;
            case 6:
                cardRepository.save(new Card(match, players.get(0), 5, 3, 3, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(1), 4, 4, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(2), 4, 6, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(3), 6, 4, 2, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(4), 6, 6, 2, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(5), 5, 7, 1, initial, actualDateTime));
                break;
            case 7:
                cardRepository.save(new Card(match, players.get(0), 5, 4, 3, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(1), 3, 4, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(2), 3, 6, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(3), 4, 7, 1, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(4), 6, 7, 1, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(5), 7, 6, 2, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(6), 7, 4, 2, initial, actualDateTime));
                break;
            case 8:
                cardRepository.save(new Card(match, players.get(0), 7, 4, 3, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(1), 5, 4, 3, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(2), 4, 5, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(3), 4, 7, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(4), 5, 8, 1, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(5), 7, 8, 1, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(6), 8, 7, 2, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(7), 8, 5, 2, initial, actualDateTime));
                break;
        }
    }

}
