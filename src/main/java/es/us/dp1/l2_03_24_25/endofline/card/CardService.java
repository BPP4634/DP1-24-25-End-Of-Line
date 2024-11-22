package es.us.dp1.l2_03_24_25.endofline.card;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@Service
public class CardService {

    CardRepository cardRepository;

    RawCardRepository rawCardRepository;

    @Autowired
    public CardService(CardRepository cardRepository, RawCardRepository rawCardRepository) {
        this.cardRepository=cardRepository;
        this.rawCardRepository=rawCardRepository;
    }

    @Transactional(readOnly = true)
    public List<Card> getAll(){
        return cardRepository.findAll();
    }

    @Transactional
    public void initialCards(Match match, List<User> players) {
        Integer numPlayers = players.size();
        RawCard initial = rawCardRepository.findById(9).get();
        switch (numPlayers) {
            //TODO: case 1 no existe, solo está para pruebas
            case 1:
                cardRepository.save(new Card(match, players.get(0), 3, 3, 0, initial, LocalDateTime.now()));
                break;
            case 2:
                cardRepository.save(new Card(match, players.get(0), 3, 2, 0, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(1), 3, 4, 0, initial, LocalDateTime.now()));
                break;
            case 3:
                cardRepository.save(new Card(match, players.get(0), 3, 2, 3, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(1), 3, 4, 1, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(2), 2, 3, 0, initial, LocalDateTime.now()));
                break;
            case 4:
                cardRepository.save(new Card(match, players.get(0), 4, 3, 3, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(1), 4, 5, 1, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(2), 3, 4, 0, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(3), 5, 4, 2, initial, LocalDateTime.now()));
                break;
            case 5:
                cardRepository.save(new Card(match, players.get(0), 3, 3, 0, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(1), 3, 5, 0, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(2), 5, 3, 2, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(3), 5, 5, 2, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(4), 4, 6, 1, initial, LocalDateTime.now()));
                break;
            case 6:
                cardRepository.save(new Card(match, players.get(0), 5, 3, 3, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(1), 4, 4, 0, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(2), 4, 6, 0, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(3), 6, 4, 2, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(4), 6, 6, 2, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(5), 5, 7, 1, initial, LocalDateTime.now()));
                break;
            case 7:
                cardRepository.save(new Card(match, players.get(0), 5, 4, 3, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(1), 3, 4, 0, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(2), 3, 6, 0, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(3), 4, 7, 1, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(4), 6, 7, 1, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(5), 7, 6, 2, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(6), 7, 4, 2, initial, LocalDateTime.now()));
                break;
            case 8:
                cardRepository.save(new Card(match, players.get(0), 7, 4, 3, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(1), 5, 4, 3, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(2), 4, 5, 0, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(3), 4, 7, 0, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(4), 5, 8, 1, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(5), 7, 8, 1, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(6), 8, 7, 2, initial, LocalDateTime.now()));
                cardRepository.save(new Card(match, players.get(7), 8, 5, 2, initial, LocalDateTime.now()));
                break;
        }
    }

}
