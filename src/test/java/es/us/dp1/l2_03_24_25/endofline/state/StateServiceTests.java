package es.us.dp1.l2_03_24_25.endofline.state;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;

import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import jakarta.transaction.Transactional;

@SpringBootTest
@AutoConfigureTestDatabase
public class StateServiceTests {

    @Autowired
    private StateService stateService;

    @Autowired
    private StateRepository stateRepository;

    private User j1,j5;
    private Match m;
    private State s1;

    @BeforeEach
    void setup() {
        j1 = new User();
        j1.setId(4);

        j5 = new User();
        j5.setId(8);

        m = new Match();
        m.setId(1);
        m.setMode(MatchMode.BATTLEROYALE);

        s1 = new State();
        s1.setId(1);
        s1.setEnergy(1);
        s1.setStartTime(LocalDateTime.of(2022, 2, 11, 22, 22, 0));
        s1.setPlayer(j1);
        s1.setMatch(m);
        s1.setEnergyType(EnergyType.EXTRA_GAS);
    }

    @Test
    void shouldSaveState() {
        State newState = new State();
        newState.setEnergy(1);
        newState.setStartTime(LocalDateTime.of(2022, 2, 11, 22, 22, 40));
        newState.setPlayer(j1);
        newState.setMatch(m);
        newState.setEnergyType(EnergyType.ACCELERATION);

        stateService.saveState(newState);

        assertNotNull(newState.getId());
        assertEquals(1, newState.getEnergy());
    }

    @Test
    void shouldStartTurnOfPlayer() {
        stateService.startTurnOfPlayer(m, j1);

        State updatedState = stateRepository.findByMatchIdAndPlayerId(m.getId(), j1.getId()).orElse(null);
        assertNotNull(updatedState);
        assertNotNull(updatedState.getStartTime());
    }

    @Test
    void shouldThrowNotFoundException(){
        Match notRealMatch = new Match(); notRealMatch.setId(999);
        assertThrows(ResourceNotFoundException.class, () -> stateService.startTurnOfPlayer(notRealMatch, j5));
    }

    @Test
    void shouldSaveServiceOfPlayerInMatch() {
		User j3 = new User();
		j3.setId(6);
        stateService.saveServiceOfPlayerInMatch(j3, m);

        State savedState = stateRepository.findByMatchIdAndPlayerId(m.getId(), j3.getId()).orElse(null);
        assertNotNull(savedState);
        assertEquals(3, savedState.getEnergy());
    }

    @Test
    void shouldGetTurnOfPlayer() {
        State state = stateService.getTurnOfPlayer(m, j1);

        assertNotNull(state);
        assertEquals(s1.getId(), state.getId());
    }

    @Test
    void shouldNotGetTurnOfPlayer() {
        User anotherUser = new User();
        anotherUser.setId(99);

        State state = stateService.getTurnOfPlayer(m, anotherUser);
        assertNull(state);
    }

    @Test
    void shouldValidateSelectedEnergy() {
        int maxCards = 2;
		s1.setEnergyType(EnergyType.ACCELERATION);
        int playedCard = stateService.validateSelectedEnergy(s1, maxCards);

        assertEquals(3, playedCard);
    }

    @Test
    void shouldValidateSelectedEnergy2() {
        int maxCards = 2;
		s1.setEnergyType(EnergyType.BRAKE);
        int playedCard = stateService.validateSelectedEnergy(s1, maxCards);

        assertEquals(1, playedCard);
    }

    @Test
    void shouldNotValidateSelectedEnergy() {
        s1.setEnergyType(null);
        stateRepository.save(s1);

        int maxCards = 2;
        int result = stateService.validateSelectedEnergy(s1, maxCards);
        assertEquals(2, result);
    }
}

