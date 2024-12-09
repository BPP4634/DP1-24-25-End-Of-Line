package es.us.dp1.l2_03_24_25.endofline.user;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Integer> {

	List<User> findAll(Pageable pageable);

	Optional<User> findByUsername(String username);

	Boolean existsByUsername(String username);

	Optional<User> findById(Integer id);

	@Query("SELECT u FROM User u WHERE u.authority.authority = :auth")
	Iterable<User> findAllByAuthority(String auth);

	// @Query("DELETE FROM Player o WHERE o.user.id = :userId")
	// @Modifying
	// void deletePlayerRelation(int userId);
}
