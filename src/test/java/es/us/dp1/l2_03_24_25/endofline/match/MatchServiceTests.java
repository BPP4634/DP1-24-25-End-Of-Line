package es.us.dp1.l2_03_24_25.endofline.match;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.card.CardRepository;
import es.us.dp1.l2_03_24_25.endofline.card.RawCard;
import es.us.dp1.l2_03_24_25.endofline.exceptions.MoreThanOneMatchException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.NotTheCreatorException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.match.payload.CreateMatch;
import es.us.dp1.l2_03_24_25.endofline.state.State;
import es.us.dp1.l2_03_24_25.endofline.state.StateService;
import es.us.dp1.l2_03_24_25.endofline.user.Authorities;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;

@SpringBootTest
@AutoConfigureTestDatabase
public class MatchServiceTests {
    
    @Autowired
    private MatchService matchService;

    @Autowired
    private UserService userService;

    @Autowired
    private StateService stateService;

    @Autowired
    private CardRepository cardRepository;

    private User j1, j2, j3, j5, j6, j7;
    private Authorities aj1,aj2;
    private Match m1, m2, mTerminada, mEmpezada, mCompleta, mEsperando;
    private Pageable pageable;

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

        j3 = new User();
        j3.setId(35);
        j3.setUsername("Estegen");
        j3.setPassword("ConLaCorreaBienPuesta");
        j3.setAuthority(aj2);
        j3.setMatchesWon(801);

        j5 = new User();
        j5.setId(8);
        j5.setUsername("player5");
        j5.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j5.setAuthority(aj1);
        j5.setMatchesWon(0);

        j7 = new User();
        j7.setId(10);
        j7.setUsername("player7");
        j7.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j7.setAuthority(aj1);
        j7.setMatchesWon(0);

        j6 = new User();
        j6.setId(15);
        j6.setUsername("bpp4634");
        j6.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j6.setAuthority(aj1);
        j6.setMatchesWon(0);

        m1 = new Match();
        m1.setId(1);
        m1.setWinners(new ArrayList<>());
        m1.setName("Partida empezada");
        m1.setMode(MatchMode.BATTLEROYALE);
        m1.setMaxPlayers(3);
        m1.setCreator(j1);
        m1.setStartDate(new Date());
        ArrayList<User> m1Players = new ArrayList<>(); m1Players.add(j1);m1Players.add(j5);
        m1.setPlayers(m1Players);
        m1.setMatchGuests(List.of());

        m2 = new Match();
        m2.setId(29);
        m2.setWinners(new ArrayList<>());
        m2.setName("Perdone que tendria para un cafe?");
        m2.setMode(MatchMode.BATTLEROYALE);
        m2.setMaxPlayers(2);
        m2.setCreator(j6);
        ArrayList<User> m2Players = new ArrayList<>(); m2Players.add(j6);
        m2.setPlayers(m2Players);
        m2.setMatchGuests(List.of());

        mEmpezada=matchService.findMatchById(1);
        mEsperando=matchService.findMatchById(2);
        mCompleta=matchService.findMatchById(3);
        mTerminada=matchService.findMatchById(4);

        pageable=PageRequest.of(0, Integer.MAX_VALUE);

    }

    @Test
    void shouldFindAll() {
        assertTrue(this.matchService.findAll(pageable, j1, 2).stream().map(m -> m.getId()).toList().contains(m1.getId()));
    }

    @Test
    void shouldFindMatchById() {
        assertTrue(this.matchService.findMatchById(m1.getId()).getName().equals(m1.getName()));
    }

    @Test
    void shouldNotFindMatchById() {
        assertThrows(ResourceNotFoundException.class, () -> this.matchService.findMatchById(m2.getId()));
    }

    @Test
    @Transactional
    void shouldAddNewPlayer() {
        int original = m1.getPlayers().size();
        this.matchService.addNewPlayer(m1, j6);
        assertTrue(original<m1.getPlayers().size());
    }

    @Test
    @Transactional
    void shouldNotAddNewPlayer() {
        assertThrows(MoreThanOneMatchException.class, () -> this.matchService.addNewPlayer(m1, j1));
    }

    @Test
    @Transactional
    void shouldRemovePlayerFromMatch() {
        int original = m1.getPlayers().size();
        this.matchService.removePlayerFromMatch(m1, j5, j1);
        assertTrue(original>m1.getPlayers().size());
        this.matchService.removePlayerFromMatch(m1, j1, j1);
        assertThrows(ResourceNotFoundException.class, () -> this.matchService.findMatchById(m1.getId()));
    }

    @Test
    @Transactional
    void shouldNotRemovePlayerFromMatch() {
        assertThrows(NotTheCreatorException.class, () -> this.matchService.removePlayerFromMatch(m1, j1, j5));

    }

    @Test
    void shouldFindCurrentMatchOfPlayer() {
        assertEquals(this.matchService.findCurrentMatchOfPlayer(j1).getId(), m1.getId());
    }

    @Test
    void shouldNotCurrentMatchOfPlayer() {
        User paco = new User();
        paco.setId(39);
        paco.setUsername("Pakote");
        paco.setAuthority(aj2);
        assertTrue(this.matchService.findCurrentMatchOfPlayer(paco)==null);
    }

    @Test
	@Transactional
	void shouldSaveMatch() {
		int count = this.matchService.findAll(pageable, j1, 2).getNumberOfElements();
		this.matchService.saveMatch(m2);
		assertNotEquals(0, m2.getId().longValue());
		assertNotNull(m2.getId());

		int finalCount = this.matchService.findAll(pageable, j1, 2).getNumberOfElements();
		assertEquals(count + 1, finalCount);
	}

    @Test
	@Transactional
	void shouldDeleteMatch() {
		int count = this.matchService.findAll(pageable, j1, 2).getNumberOfElements();
		this.matchService.saveMatch(m2);
		assertNotEquals(0, m2.getId().longValue());
		assertNotNull(m2.getId());

		int finalCount = this.matchService.findAll(pageable, j1, 2).getNumberOfElements();
		assertEquals(count + 1, finalCount);

        this.matchService.deleteMatch(m2);
        int finalFinalCount = this.matchService.findAll(pageable, j1, 2).getNumberOfElements();
        assertEquals(count + 1, finalFinalCount);
        assertThrows(ResourceNotFoundException.class, () -> this.matchService.findMatchById(m2.getId()));
	}

    @Test
    @WithMockUser(username = "player1", authorities = "PLAYER")
    void shouldFindAllByFilter() {
        assertTrue(this.matchService.findAllByFilter("active",pageable).stream().map(m -> m.getId()).toList().contains(mEmpezada.getId()));
        assertTrue(this.matchService.findAllByFilter("joinable",pageable).stream().map(m -> m.getId()).toList().contains(mEsperando.getId()));
        assertTrue(this.matchService.findAllByFilter("watchable",pageable).stream().map(m -> m.getId()).toList().contains(mEmpezada.getId()));
        assertTrue(this.matchService.findAllByFilter("finished",pageable).stream().map(m -> m.getId()).toList().contains(mTerminada.getId()));
        assertTrue(this.matchService.findAllByFilter("yjrgfh",pageable).stream().map(m -> m.getId()).toList().isEmpty());
    }

    @Test
    void shouldFindMatchesOfUser() {
        assertTrue(this.matchService.findMatchesOfUser(j7,"created",pageable).stream().map(m -> m.getId()).toList().contains(mTerminada.getId()));
        assertTrue(this.matchService.findMatchesOfUser(j7,"played",pageable).stream().map(m -> m.getId()).toList().contains(mTerminada.getId()));
        assertTrue(this.matchService.findMatchesOfUser(j1,"started",pageable).stream().map(m -> m.getId()).toList().contains(mEmpezada.getId()));
    }

    @Test
	@Transactional
	void shouldInitializeMatch() {
		this.matchService.saveMatch(m2);

        CreateMatch m2C = new CreateMatch();
        m2C.setMaxPlayers(8);m2C.setMode(MatchMode.BATTLEROYALE);
        m2C.setName("Hola");
        m2C.setMatchGuests(List.of());
        this.matchService.initializeMatch(m2C, j6);
		assertNotEquals(0, m2.getId().longValue());
		assertNotNull(m2.getId());

	}

    
    @Test
	@Transactional
	void shouldFinishMatch() {
        System.out.println(j1.getMatchesWon());
        matchService.finishMatch(m1,List.of(j1));
        matchService.findMatchById(m1.getId());
        userService.findUserById(j1.getId());
        assertTrue(m1.getWinners().contains(j1));
        assertTrue(m1.getEndDate()!=null);
	}

    @Test
	@Transactional
	void shouldStartMatch() {
        mCompleta=matchService.startMatch(mCompleta);
        assertEquals(mCompleta.getMatchOrder().size(), 6);
        assertEquals(mCompleta.getRound(), 1);
        assertTrue(mCompleta.getStartDate()!=null);
	}

    @Test
	@Transactional
	void shouldCheckGameOver() {
        mCompleta=matchService.startMatch(mCompleta);
        User firstPlayer = mCompleta.getMatchOrder().get(0);
        State statePlayer = stateService.getTurnOfPlayer(mCompleta,firstPlayer);
        statePlayer.setStartTime(LocalDateTime.of(LocalDate.MIN, LocalTime.MIN));
        stateService.saveState(statePlayer);
        matchService.checkGameOver(mCompleta, null);
        mCompleta=matchService.findMatchById(mCompleta.getId());
        mCompleta.getLosers().contains(firstPlayer);
	}

    
    @Test
	@Transactional
	void shouldUpdateNewTurn() {
        mCompleta=matchService.startMatch(mCompleta);
        List<User> matchOrderBefore = mCompleta.getMatchOrder();
        RawCard rc = new RawCard();
        rc.setId(1); rc.setValue(1); rc.setOutputs(List.of(1));
        for(int i=0;i<matchOrderBefore.size();i++) {
            User p = matchOrderBefore.get(i);
            Card c = cardRepository.findAllCardsPlacedOfPlayer(mCompleta.getId(), p.getId()).get(0);
            c.setRawCard(rc);
            cardRepository.save(c);
            mCompleta=matchService.updateNewTurn(mCompleta);
            if (mCompleta.getRound().equals(1)) {
                assertEquals(mCompleta.getTurn(),i+1);
            } else {
                assertEquals(mCompleta.getTurn(),0);
            }
        }
        assertFalse(matchOrderBefore.equals(mCompleta.getMatchOrder()));
        assertEquals(mCompleta.getRound(), 2);
        return;
	}

}
