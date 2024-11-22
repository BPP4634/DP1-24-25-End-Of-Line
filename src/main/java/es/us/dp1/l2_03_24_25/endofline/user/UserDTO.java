package es.us.dp1.l2_03_24_25.endofline.user;

import java.util.List;

import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDTO {

    @Id
    Integer id;

    String username;

    Authorities authority;

    Integer matchesWon;

    Integer matchesPlayed;

    Integer matchesLost;

    List<UserDTO> friends;

    public UserDTO() {

    }

    public UserDTO(User u) {
        this.id = u.getId();
        this.username = u.getUsername();
        this.authority = u.getAuthority();
        this.matchesWon = u.getMatchesWon();
        this.matchesPlayed = u.getMatchesPlayed();
        this.matchesLost = u.getMatchesLost();
        this.friends = u.getFriends().stream().map(f -> new UserDTO(f)).toList();
    }
}
