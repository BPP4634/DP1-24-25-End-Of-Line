package es.us.dp1.l2_03_24_25.endofline.card.builder;

import java.time.LocalDateTime;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.l2_03_24_25.endofline.card.Card;

@BuilderPattern.ConcreteBuilder(participants = { Card.class })
public class CooperativoCardBuilder extends AbstractCardBuilder {

    @Override
    public Card build(Integer i, Integer numPlayers) {
        Card card = new Card();
        card.setMatch(match);
        card.setPlayer(player);
        card.setX(x);
        card.setY(y);
        card.setRotation(rotation);
        card.setPlacedDate(LocalDateTime.now());
        card.setRawCard(rawCard);
        return card;
    }

}
