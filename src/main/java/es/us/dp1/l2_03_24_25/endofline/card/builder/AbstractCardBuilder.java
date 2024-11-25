package es.us.dp1.l2_03_24_25.endofline.card.builder;

import java.time.LocalDateTime;

import es.us.dp1.l2_03_24_25.endofline.card.RawCard;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.user.User;

public abstract class AbstractCardBuilder implements CardBuilder {

    protected Match match;

    protected User player;

    protected Integer x;

    protected Integer y;

    protected Integer rotation;

    protected LocalDateTime placedDate;

    protected RawCard rawCard;

    @Override
    public CardBuilder withMatch(Match match) {
        this.match = match;
        return this;
    }

    @Override
    public CardBuilder withPlayer(User player) {
        this.player = player;
        return this;
    }

    @Override
    public CardBuilder withX(Integer x) {
        this.x = x;
        return this;
    }

    @Override
    public CardBuilder withY(Integer y) {
        this.y = y;
        return this;
    }

    @Override
    public CardBuilder withRotation(Integer rotation) {
        this.rotation = rotation;
        return this;
    }

    @Override
    public CardBuilder withPlacedDate(LocalDateTime placedDate) {
        this.placedDate = placedDate;
        return this;
    }

    @Override
    public CardBuilder withRawCard(RawCard rawCard) {
        this.rawCard = rawCard;
        return this;
    }
    
}
