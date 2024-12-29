package es.us.dp1.l2_03_24_25.endofline.card.builder;

import java.time.LocalDateTime;

import es.us.dp1.l2_03_24_25.endofline.card.RawCard;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.user.User;

public abstract class AbstractCardBuilder implements InterfaceCardBuilder {

    protected Match match;

    protected User player;

    protected Integer x;

    protected Integer y;

    protected Integer rotation;

    protected LocalDateTime placedDate;

    protected RawCard rawCard;

    @Override
    public InterfaceCardBuilder withMatch(Match match) {
        this.match = match;
        return this;
    }

    @Override
    public InterfaceCardBuilder withPlayer(User player) {
        this.player = player;
        return this;
    }

    @Override
    public InterfaceCardBuilder withX(Integer x) {
        this.x = x;
        return this;
    }

    @Override
    public InterfaceCardBuilder withY(Integer y) {
        this.y = y;
        return this;
    }

    @Override
    public InterfaceCardBuilder withRotation(Integer rotation) {
        this.rotation = rotation;
        return this;
    }

    @Override
    public InterfaceCardBuilder withPlacedDate(LocalDateTime placedDate) {
        this.placedDate = placedDate;
        return this;
    }

    @Override
    public InterfaceCardBuilder withRawCard(RawCard rawCard) {
        this.rawCard = rawCard;
        return this;
    }
    
}
