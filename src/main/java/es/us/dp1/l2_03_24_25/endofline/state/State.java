package es.us.dp1.l2_03_24_25.endofline.state;

import java.time.LocalDateTime;

import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.model.BaseEntity;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
//@Table(uniqueConstraints = {@UniqueConstraint(columnNames = {"player", "match"})})
public class State extends BaseEntity{

    public State(Integer energy, LocalDateTime startTime, User player, Match match, EnergyType energyType) {
        this.energy=energy;
        this.startTime=startTime;
        this.player=player;
        this.match=match;
        this.energyType=energyType;
    }

    @NotNull
    Integer energy;

    LocalDateTime startTime;

    @NotNull
    @ManyToOne
    User player;

    @NotNull
    @ManyToOne
    Match match;

    EnergyType energyType;
    
}
