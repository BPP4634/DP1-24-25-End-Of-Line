package es.us.dp1.lx_xy_24_25.your_game_name.match;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

import es.us.dp1.lx_xy_24_25.your_game_name.model.BaseEntity;
import es.us.dp1.lx_xy_24_25.your_game_name.user.User;

@Getter
@Setter
@Entity
@Table(name = "match")
public class Match extends BaseEntity {

    @Column(nullable = false)
    String matchName;

    //El startDate debería de autocrearse con la fecha actual, pero no sé hacerlo
    @Column(insertable = false)
    Date startDate;

    @Column(insertable = false)
    Date endDate;

    @Column(insertable = false)
    String winner;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    MatchStatus status;

    @Column(nullable = false)
    Integer maxPlayers;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    MatchGamemode gamemode;

    @ManyToOne(optional = false)
    User creator;

}
