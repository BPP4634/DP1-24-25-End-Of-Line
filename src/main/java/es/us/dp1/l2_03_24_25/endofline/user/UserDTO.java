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

    Integer matchesSpectated;

    Integer totalEnergyUsed;

    Integer totalCardsPlaced;

    Long totalPlayTime;

    Long recordGameTime;

    Set<String> friends;

    Set<String> friendRequests;

    Boolean online;

    public UserDTO(User u) {
        this.id = u.getId();
        this.username = u.getUsername();
        this.authority = u.getAuthority();
        this.matchesWon = u.getMatchesWon();
        this.matchesPlayed = u.getMatchesPlayed();
        this.matchesLost = u.getMatchesLost();
        this.matchesSpectated = u.getMatchesSpectated()!=null?u.getMatchesSpectated().size():0;
        this.totalEnergyUsed = u.getTotalEnergyUsed();
        this.totalCardsPlaced = u.getTotalCardsPlaced();
        this.totalPlayTime = u.getTotalPlayTime();
        this.recordGameTime = u.getRecordGameTime() != null? u.getRecordGameTime():Long.MAX_VALUE;
        this.friends = u.getFriends() != null ? u.getFriends().stream().map(f->f.getUsername()).collect(Collectors.toSet()) : null;
        this.friendRequests = u.getFriendRequests() != null ? u.getFriendRequests().stream().map(f->f.getUsername()).collect(Collectors.toSet()) : null;
        this.online = u.getOnline() != null ? u.getOnline() : null;
    }
}
