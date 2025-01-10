package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.Date;
import java.util.List;

import es.us.dp1.l2_03_24_25.endofline.user.LimitedUserDTO;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class MatchDTO {

    @Id
    Integer id;

    @NotNull
    String name;

    @NotNull
    MatchMode mode;

    MatchStatus status;

    @NotNull
    Integer maxPlayers;

    @Size(max = 4)
    List<LimitedUserDTO> winners;

    LimitedUserDTO creator;

    List<LimitedUserDTO> players;

    Integer round;

    Integer turn;

    List<LimitedUserDTO> matchOrder;

    List<LimitedUserDTO> losers;

    List<LimitedUserDTO> matchGuests;

    Date startDate;

    public MatchDTO(Match m) {
        this.id = m.getId();
        this.name = m.getName();
        this.mode = m.getMode();
        this.status = m.getStatus();
        this.maxPlayers = m.getMaxPlayers();
        this.winners = m.getWinners().stream().map(u -> new LimitedUserDTO(u)).toList();
        this.creator = m.getCreator() != null ? new LimitedUserDTO(m.getCreator()) : null;
        this.players = m.getPlayers().stream().map(u -> new LimitedUserDTO(u)).toList();
        this.round = m.getRound();
        this.turn = m.getTurn();
        this.matchOrder = m.getMatchOrder().stream().map(u -> new LimitedUserDTO(u)).toList();
        this.losers = m.getLosers().stream().map(u -> new LimitedUserDTO(u)).toList();
        this.matchGuests = m.getMatchGuests().stream().map(u -> new LimitedUserDTO(u)).toList();
        this.startDate = m.getStartDate();
    }
}
