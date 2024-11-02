package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

interface MatchWithUsername {
    String getId();

    String getName();

    MatchStatus getStatus();

    MatchGameMode getGamemode();

    User getCreator();

    interface User {
        String getUsername();
    }
}

public interface MatchRepository extends CrudRepository<Match, Integer> {

    List<Match> findAll();

}