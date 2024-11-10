package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

public interface MatchRepository extends CrudRepository<Match, Integer> {
    Optional<Match> findByPlayersIdAndEndDateIsNull(Integer id);
}
