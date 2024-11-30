package es.us.dp1.l2_03_24_25.endofline.state;

import java.time.LocalDateTime;

import es.us.dp1.l2_03_24_25.endofline.match.MatchDTO;
import es.us.dp1.l2_03_24_25.endofline.user.UserDTO;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class StateDTO {

    @Id
    Integer id;

    @NotNull
    Integer energy;

    LocalDateTime startTime;

    @NotNull
    UserDTO player;

    @NotNull
    MatchDTO match;

    EnergyType energyType;

    public StateDTO(State s) {
        this.id = s.getId();
        this.energy = s.getEnergy();
        this.startTime = s.getStartTime();
        this.player = new UserDTO(s.getPlayer());
        this.match = new MatchDTO(s.getMatch());
        this.energyType = s.getEnergyType();
    }

}
