package es.us.dp1.l2_03_24_25.endofline.match;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

import es.us.dp1.l2_03_24_25.endofline.model.BaseEntity;
import es.us.dp1.l2_03_24_25.endofline.user.User;

import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "matches")
public class Match extends BaseEntity {

    @Column(nullable = false)
    String name;

    @Column(nullable = false)
    Date startDate;

    @Column(insertable = false)
    Date endDate;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    MatchGameMode gamemode;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    MatchStatus status;

    @Column(nullable = false)
    Integer maxPlayers;

    @Column(insertable = false)
    @Enumerated(EnumType.STRING)
    BoardSize boardSize;

    @ManyToOne
    User winner;

    @ManyToOne(optional = false)
    User creator;

    @ManyToMany
    Set<User> players;

    @ManyToMany
    Set<User> losers;    
}
