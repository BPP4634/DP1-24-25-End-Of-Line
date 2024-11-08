package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface MatchRepository extends CrudRepository<Match, Integer> {
	@Query("SELECT m FROM Match m WHERE m.endDate IS NULL AND :playerId IN (SELECT p.id FROM m.players p)")
	List<Match> findMatchActuallyPlayingByPlayerId(Integer playerId);
}
