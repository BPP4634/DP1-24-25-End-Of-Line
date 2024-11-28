package es.us.dp1.l2_03_24_25.endofline.card.builder;

import java.time.LocalDateTime;
import java.util.List;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.card.RawCard;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@BuilderPattern.Builder
public interface CardBuilder {

    CardBuilder withMatch(Match match);

    CardBuilder withPlayer(User player);

    CardBuilder withX(Integer x);

    CardBuilder withY(Integer y);

    CardBuilder withRotation(Integer rotation);

    CardBuilder withPlacedDate(LocalDateTime placedDate);

    CardBuilder withRawCard(RawCard rawCard);

    List<Card> buildBoard(Integer numPlayers, List<User> players);

    Card build();
}
