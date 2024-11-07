package es.us.dp1.l2_03_24_25.endofline.match;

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

    @NotNull
    @CreationTimestamp
    Date startDate;

    Date endDate;

    @NotNull
    @Enumerated(EnumType.STRING)
    MatchMode mode;

    @Transient
    MatchStatus status;

    @NotNull
    Integer maxPlayers;

    @ManyToOne
    User winner;

    @NotNull
    @ManyToOne
    User creator;

    @ManyToMany
    List<User> players;

    @OneToMany
    List<Turn> turnFrom;
}
