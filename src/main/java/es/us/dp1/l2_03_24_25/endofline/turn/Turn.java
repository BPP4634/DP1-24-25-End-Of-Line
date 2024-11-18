package es.us.dp1.l2_03_24_25.endofline.turn;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import es.us.dp1.l2_03_24_25.endofline.model.BaseEntity;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Turn extends BaseEntity {

    public Turn(Integer energy, LocalDateTime startTime, LocalDateTime endTime, User turnOf, User nextPlayer) {
        this.energy=energy;
        this.startTime=startTime;
        this.endTime=endTime;
        this.turnOf=turnOf;
        this.nextPlayer=nextPlayer;
    }

    @NotNull
    Integer energy;

    @CreationTimestamp
    LocalDateTime startTime;

    LocalDateTime endTime;

    @NotNull
    @ManyToOne
    User turnOf;

    @NotNull
    @ManyToOne
    User nextPlayer;

}
