package es.us.dp1.l2_03_24_25.endofline.match.builder;

import org.jpatterns.gof.BuilderPattern;
import org.springframework.stereotype.Component;

import es.us.dp1.l2_03_24_25.endofline.match.Match;

@Component
@BuilderPattern.Director(participants = {Match.class, MatchBuilder.class})
public class MatchBuilderDirector {

    public InterfaceMatchBuilder getBuilder() {
        return new MatchBuilder();
    }

}