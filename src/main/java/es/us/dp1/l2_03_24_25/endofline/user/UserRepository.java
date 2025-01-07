package es.us.dp1.l2_03_24_25.endofline.user;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Integer> {

	Page<User> findAll(Pageable pageable);

	Optional<User> findByUsername(String username);

	Boolean existsByUsername(String username);

	Optional<User> findById(Integer id);

	@Query("SELECT u FROM User u WHERE u.authority.authority = :auth")
	Iterable<User> findAllByAuthority(String auth);

	@Query("SELECT u FROM User u WHERE u.id != :userId AND u NOT IN (SELECT f FROM User us INNER JOIN us.friends f WHERE us.id = :userId)")
	Page<User> findAllNoFollowingUsers(Integer userId, Pageable pageable);

	@Query("SELECT u.friends FROM User u WHERE u.id = :userId")
	Page<User> findAllFriends(Integer userId, Pageable pageable);

	@Query("SELECT f FROM User u INNER JOIN u.friends f WHERE u.id = :userId AND f.online")
	Page<User> findAllFriendsOnline(Integer userId, Pageable pageable);

	@Query("SELECT u.friendRequests FROM User u WHERE u.id = :userId")
	Page<User> findAllFriendRequests(Integer userId, Pageable pageable);

	@Query("SELECT MAX(u.matchesPlayed) FROM User u")
	Integer findMaxMatchesPlayedByPlayer();

	@Query("SELECT u.username FROM User u WHERE u.matchesPlayed = (SELECT MAX(u2.matchesPlayed) FROM User u2)")
	List<String> findPlayersThatPlayedMoreMatches();

	@Query("SELECT MAX(u.matchesWon) FROM User u")
	Integer findMaxMatchesWonByPlayer();

	@Query("SELECT u.username FROM User u WHERE u.matchesWon = (SELECT MAX(u2.matchesWon) FROM User u2)")
	List<String> findPlayersThatWonMoreMatches();

	@Query("SELECT MAX(u.totalCardsPlaced) FROM User u")
	Integer findMaxCardsPlacedByPlayer();

	@Query("SELECT u.username FROM User u WHERE u.totalCardsPlaced = (SELECT MAX(u2.totalCardsPlaced) FROM User u2)")
	List<String> findPlayersThatPlacedMoreCards();

	@Query("SELECT SUM(u.totalPlayTime) FROM User u")
    Long findTotalPlayTimeByPlayers();

	@Query("SELECT MAX(u.totalPlayTime) FROM User u")
    Long findMaxPlayTimeByPlayers();

	@Query("SELECT u.username FROM User u WHERE u.totalPlayTime = (SELECT MAX(u2.totalPlayTime) FROM User u2)")
	List<String> findPlayersThatPlayedMoreTime();

	@Query("SELECT MAX(u.recordGameTime) FROM User u")
    Long findMinTimeByPlayerInOneMatch();

	@Query("SELECT u.username FROM User u WHERE u.recordGameTime = (SELECT MAX(u2.recordGameTime) FROM User u2)")
	List<String> findPlayersThatPlayedFaster();

	@Query("SELECT u FROM User u WHERE u.matchesPlayed>0 ORDER BY u.matchesPlayed DESC")
	List<User> findOrderByMatchesPlayedDesc();

	@Query("SELECT u FROM User u WHERE u.matchesWon>0 ORDER BY u.matchesWon DESC")
	List<User> findOrderByMatchesWonDesc();

	// @Query("DELETE FROM Player o WHERE o.user.id = :userId")
	// @Modifying
	// void deletePlayerRelation(int userId);
}
