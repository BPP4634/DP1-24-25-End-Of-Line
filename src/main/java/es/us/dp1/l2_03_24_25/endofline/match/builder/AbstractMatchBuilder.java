package es.us.dp1.l2_03_24_25.endofline.match.builder;

import java.util.List;

import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
import es.us.dp1.l2_03_24_25.endofline.user.User;

public abstract class AbstractMatchBuilder implements InterfaceMatchBuilder {

    protected String name;

    protected User creator;

    protected List<User> players;

    protected List<User> matchGuests;

    protected Integer maxPlayers;

    protected Boolean isOpenToAll;

    protected MatchMode mode;

    @Override
    public InterfaceMatchBuilder withName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public InterfaceMatchBuilder withCreator(User creator) {
        this.creator = creator;
        return this;
    }

    @Override
    public InterfaceMatchBuilder withPlayers(List<User> players) {
        this.players = players;
        return this;
    }

    @Override
    public InterfaceMatchBuilder withMatchGuests(List<User> matchGuests) {
        this.matchGuests = matchGuests;
        return this;
    }

    @Override
    public InterfaceMatchBuilder withMaxPlayers(Integer maxPlayers) {
        this.maxPlayers = maxPlayers;
        return this;
    }

    @Override
    public InterfaceMatchBuilder withIsOpenToAll(Boolean isOpenToAll) {
        this.isOpenToAll = isOpenToAll;
        return this;
    }

    @Override
    public InterfaceMatchBuilder withMode(MatchMode mode) {
        this.mode = mode;
        return this;
    }

}
