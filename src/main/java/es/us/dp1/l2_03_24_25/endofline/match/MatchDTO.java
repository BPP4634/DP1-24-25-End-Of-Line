package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.Date;
import java.util.List;

import es.us.dp1.l2_03_24_25.endofline.user.UserDTO;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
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

    Date startDate;

    Date endDate;

    @NotNull
    MatchMode mode;

    MatchStatus status;

    @NotNull
    Integer maxPlayers;

    UserDTO winner;

    UserDTO creator;

    List<UserDTO> players;

    Integer round;

    Integer turn;

    List<UserDTO> matchOrder;

    List<UserDTO> losers;

    public MatchDTO(Match m) {
        this.id = m.getId();
        this.name = m.getName();
        this.startDate = m.getStartDate();
        this.endDate = m.getEndDate();
        this.mode = m.getMode();
        this.status = m.getStatus();
        this.maxPlayers = m.getMaxPlayers();
        this.winner = m.getWinner() != null ? new UserDTO(m.getWinner()) : null;
        this.creator = m.getCreator() != null ? new UserDTO(m.getCreator()) : null;
        this.players = m.getPlayers().stream().map(u -> new UserDTO(u)).toList();
        this.round = m.getRound();
        this.turn = m.getTurn();
        this.matchOrder = m.getMatchOrder().stream().map(u -> new UserDTO(u)).toList();
        this.losers = m.getLosers().stream().map(u -> new UserDTO(u)).toList();
    }
}
