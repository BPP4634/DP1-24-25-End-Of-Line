package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import es.us.dp1.l2_03_24_25.endofline.user.User;

public interface MatchRepository extends CrudRepository<Match, Integer> {

    @Query("SELECT m FROM Match m WHERE (size(m.matchGuests) = 0 OR :user MEMBER OF m.matchGuests)")
    List<Match> findAll(User user, Pageable pageable);

    Optional<Match> findByPlayersIdAndEndDateIsNull(Integer id);

    @Query("SELECT m FROM Match m WHERE m.endDate IS NULL AND (size(m.matchGuests) = 0 OR :user MEMBER OF m.matchGuests)")
    List<Match> findByEndDateIsNull(User user, Pageable pageable);

    List<Match> findByEndDateIsNotNull(Pageable pageable);

    List<Match> findByStartDateIsNotNull(Pageable pageable);

    List<Match> findByCreatorIdAndEndDateIsNotNull(Integer userId, Pageable pageable);

    @Query("SELECT m FROM Match m WHERE m.endDate IS NOT NULL AND :userId IN (SELECT p.id FROM m.players p)")
    List<Match> findAllMatchesPlayedByUser(Integer userId, Pageable pageable);

    @Query("SELECT m FROM Match m WHERE size(m.players) = m.maxPlayers AND m.startDate IS NULL AND m.endDate IS NULL AND (size(m.matchGuests) = 0 OR :user MEMBER OF m.matchGuests)")
    List<Match> findByStatusCompleto(User user, Pageable pageable);

    @Query("SELECT m FROM Match m WHERE size(m.players) < m.maxPlayers AND m.startDate IS NULL AND m.endDate IS NULL AND (size(m.matchGuests) = 0 OR :user MEMBER OF m.matchGuests)")
    List<Match> findByStatusEsperando(User user, Pageable pageable);

    @Query("SELECT m FROM Match m WHERE m.startDate IS NOT NULL AND m.endDate IS NULL OR (size(m.players) = m.maxPlayers AND m.startDate IS NULL AND m.endDate IS NULL) AND (size(m.matchGuests) = 0 OR :user MEMBER OF m.matchGuests)")
    List<Match> findWatchable(User user, Pageable pageable);

    @Query("SELECT m FROM Match m WHERE :user MEMBER OF m.matchGuests")
    List<Match> findInvitations(User user, Pageable pageable);

}
