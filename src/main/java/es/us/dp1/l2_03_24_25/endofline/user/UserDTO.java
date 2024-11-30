package es.us.dp1.l2_03_24_25.endofline.user;

import java.util.Set;
import java.util.stream.Collectors;

import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserDTO {

    @Id
    Integer id;

    String username;

    Authorities authority;

    Integer matchesWon;

    Integer matchesPlayed;

    Integer matchesLost;

    Set<String> friends;

    Set<String> friendRequests;

    public UserDTO(User u) {
        this.id = u.getId();
        this.username = u.getUsername();
        this.authority = u.getAuthority();
        this.matchesWon = u.getMatchesWon();
        this.matchesPlayed = u.getMatchesPlayed();
        this.matchesLost = u.getMatchesLost();
        this.friends = u.getFriends().stream().map(f->f.getUsername()).collect(Collectors.toSet());
        this.friendRequests = u.getFriendRequests().stream().map(f->f.getUsername()).collect(Collectors.toSet());
    }
}
