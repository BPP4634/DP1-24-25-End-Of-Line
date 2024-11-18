package es.us.dp1.l2_03_24_25.endofline.turn;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import es.us.dp1.l2_03_24_25.endofline.card.CardRepository;

@Service
public class TurnService {
    
    TurnRepository turnRepository;
    CardRepository cardRepository;

    @Autowired
    public TurnService(TurnRepository turnRepository, CardRepository cardRepository) {
        this.turnRepository=turnRepository;
        this.cardRepository=cardRepository;
    }

}
