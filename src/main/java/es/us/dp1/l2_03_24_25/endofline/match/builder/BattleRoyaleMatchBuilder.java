package es.us.dp1.l2_03_24_25.endofline.match.builder;

import java.util.List;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;

@BuilderPattern.ConcreteBuilder(participants = {Match.class})
public class BattleRoyaleMatchBuilder extends AbstractMatchBuilder {

    @Override
    public Match build() {
        Match match = new Match();
        match.setName(name);
        match.setMode(MatchMode.BATTLEROYALE);
        match.setCreator(creator);
        match.setPlayers(List.of(creator));
        match.setMatchGuests(matchGuests);
        match.setMaxPlayers(maxPlayers);
        match.setIsOpenToAll(isOpenToAll);
        return match;
    }
}
