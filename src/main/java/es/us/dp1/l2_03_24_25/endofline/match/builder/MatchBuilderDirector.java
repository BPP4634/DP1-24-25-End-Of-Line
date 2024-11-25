package es.us.dp1.l2_03_24_25.endofline.match.builder;

import java.util.Map;
import java.util.Set;

import org.jpatterns.gof.BuilderPattern;
import org.springframework.stereotype.Component;

import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;

@Component
@BuilderPattern.Director(participants = {Match.class, CooperativoMatchBuilder.class, BattleRoyaleMatchBuilder.class})
public class MatchBuilderDirector {

    Map<MatchMode, MatchBuilder> builders = Map.of(MatchMode.BATTLEROYALE, new BattleRoyaleMatchBuilder(),
                                                    MatchMode.COOPERATIVO, new CooperativoMatchBuilder());

    public MatchBuilder ofType(MatchMode type) {
        if (!builders.containsKey(type))
            throw new IllegalArgumentException("Unsupported match type: " + type);
        return builders.get(type);
    }

    public Set<MatchMode> getSupportedMatchModes() {
        return builders.keySet();
    }
}
