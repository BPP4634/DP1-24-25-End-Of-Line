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
	List<User> findAllNoFollowingUsers(Integer userId, Pageable pageable);

	@Query("SELECT u.friends FROM User u WHERE u.id = :userId")
	List<User> findAllFriends(Integer userId, Pageable pageable);

	@Query("SELECT u.friends FROM User u INNER JOIN u.friends f WHERE u.id = :userId AND f.online")
	List<User> findAllFriendsOnline(Integer userId, Pageable pageable);

	@Query("SELECT u.friendRequests FROM User u WHERE u.id = :userId")
	List<User> findAllFriendRequests(Integer userId, Pageable pageable);

	// @Query("DELETE FROM Player o WHERE o.user.id = :userId")
	// @Modifying
	// void deletePlayerRelation(int userId);
}
