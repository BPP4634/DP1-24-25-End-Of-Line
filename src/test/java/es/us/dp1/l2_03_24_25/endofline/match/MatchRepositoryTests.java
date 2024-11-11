package es.us.dp1.l2_03_24_25.endofline.match;

import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.util.List;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import es.us.dp1.l2_03_24_25.endofline.user.Authorities;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@DataJpaTest
public class MatchRepositoryTests {
    
    @Autowired
    private MatchRepository matchRepository;

    private User j1,j2,j5;
    private Authorities aj1,aj2;
    private Match m;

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

        j5 = new User();
        j5.setId(8);
        j5.setUsername("player5");
        j5.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j5.setAuthority(aj1);
        j5.setMatchesWon(0);

        m = new Match();
        m.setId(1);
        m.setName("Partida empezada");
        m.setMode(MatchMode.BATTLEROYALE);
        m.setMaxPlayers(3);
        m.setCreator(j1);
        m.setPlayers(List.of(j1,j5));

    }

    @Test
    void shouldFindByPlayersIdAndEndDateIsNull() {
        assertTrue(this.matchRepository.findByPlayersIdAndEndDateIsNull(j1.getId()).get().getName().equals(m.getName()));
    }

    @Test
    void shouldNotFindByPlayersIdAndEndDateIsNull() {
        assertThrows(NoSuchElementException.class, () -> this.matchRepository.findByPlayersIdAndEndDateIsNull(j2.getId()).get());
    }
}
