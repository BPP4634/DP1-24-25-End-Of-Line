package es.us.dp1.l2_03_24_25.endofline.board;


import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.card.CardRepository;
import es.us.dp1.l2_03_24_25.endofline.card.RawCard;
import es.us.dp1.l2_03_24_25.endofline.card.RawCardRepository;

@Service
public class BoardService {

    CardRepository cardRepository;

    RawCardRepository rawCardRepository;

    BoardRepository boardRepository;

    @Autowired
    public BoardService(BoardRepository boardRepository, CardRepository cardRepository, RawCardRepository rawCardRepository) {
        this.cardRepository=cardRepository;
        this.rawCardRepository=rawCardRepository;
        this.boardRepository=boardRepository;
    }

    @Transactional
    public Board initialBoard(Integer numPlayers) {
        RawCard initial = rawCardRepository.findById(9).get();
        List<Card> cards = new ArrayList<>();
        switch (numPlayers) {
            case 2: 
                cards.add(new Card("j1",3,2,0,initial));
                cards.add(new Card("j2",3,4,0,initial));
                break;
            case 3: 
                cards.add(new Card("j1",3,2,1,initial));
                cards.add(new Card("j2",3,4,3,initial));
                cards.add(new Card("j3",2,3,0,initial));
                break;
            case 4: 
                cards.add(new Card("j1",4,3,1,initial));
                cards.add(new Card("j2",4,5,3,initial));
                cards.add(new Card("j3",3,4,0,initial));
                cards.add(new Card("j4",5,4,2,initial));
                break;
            case 5: 
                cards.add(new Card("j1",3,3,0,initial));
                cards.add(new Card("j2",3,5,0,initial));
                cards.add(new Card("j3",5,3,2,initial));
                cards.add(new Card("j4",5,5,2,initial));
                cards.add(new Card("j5",4,6,1,initial));
                break;
            }
            return new Board(numPlayers,cards);
        }


}
