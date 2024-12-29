package es.us.dp1.l2_03_24_25.endofline.match.builder;

import java.util.List;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@BuilderPattern.Builder
public interface MatchBuilder {

    MatchBuilder withName(String name);

    MatchBuilder withCreator(User creator);

    MatchBuilder withPlayers(List<User> players);

    MatchBuilder withMatchGuests(List<User> matchGuests);

    MatchBuilder withMaxPlayers(Integer maxPlayers);

    MatchBuilder withIsOpenToAll(Boolean isOpenToAll);

    Match build();
}
