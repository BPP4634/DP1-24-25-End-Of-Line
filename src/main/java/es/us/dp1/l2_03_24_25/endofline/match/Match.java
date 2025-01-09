package es.us.dp1.l2_03_24_25.endofline.match;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

import org.hibernate.annotations.Formula;

import es.us.dp1.l2_03_24_25.endofline.model.NamedEntity;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@Getter
@Setter
@Entity
@Table(name = "matches")
public class Match extends NamedEntity {

    Date startDate;

    Date endDate;

    @NotNull
    @Enumerated(EnumType.STRING)
    MatchMode mode;

    @NotNull
    Integer maxPlayers;

    @ManyToMany(fetch = FetchType.EAGER)
    @Size(max = 4)
    List<User> winners;

    @NotNull
    @ManyToOne(fetch = FetchType.EAGER)
    User creator;

    @ManyToMany(fetch = FetchType.EAGER)
    List<User> players;

    @ManyToMany(fetch = FetchType.LAZY)
    List<User> matchOrder;

    @ManyToMany(fetch = FetchType.LAZY)
    List<User> matchGuests;

    Integer round = 0;

    Integer turn = 0;

    @ManyToMany(fetch = FetchType.LAZY)
    List<User> losers;

    @Transient
    public MatchStatus getStatus() {
        MatchStatus result = null;
        if (this.endDate != null) {
            result = MatchStatus.TERMINADO;
        } else if (this.startDate != null) {
            result = MatchStatus.EMPEZADO;
        } else {
            if (this.players != null && this.players.size() == this.maxPlayers) {
                result = MatchStatus.COMPLETO;
            } else {
                result = MatchStatus.ESPERANDO;
            }
        }
        return result;
    }

    @Formula("(max_players - select count(mp.players_id) from matches_players mp where mp.match_id=id) = 0")
    Boolean joinable;

    @Formula("max_players - select count(mp.players_id) from matches_players mp where mp.match_id=id")
    Integer joinability;

    @Transient
    public Integer getBoardSize() {
        switch (players.size()) {
            case 2:
            case 3:
                return 7;
            case 4:
            case 5:
                return 9;
            case 6:
            case 7:
                return 11;
            default:
                return 13;
        }
    }

    public Integer getMaxNumberOfCardsToPlaceByRound() {
        switch (round) {
            case 1:
                return 1;
            default:
                return 2;
        }
    }
}
