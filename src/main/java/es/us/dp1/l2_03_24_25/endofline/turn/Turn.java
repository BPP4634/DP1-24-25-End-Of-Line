package es.us.dp1.l2_03_24_25.endofline.turn;

import java.util.Date;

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

    @NotNull
    Integer energy;

    @NotNull
    @CreationTimestamp
    Date startTime;

    Date endTime;

    @NotNull
    @ManyToOne
    User turnOf;

    @NotNull
    @ManyToOne
    User nextPlayer;

}
