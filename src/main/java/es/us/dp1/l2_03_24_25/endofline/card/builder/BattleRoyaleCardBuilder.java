package es.us.dp1.l2_03_24_25.endofline.card.builder;

import java.time.LocalDateTime;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.l2_03_24_25.endofline.card.Card;

@BuilderPattern.ConcreteBuilder(participants = { Card.class })
public class BattleRoyaleCardBuilder extends AbstractCardBuilder {

    @Override
    public Card build(Integer numPlayers, Integer i) {
        Card card = new Card();
        card.setMatch(match);
        card.setPlayer(player);
        card.setPlacedDate(LocalDateTime.now());
        card.setRawCard(rawCard);
        initializeCard(card, numPlayers, i);
        return card;
    }

    private void initializeCard(Card card, Integer numPlayers, Integer i) {
        switch (numPlayers) {
            // TODO: case 1 no existe, solo está para pruebas
            case 1:
                card.setY(3);
                card.setX(3);
                card.setRotation(0);
                break;
            case 2:
                if (i == 0) {
                    card.setY(3);
                    card.setX(2);
                    card.setRotation(0);
                } else if (i == 1) {
                    card.setY(3);
                    card.setX(4);
                    card.setRotation(0);
                }
                break;
            case 3:
                if (i == 0) {
                    card.setY(3);
                    card.setX(2);
                    card.setRotation(3);
                } else if (i == 1) {
                    card.setY(3);
                    card.setX(4);
                    card.setRotation(1);
                } else if (i == 2) {
                    card.setY(2);
                    card.setX(3);
                    card.setRotation(0);
                }
                break;
            case 4:
                if (i == 0) {
                    card.setY(4);
                    card.setX(3);
                    card.setRotation(3);
                } else if (i == 1) {
                    card.setY(4);
                    card.setX(5);
                    card.setRotation(1);
                } else if (i == 2) {
                    card.setY(3);
                    card.setX(4);
                    card.setRotation(0);
                } else if (i == 3) {
                    card.setY(5);
                    card.setX(4);
                    card.setRotation(2);
                }
                break;
            case 5:
                if (i == 0) {
                    card.setY(3);
                    card.setX(3);
                    card.setRotation(0);
                } else if (i == 1) {
                    card.setY(3);
                    card.setX(5);
                    card.setRotation(0);
                } else if (i == 2) {
                    card.setY(5);
                    card.setX(3);
                    card.setRotation(2);
                } else if (i == 3) {
                    card.setY(5);
                    card.setX(5);
                    card.setRotation(2);
                } else if (i == 4) {
                    card.setY(4);
                    card.setX(6);
                    card.setRotation(1);
                }
                break;
            case 6:
                if (i == 0) {
                    card.setY(5);
                    card.setX(3);
                    card.setRotation(3);
                } else if (i == 1) {
                    card.setY(4);
                    card.setX(4);
                    card.setRotation(0);
                } else if (i == 2) {
                    card.setY(4);
                    card.setX(6);
                    card.setRotation(0);
                } else if (i == 3) {
                    card.setY(6);
                    card.setX(4);
                    card.setRotation(2);
                } else if (i == 4) {
                    card.setY(6);
                    card.setX(6);
                    card.setRotation(2);
                } else if (i == 5) {
                    card.setY(5);
                    card.setX(7);
                    card.setRotation(1);
                }
                break;
            case 7:
                if (i == 0) {
                    card.setY(5);
                    card.setX(4);
                    card.setRotation(3);
                } else if (i == 1) {
                    card.setY(3);
                    card.setX(4);
                    card.setRotation(0);
                } else if (i == 2) {
                    card.setY(3);
                    card.setX(6);
                    card.setRotation(0);
                } else if (i == 3) {
                    card.setY(4);
                    card.setX(7);
                    card.setRotation(1);
                } else if (i == 4) {
                    card.setY(6);
                    card.setX(7);
                    card.setRotation(1);
                } else if (i == 5) {
                    card.setY(7);
                    card.setX(6);
                    card.setRotation(2);
                } else if (i == 6) {
                    card.setY(7);
                    card.setX(4);
                    card.setRotation(2);
                }
                break;
            case 8:
                if (i == 0) {
                    card.setY(7);
                    card.setX(4);
                    card.setRotation(3);
                } else if (i == 1) {
                    card.setY(5);
                    card.setX(4);
                    card.setRotation(3);
                } else if (i == 2) {
                    card.setY(4);
                    card.setX(5);
                    card.setRotation(0);
                } else if (i == 3) {
                    card.setY(4);
                    card.setX(7);
                    card.setRotation(0);
                } else if (i == 4) {
                    card.setY(5);
                    card.setX(8);
                    card.setRotation(1);
                } else if (i == 5) {
                    card.setY(7);
                    card.setX(8);
                    card.setRotation(1);
                } else if (i == 6) {
                    card.setY(8);
                    card.setX(7);
                    card.setRotation(2);
                } else if (i == 7) {
                    card.setY(8);
                    card.setX(5);
                    card.setRotation(2);
                }
                break;
        }
    }

}
