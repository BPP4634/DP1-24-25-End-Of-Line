package es.us.dp1.l2_03_24_25.endofline.user;

import static org.junit.jupiter.api.Assertions.*;

import java.util.NoSuchElementException;
import java.util.Set;
import java.util.stream.StreamSupport;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import jakarta.persistence.EntityManager;

@DataJpaTest
public class UserRepositoryTests {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    EntityManager em;

    private User j1, j2, j3, j4;
    private Authorities aj1, aj2;
    private Pageable pageable;

    @BeforeEach
    void setup() {
        aj1 = new Authorities();
        aj1.setId(2);
        aj1.setAuthority("PLAYER");

        j1 = new User();
        j3 = new User();
        j2 = new User();

        j1.setUsername("player100");
        j1.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j1.setAuthority(aj1);
        j1.setFriends(Set.of(j3));
        em.persist(j1);

        j2.setUsername("player101");
        j2.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j2.setAuthority(aj1);
        j2.setFriendRequests(Set.of(j1));
        em.persist(j2);

        j3.setUsername("player102");
        j3.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j3.setAuthority(aj1);
        j3.setOnline(true);
        j3.setFriends(Set.of(j1));
        em.persist(j3);

        aj2 = new Authorities();
        aj2.setId(77);
        aj2.setAuthority("ELLANOTEQUIERE");
        j4 = new User();
        j4.setId(34);
        j4.setUsername("Foskito");
        j4.setPassword("bombardeenVillanuevaDelPardillo");
        j4.setAuthority(aj2);

        pageable = PageRequest.of(0, 50);

    }

    @Test
    void shouldFindAll() {
        assertTrue(this.userRepository.findAll(pageable).stream().map(u -> u.getId()).toList()
                .contains(j1.getId()));
    }

    @Test
    void shouldFindUserByUsername() {
        assertEquals(this.userRepository.findByUsername(j1.getUsername()).get().getId(), j1.getId());
    }

    @Test
    void shouldNotFindUserByUsername() {
        assertThrows(NoSuchElementException.class, () -> this.userRepository.findByUsername(j4.getUsername()).get());
    }

    @Test
    void shouldFindUserById() {
        assertEquals(this.userRepository.findById(j1.getId()).get().getUsername(), j1.getUsername());
    }

    @Test
    void shouldNotFindUserById() {
        assertThrows(NoSuchElementException.class, () -> this.userRepository.findById(j4.getId()).get());
    }

    @Test
    void shouldFindAllByAuthority() {
        Iterable<User> iterat = this.userRepository.findAllByAuthority(j1.getAuthority().getAuthority());
        assertTrue(StreamSupport.stream(iterat.spliterator(), false).map(x -> x.getPassword())
                .toList().contains("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e"));
    }

    @Test
    void shouldNotFindAllByAuthority() {
        assertFalse(userRepository.findAllByAuthority(j4.getAuthority().getAuthority()).iterator().hasNext());
    }

    @Test
    void shouldFindAllNoFollowingUsers() {
        assertTrue(userRepository.findAllNoFollowingUsers(j1.getId(), pageable).stream().map(u -> u.getId()).toList()
                .contains(j2.getId()));
        assertFalse(userRepository.findAllNoFollowingUsers(j1.getId(), pageable).stream().map(u -> u.getId()).toList()
                .contains(j3.getId()));
    }

    @Test
    void shouldFindAllFriends() {
        assertTrue(userRepository.findAllFriends(j1.getId(), pageable).stream().map(u -> u.getId()).toList()
                .contains(j3.getId()));
    }

    @Test
    void shouldFindAllFriendsOnline() {
        assertTrue(userRepository.findAllFriendsOnline(j1.getId(), pageable).stream().map(u -> u.getId()).toList()
                .contains(j3.getId()));
        assertFalse(userRepository.findAllFriendsOnline(j1.getId(), pageable).stream().map(u -> u.getId()).toList()
                .contains(j2.getId()));
    }

    @Test
    void shouldFindAllFriendRequests() {
        assertTrue(userRepository.findAllFriendRequests(j2.getId(), pageable).stream().map(u -> u.getId()).toList()
                .contains(j1.getId()));
        assertFalse(userRepository.findAllFriendsOnline(j2.getId(), pageable).stream().map(u -> u.getId()).toList()
                .contains(j3.getId()));
    }

}
