package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.Date;
import java.util.List;

import es.us.dp1.l2_03_24_25.endofline.user.LimitedUserDTO;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class LimitedMatchDTO {
    @Id
    Integer id;

    @NotNull
    String name;

    @NotNull
    MatchMode mode;

    MatchStatus status;

    @NotNull
    Integer maxPlayers;

    List<LimitedUserDTO> players;

    LimitedUserDTO creator;

    List<LimitedUserDTO> matchGuests;

    Date startDate;

    public LimitedMatchDTO(Match m) {
        this.id = m.getId();
        this.name = m.getName();
        this.mode = m.getMode();
        this.status = m.getStatus();
        this.maxPlayers = m.getMaxPlayers();
        this.creator = m.getCreator() != null ? new LimitedUserDTO(m.getCreator()) : null;
        this.players = m.getPlayers().stream().map(u -> new LimitedUserDTO(u)).toList();
        this.matchGuests = m.getMatchGuests().stream().map(u -> new LimitedUserDTO(u)).toList();
        this.startDate = m.getStartDate();
    }
}
