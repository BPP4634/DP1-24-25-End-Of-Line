package es.us.dp1.l2_03_24_25.endofline.card;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

}
