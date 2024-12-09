package es.us.dp1.l2_03_24_25.endofline.user;

import static org.junit.jupiter.api.Assertions.*;

import java.util.NoSuchElementException;
import java.util.stream.StreamSupport;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.PageRequest;

@DataJpaTest
public class UserRepositoryTests {

    @Autowired
    private UserRepository userRepository;

    private User j1, j2;
    private Authorities aj1, aj2;

    @BeforeEach
    void setup() {
        aj1 = new Authorities();
        aj1.setId(2);
        aj1.setAuthority("PLAYER");
        j1 = new User();
        j1.setId(4);
        j1.setUsername("player1");
        j1.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j1.setAuthority(aj1);
        j1.setMatchesWon(0);

        aj2 = new Authorities();
        aj2.setId(77);
        aj2.setAuthority("ELLANOTEQUIERE");
        j2 = new User();
        j2.setId(34);
        j2.setUsername("Foskito");
        j2.setPassword("bombardeenVillanuevaDelPardillo");
        j2.setAuthority(aj2);
        j2.setMatchesWon(799);
    }

    @Test
    void shouldFindAll() {
        assertTrue(this.userRepository.findAll(PageRequest.of(0, 10)).stream().map(u -> u.getId()).toList()
                .contains(j1.getId()));
    }

    @Test
    void shouldFindUserByUsername() {
        assertEquals(this.userRepository.findByUsername(j1.getUsername()).get().getId(), j1.getId());
    }

    @Test
    void shouldNotFindUserByUsername() {
        assertThrows(NoSuchElementException.class, () -> this.userRepository.findByUsername(j2.getUsername()).get());
    }

    @Test
    void shouldFindUserById() {
        assertEquals(this.userRepository.findById(j1.getId()).get().getUsername(), j1.getUsername());
    }

    @Test
    void shouldNotFindUserById() {
        assertThrows(NoSuchElementException.class, () -> this.userRepository.findById(j2.getId()).get());
    }

    @Test
    void shouldFindAllByAuthority() {
        Iterable<User> iterat = this.userRepository.findAllByAuthority(j1.getAuthority().getAuthority());
        assertTrue(StreamSupport.stream(iterat.spliterator(), false).map(x -> x.getPassword())
                .toList().contains("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e"));
    }

    @Test
    void shouldNotFindAllByAuthority() {
        assertFalse(userRepository.findAllByAuthority(j2.getAuthority().getAuthority()).iterator().hasNext());
    }
}
