package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface MatchRepository extends CrudRepository<Match, Integer> {
    Optional<Match> findByPlayersIdAndEndDateIsNull(Integer id);

    List<Match> findByEndDateIsNull();

    List<Match> findByEndDateIsNotNull();

    List<Match> findByStartDateIsNotNull();

    List<Match> findByCreatorIdAndEndDateIsNotNull(Integer userId);

    @Query("SELECT m FROM Match m WHERE m.endDate IS NOT NULL AND :userId IN (SELECT p.id FROM m.players p)")
    List<Match> findAllMatchesPlayedByUser(Integer userId);

    @Query("SELECT m FROM Match m WHERE size(m.players) = m.maxPlayers AND m.startDate IS NULL AND m.endDate IS NULL")
    List<Match> findByStatusCompleto();

    @Query("SELECT m FROM Match m WHERE size(m.players) < m.maxPlayers AND m.startDate IS NULL AND m.endDate IS NULL")
    List<Match> findByStatusEsperando();

    @Query("SELECT m FROM Match m WHERE m.startDate IS NOT NULL AND m.endDate IS NULL OR (size(m.players) = m.maxPlayers AND m.startDate IS NULL AND m.endDate IS NULL)")
    List<Match> findWatchable();

}
