package es.us.dp1.l2_03_24_25.endofline.card.builder;

import java.util.Map;
import java.util.Set;

import org.jpatterns.gof.BuilderPattern;
import org.springframework.stereotype.Component;

import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;

@Component
@BuilderPattern.Director(participants = { Card.class, CooperativoCardBuilder.class, BattleRoyaleCardBuilder.class })
public class CardBuilderDirector {

    Map<MatchMode, CardBuilder> builders = Map.of(MatchMode.BATTLEROYALE, new BattleRoyaleCardBuilder(),
            MatchMode.COOPERATIVO, new CooperativoCardBuilder());

    public CardBuilder ofType(MatchMode type) {
        if (!builders.containsKey(type))
            throw new IllegalArgumentException("Unsupported match type: " + type);
        return builders.get(type);
    }

    public Set<MatchMode> getSupportedMatchModes() {
        return builders.keySet();
    }

}
