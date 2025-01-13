package es.us.dp1.l2_03_24_25.endofline.state;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface StateRepository extends CrudRepository<State, Integer> {

    @Query("SELECT s FROM State s WHERE :matchId = s.match.id AND :playerId = s.player.id")
    Optional<State> findByMatchIdAndPlayerId(Integer matchId, Integer playerId);

    List<State> findByPlayerId(Integer playerId);
}
