package es.us.dp1.l2_03_24_25.endofline.match.builder;

import java.util.List;

import es.us.dp1.l2_03_24_25.endofline.user.User;

public abstract class AbstractMatchBuilder implements MatchBuilder {

    protected String name;

    protected User creator;

    protected List<User> players;

    protected List<User> matchGuests;

    protected Integer maxPlayers;

    protected Boolean isOpenToAll;

    @Override
    public MatchBuilder withName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public MatchBuilder withCreator(User creator) {
        this.creator = creator;
        return this;
    }

    @Override
    public MatchBuilder withPlayers(List<User> players) {
        this.players = players;
        return this;
    }

    @Override
    public MatchBuilder withMatchGuests(List<User> matchGuests) {
        this.matchGuests = matchGuests;
        return this;
    }

    @Override
    public MatchBuilder withMaxPlayers(Integer maxPlayers) {
        this.maxPlayers = maxPlayers;
        return this;
    }

    @Override
    public MatchBuilder withIsOpenToAll(Boolean isOpenToAll) {
        this.isOpenToAll = isOpenToAll;
        return this;
    }

}
