package es.us.dp1.l2_03_24_25.endofline.card.builder;

import org.jpatterns.gof.BuilderPattern;
import org.springframework.stereotype.Component;

import es.us.dp1.l2_03_24_25.endofline.card.Card;

@Component
@BuilderPattern.Director(participants = { Card.class, CardBuilder.class })
public class CardBuilderDirector {

    public InterfaceCardBuilder getBuilder() {
        return new CardBuilder();
    }

}
