package es.us.dp1.l2_03_24_25.endofline.player;

import java.beans.Transient;
import java.util.List;

import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.model.Person;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Player extends Person {
    @OneToOne
    User user;

    @ManyToMany
    List<Match> matches;

    @Transient
    public List<Match> matchesWon(List<Match> matches) {
        return matches.stream().filter(t->t.getCreator().getId().equals(this.getUser().getId())).toList();
    }
}
