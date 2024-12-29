package es.us.dp1.l2_03_24_25.endofline.card.builder;

import java.time.LocalDateTime;
import java.util.List;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.card.RawCard;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@BuilderPattern.Builder
public interface InterfaceCardBuilder {

    InterfaceCardBuilder withMatch(Match match);

    InterfaceCardBuilder withPlayer(User player);

    InterfaceCardBuilder withX(Integer x);

    InterfaceCardBuilder withY(Integer y);

    InterfaceCardBuilder withRotation(Integer rotation);

    InterfaceCardBuilder withPlacedDate(LocalDateTime placedDate);

    InterfaceCardBuilder withRawCard(RawCard rawCard);

    List<Card> buildBoard(Integer numPlayers, List<User> players);

    Card build();
}
