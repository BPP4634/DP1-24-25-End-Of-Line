package es.us.dp1.l2_03_24_25.endofline.match.builder;

import java.util.List;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@BuilderPattern.Builder
public interface InterfaceMatchBuilder {

    InterfaceMatchBuilder withName(String name);

    InterfaceMatchBuilder withCreator(User creator);

    InterfaceMatchBuilder withPlayers(List<User> players);

    InterfaceMatchBuilder withMatchGuests(List<User> matchGuests);

    InterfaceMatchBuilder withMaxPlayers(Integer maxPlayers);

    InterfaceMatchBuilder withIsOpenToAll(Boolean isOpenToAll);

    InterfaceMatchBuilder withMode(MatchMode mode);

    Match build();
}
