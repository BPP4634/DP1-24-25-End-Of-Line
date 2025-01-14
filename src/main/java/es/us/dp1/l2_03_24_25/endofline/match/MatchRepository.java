package es.us.dp1.l2_03_24_25.endofline.match;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import es.us.dp1.l2_03_24_25.endofline.user.User;

public interface MatchRepository extends CrudRepository<Match, Integer> {

    Page<Match> findAll(Pageable pageable);

    @Query("SELECT m FROM Match m WHERE size(m.matchGuests) = 0 OR :user MEMBER OF m.matchGuests OR :authorityId=1")
    Page<Match> findAllByAuthority(Pageable pageable, User user, Integer authorityId);

    @Query("SELECT m FROM Match m WHERE m.endDate IS NULL AND :userId IN (SELECT p.id FROM m.players p) AND :userId NOT IN (SELECT l.id FROM m.losers l)")
    Optional<Match> findByPlayersIdAndNotLosersIdAndEndDateIsNull(Integer userId);

    @Query("SELECT m FROM Match m WHERE m.endDate IS NULL AND (size(m.matchGuests) = 0 OR :user MEMBER OF m.matchGuests OR :authorityId=1)")
    Page<Match> findByEndDateIsNull(User user, Pageable pageable, Integer authorityId);

    @Query("SELECT m FROM Match m WHERE m.endDate IS NOT NULL AND (size(m.matchGuests) = 0 OR :user MEMBER OF m.matchGuests OR :authorityId=1)")
    Page<Match> findByEndDateIsNotNull(User user, Pageable pageable, Integer authorityId);

    Page<Match> findByStartDateIsNotNull(Pageable pageable);

    List<Match> findByCreatorIdAndEndDateIsNotNull(Integer userId, Pageable pageable);

    @Query("SELECT m FROM Match m WHERE m.endDate IS NOT NULL AND :userId IN (SELECT p.id FROM m.players p)")
    List<Match> findAllMatchesPlayedByUser(Integer userId, Pageable pageable);

    @Query("SELECT m FROM Match m WHERE :userId IN (SELECT p.id FROM m.players p)")
    List<Match> findAllMatchesOfUser(Integer userId, Pageable pageable);

    @Query("SELECT m FROM Match m WHERE size(m.players) = m.maxPlayers AND m.startDate IS NULL AND m.endDate IS NULL AND (size(m.matchGuests) = 0 OR :user MEMBER OF m.matchGuests)")
    Page<Match> findByStatusComplete(User user, Pageable pageable);

    @Query("SELECT m FROM Match m WHERE size(m.players) < m.maxPlayers AND m.startDate IS NULL AND m.endDate IS NULL AND (size(m.matchGuests) = 0 OR :user MEMBER OF m.matchGuests)")
    Page<Match> findByStatusWaiting(User user, Pageable pageable);

    @Query("SELECT m FROM Match m WHERE m.startDate IS NOT NULL AND m.endDate IS NULL AND (:user MEMBER OF m.matchGuests OR :authorityId=1 OR (size(m.matchGuests) = 0 AND (SELECT COUNT(p)"+
        "FROM m.players p WHERE :user MEMBER OF p.friends)=size(m.players)) OR :user MEMBER OF m.players)")
    Page<Match> findWatchable(User user, Pageable pageable, Integer authorityId);

    @Query("SELECT m FROM Match m WHERE :user MEMBER OF m.matchGuests")
    Page<Match> findInvitations(User user, Pageable pageable);

    @Query("SELECT AVG(size(m.players)) FROM Match m WHERE m.startDate IS NOT NULL")
    Double findAvgNumberOfPlayersInMatch();

    @Query("SELECT AVG(size(m.players)) FROM Match m WHERE m.mode=BATTLEROYALE AND m.startDate IS NOT NULL")
    Double findAvgNumberOfPlayersInBattleRoyale();

    @Query("SELECT AVG(size(m.players)) FROM Match m WHERE m.mode=COOPERATIVE AND m.startDate IS NOT NULL")
    Double findAvgNumberOfPlayersInCooperative();

}
