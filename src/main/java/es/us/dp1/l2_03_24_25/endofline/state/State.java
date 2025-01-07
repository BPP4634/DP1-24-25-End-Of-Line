package es.us.dp1.l2_03_24_25.endofline.state;

import java.time.LocalDateTime;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.model.BaseEntity;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "states")
public class State extends BaseEntity{

    public State(){}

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
    @ManyToOne(fetch = FetchType.EAGER)
    User player;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    Match match;

    @Enumerated(EnumType.STRING)
    EnergyType energyType;

    @NotNull
    Boolean hasReloadedHand = false;
    
}
