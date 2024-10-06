package es.us.dp1.l2_03_24_25.endofline.match;

import org.springframework.data.jpa.repository.Query;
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

    @Query("SELECT m from Match m")
    Iterable<MatchWithUsername> findAllWithUsername();

}