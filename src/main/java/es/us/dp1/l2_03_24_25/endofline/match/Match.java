package es.us.dp1.l2_03_24_25.endofline.match;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

import es.us.dp1.l2_03_24_25.endofline.model.NamedEntity;
import es.us.dp1.l2_03_24_25.endofline.turn.Turn;
import es.us.dp1.l2_03_24_25.endofline.user.User;

import org.hibernate.annotations.CreationTimestamp;

@Getter
@Setter
@Entity
@Table(name = "matches")
public class Match extends NamedEntity {

    // @NotNull si se pone da fallo
    @CreationTimestamp
    Date startDate;

    @Column(insertable = false)
    Date endDate;

    @NotNull
    @Enumerated(EnumType.STRING)
    MatchGameMode gamemode;

    @Enumerated(EnumType.STRING)
    MatchStatus status;

    @NotNull
    Integer maxPlayers;

    @Column(insertable = false)
    @Enumerated(EnumType.STRING)
    BoardSize boardSize;

    @ManyToOne
    User winner;

    // @NotNull si se pone da fallo
    @ManyToOne
    User creator;

    @ManyToMany
    List<User> players;

    @ManyToMany
    List<User> losers; 

    @OneToMany
    List<Turn> turnFrom;
    
    /*
    
    javi -> he intentado sacar esto para el frontend pero no sé por qué no me deja, y en el frontend lo he obtenido directamente de la lista players

    @Transient
    public Integer numPlayers(List<User> players) {
        return players.size();
    }
     */
}
