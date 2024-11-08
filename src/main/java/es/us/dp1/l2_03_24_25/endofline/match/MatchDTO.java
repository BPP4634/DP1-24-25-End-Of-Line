package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.Date;
import java.util.List;

import es.us.dp1.l2_03_24_25.endofline.user.User;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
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

    String winner;

    String creator;

    List<String> players;

    public MatchDTO() {
    }

    public MatchDTO(Match m) {
        this.id = m.getId();
        this.name = m.getName();
        this.startDate = m.getStartDate();
        this.endDate = m.getEndDate();
        this.mode = m.getMode();
        this.status = m.calculateStatus();
        this.maxPlayers = m.getMaxPlayers();
        this.winner = m.getWinner() != null ? m.getWinner().getUsername() : null;
        this.creator = m.getCreator() != null ? m.getCreator().getUsername() : null;
        this.players = m.getPlayers().stream().map(User::getUsername).toList();
    }
}
