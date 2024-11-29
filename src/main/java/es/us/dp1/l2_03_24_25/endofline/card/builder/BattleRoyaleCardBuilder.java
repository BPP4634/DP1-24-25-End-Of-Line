package es.us.dp1.l2_03_24_25.endofline.card.builder;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@BuilderPattern.ConcreteBuilder(participants = { Card.class })
public class BattleRoyaleCardBuilder extends AbstractCardBuilder {

    @Override
    public List<Card> buildBoard(Integer numPlayers, List<User> players) {
        List<Card> cartasIniciales = new ArrayList<>();
        List<List<Integer>> allPositions = INITIAL_POSITIONS.get(numPlayers);
        for (int i = 0; i < numPlayers; i++) {
            Card card = new Card();
            card.setMatch(match);
            card.setPlayer(players.get(i));
            card.setPlacedDate(LocalDateTime.now());
            card.setRawCard(rawCard);
            placeCard(card, allPositions, i);
            cartasIniciales.add(card);
        }
        return cartasIniciales;
    }

    @Override
    public Card build() {
        Card card = new Card();
        card.setMatch(match);
        card.setPlayer(player);
        card.setRawCard(rawCard);
        return card;
    }
    
    private final List<List<List<Integer>>> INITIAL_POSITIONS = List.of(
        List.of(),
        List.of(List.of(3,3,0)),
        List.of(List.of(3,2,0), List.of(3,4,0)),
        List.of(List.of(2,3,0), List.of(3,2,3), List.of(3,4,1)),
        List.of(List.of(3,4,0), List.of(4,3,3), List.of(4,5,1), List.of(5,4,2)),
        List.of(List.of(3,3,0), List.of(3,5,0), List.of(5,3,2), List.of(5,5,2), List.of(4,6,1)),
        List.of(List.of(4,4,0), List.of(4,6,0), List.of(5,7,1), List.of(6,4,2), List.of(6,6,2), List.of(5,3,3)),
        List.of(List.of(5,4,3), List.of(3,4,0), List.of(3,6,0), List.of(4,7,1), List.of(6,7,1), List.of(7,6,2), List.of(7,4,2)),
        List.of(List.of(5,4,3), List.of(4,5,0), List.of(4,7,0), List.of(5,8,1), List.of(7,8,1), List.of(8,7,2), List.of(8,5,2), List.of(7,4,3))
    );

    private void placeCard(Card card, List<List<Integer>> allPositions, Integer i) {
        List<Integer> position = allPositions.get(i);
        card.setY(position.get(0));
        card.setX(position.get(1));
        card.setRotation(position.get(2));
    }

}
