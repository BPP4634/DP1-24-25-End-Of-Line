package es.us.dp1.l2_03_24_25.endofline.user;

import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;

//@DataJpaTest(includeFilters = @ComponentScan.Filter(Service.class))
@SpringBootTest
@AutoConfigureTestDatabase
class UserServiceTests {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthoritiesService authService;

    @Test
    @WithMockUser(username = "player1", password = "0wn3r")
    void shouldFindCurrentUser() {
        User user = this.userService.findCurrentUser();
        assertEquals("player1", user.getUsername());
    }

    @Test
    @WithMockUser(username = "prueba")
    void shouldNotFindCorrectCurrentUser() {
        assertThrows(ResourceNotFoundException.class, () -> this.userService.findCurrentUser());
    }

    @Test
    void shouldNotFindAuthenticated() {
        assertThrows(ResourceNotFoundException.class, () -> this.userService.findCurrentUser());
    }

    @Test
    void shouldFindAllUsers() {
        List<User> users = (List<User>) this.userService.findAll();
        assertEquals(25, users.size());
    }

    @Test
    void shouldFindAllUsersByPage() {
        List<User> users = this.userService.findAllByPage(PageRequest.of(0, 10));
        assertEquals(10, users.size());
    }

	@Test
	void shouldFindUsersByUsername() {
		User user = this.userService.findUserByUsername("player1");
		assertEquals("player1", user.getUsername());
	}

    @Test
    void shouldFindUsersByAuthority() {
        List<User> players = (List<User>) this.userService.findAllByAuthority("PLAYER");
        assertEquals(24, players.size());

        List<User> admins = (List<User>) this.userService.findAllByAuthority("ADMIN");
        assertEquals(1, admins.size());

        List<User> vets = (List<User>) this.userService.findAllByAuthority("VET");
        assertEquals(0, vets.size());
    }

	@Test
	void shouldNotFindUserByIncorrectUsername() {
		assertThrows(ResourceNotFoundException.class, () -> this.userService.findUserByUsername("usernotexists"));
	}

	@Test
	void shouldFindSingleUser() {
		User user = this.userService.findUserById(4);
		assertEquals("player1", user.getUsername());
	}

	@Test
	void shouldNotFindSingleUserWithBadID() {
		assertThrows(ResourceNotFoundException.class, () -> this.userService.findUserById(100));
	}

    @Test
    void shouldExistUser() {
        assertEquals(true, this.userService.existsUser("player1"));
    }

    @Test
    void shouldNotExistUser() {
        assertEquals(false, this.userService.existsUser("player10000"));
    }

	@Test
	@Transactional
	void shouldUpdateUser() {
		int idToUpdate = 1;
		String newName = "Change";
		User user = this.userService.findUserById(idToUpdate);
		user.setUsername(newName);
		userService.updateUser(user, idToUpdate);
		user = this.userService.findUserById(idToUpdate);
		assertEquals(newName, user.getUsername());
	}

    @Test
    @Transactional
    void shouldInsertUser() {
        int count = ((Collection<User>) this.userService.findAll()).size();

        User user = new User();
        user.setUsername("Sam");
        user.setPassword("password");
        user.setAuthority(authService.findByAuthority("ADMIN"));

        this.userService.saveUser(user);
        assertNotEquals(0, user.getId().longValue());
        assertNotNull(user.getId());

        int finalCount = ((Collection<User>) this.userService.findAll()).size();
        assertEquals(count + 1, finalCount);
    }

    @Test
    @Transactional
    public void shouldDeleteUser() {

        User user1 = new User();
        user1.setUsername("Pepe");
        user1.setPassword("password");
        user1.setAuthority(authService.findByAuthority("ADMIN"));

        User user2 = new User();
        user2.setUsername("Maria");
        user2.setPassword("password");
        user2.setAuthority(authService.findByAuthority("PLAYER"));
        user2.setFriends(new HashSet<>(Set.of()));

        User user3 = new User();
        user3.setUsername("Lola");
        user3.setPassword("password");
        user3.setAuthority(authService.findByAuthority("PLAYER"));
        user3.setFriends(new HashSet<>(Set.of()));

        user1.setFriendRequests(new HashSet<>());
        user1.setFriends(new HashSet<>(Set.of(user2, user3)));
        user2.setFriendRequests(new HashSet<>(Set.of(user3)));
        user2.setFriends(new HashSet<>(Set.of(user1)));
        user3.setFriendRequests(new HashSet<>());
        user3.setFriends(new HashSet<>(Set.of(user1)));

        this.userService.saveUser(user1);
        this.userService.saveUser(user2);
        this.userService.saveUser(user3);

        int count = ((Collection<User>) this.userService.findAll()).size();

        userService.deleteUser(user2.getId());

        int finalCount = ((Collection<User>) this.userService.findAll()).size();
        assertEquals(count - 1, finalCount);
    }

    // @Test
    // @Transactional
    // void shouldDeleteUserWithOwner() {
    // Integer firstCount = ((Collection<User>) userService.findAll()).size();
    // User user = new User();
    // user.setUsername("Sam");
    // user.setPassword("password");
    // Authorities auth = authService.findByAuthority("OWNER");
    // user.setAuthority(auth);
    // Owner owner = new Owner();
    // owner.setAddress("Test");
    // owner.setFirstName("Test");
    // owner.setLastName("Test");
    // owner.setPlan(PricingPlan.BASIC);
    // owner.setTelephone("999999999");
    // owner.setUser(user);
    // owner.setCity("Test");
    // this.ownerService.saveOwner(owner);
    //
    // Integer secondCount = ((Collection<User>) userService.findAll()).size();
    // assertEquals(firstCount + 1, secondCount);
    // userService.deleteUser(user.getId());
    // Integer lastCount = ((Collection<User>) userService.findAll()).size();
    // assertEquals(firstCount, lastCount);
    // }

    // @Test
    // @Transactional
    // void shouldDeleteUserWithVet() {
    // Integer firstCount = ((Collection<User>) userService.findAll()).size();
    // User user = new User();
    // user.setUsername("Sam");
    // user.setPassword("password");
    // Authorities auth = authService.findByAuthority("VET");
    // user.setAuthority(auth);
    // userService.saveUser(user);
    // Vet vet = new Vet();
    // vet.setFirstName("Test");
    // vet.setLastName("Test");
    // vet.setUser(user);
    // vet.setCity("Test");
    // this.vetService.saveVet(vet);
    //
    // Integer secondCount = ((Collection<User>) userService.findAll()).size();
    // assertEquals(firstCount + 1, secondCount);
    // userService.deleteUser(user.getId());
    // Integer lastCount = ((Collection<User>) userService.findAll()).size();
    // assertEquals(firstCount, lastCount);
    // }

}
