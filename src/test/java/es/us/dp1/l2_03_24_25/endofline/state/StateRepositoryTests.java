package es.us.dp1.l2_03_24_25.endofline.state;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.Authorities;

@DataJpaTest
public class StateRepositoryTests {
    
    @Autowired
    private StateRepository stateRepository;

    private State s1;
    private User j1, j5;
    private Match m;

    @BeforeEach
    public void setup() {
        Authorities aj1 = new Authorities();
        aj1.setAuthority("PLAYER");

        j5 = new User();
        j5.setId(8);
        j5.setUsername("player5");
        j5.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j5.setAuthority(aj1);
        j5.setMatchesWon(0);

        j1 = new User();
        j1.setId(4);
        j1.setUsername("player1");
        j1.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j1.setAuthority(aj1);
        j1.setMatchesWon(0);

        m = new Match();
        m.setId(1);
        m.setName("Partida empezada");
        m.setMode(MatchMode.BATTLEROYALE);
        m.setMaxPlayers(3);
        m.setCreator(j1);

        s1 = new State();
        s1.setId(1);
        s1.setEnergy(1);
        s1.setStartTime(LocalDateTime.of(2022, 2, 11, 22, 22));
        s1.setPlayer(j5);
        s1.setMatch(m);
        s1.setEnergyType(EnergyType.BRAKE);

        
    }

    @Test
    public void shouldFindState() {
        assertEquals(s1.getId(), this.stateRepository.findByMatchIdAndPlayerId(m.getId(), j1.getId()).get().getId());
    }

    @Test
    public void shouldNotFindByMatchIdAndPlayerId() {
        assertThrows(NoSuchElementException.class, () -> this.stateRepository.findByMatchIdAndPlayerId(999, 999).get());
    }
}
