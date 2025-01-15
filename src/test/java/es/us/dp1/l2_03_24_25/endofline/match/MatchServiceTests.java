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
import es.us.dp1.l2_03_24_25.endofline.exceptions.AccessDeniedException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.InvalidMatchException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.MoreThanOneMatchException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.NotTheCreatorException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.match.payload.CreateMatch;
import es.us.dp1.l2_03_24_25.endofline.state.EnergyType;
import es.us.dp1.l2_03_24_25.endofline.state.State;
import es.us.dp1.l2_03_24_25.endofline.state.StateService;
import es.us.dp1.l2_03_24_25.endofline.user.Authorities;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@SpringBootTest
@AutoConfigureTestDatabase
public class MatchServiceTests {
    
    @Autowired
    private MatchService matchService;

    @Autowired
    private StateService stateService;

    @Autowired
    private CardRepository cardRepository;

    private User j1, j2, j3, j5, j6, j7, j30, jad;
    private Authorities aj1,aj2,ajad;
    private Match m1, m2, mFinished, mStarted, mComplete, mWaiting, mHidden;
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

        aj2 = new Authorities();
        aj2.setId(77);
        aj2.setAuthority("ELLANOTEQUIERE");
        j2 = new User();
        j2.setId(34);
        j2.setUsername("Foskito");
        j2.setPassword("bombardeenVillanuevaDelPardillo");
        j2.setAuthority(aj2);

        ajad = new Authorities();
        ajad.setId(1);
        ajad.setAuthority("ADMIN");
        jad = new User();
        jad.setId(1);
        jad.setUsername("admin1");
        jad.setPassword("Owo");
        jad.setAuthority(ajad);

        j3 = new User();
        j3.setId(35);
        j3.setUsername("Estegen");
        j3.setPassword("ConLaCorreaBienPuesta");
        j3.setAuthority(aj2);

        j5 = new User();
        j5.setId(8);
        j5.setUsername("player5");
        j5.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j5.setAuthority(aj1);

        j7 = new User();
        j7.setId(10);
        j7.setUsername("player7");
        j7.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j7.setAuthority(aj1);

        j6 = new User();
        j6.setId(15);
        j6.setUsername("bpp4634");
        j6.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j6.setAuthority(aj1);

        j30 = new User();
        j30.setId(30);
        j30.setUsername("Jon Snow");
        j30.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j30.setAuthority(aj1);

        m1 = new Match();
        m1.setId(1);
        m1.setWinners(new ArrayList<>());
        m1.setName("Started match");
        m1.setMode(MatchMode.BATTLEROYALE);
        m1.setMaxPlayers(3);
        m1.setCreator(j1);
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
        ArrayList<User> m2Players = new ArrayList<>(); m2Players.add(j6); m2Players.add(j1);
        m2.setPlayers(m2Players);
        m2.setMatchGuests(List.of());
        m2.setStartDate(new Date());

        mStarted=matchService.findMatchById(1);
        mWaiting=matchService.findMatchById(2);
        mComplete=matchService.findMatchById(3);
        mFinished=matchService.findMatchById(11);
        mHidden=matchService.findMatchById(6);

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
    @Transactional
    void shouldRemovePlayerFromStartedMatch() {
        int original = mStarted.getLosers().size();
        User playerFromMatch = mStarted.getMatchOrder().get(0);
        this.matchService.removePlayerFromMatch(mStarted, playerFromMatch, playerFromMatch);
        assertTrue(original<mStarted.getLosers().size());
        assertTrue(mStarted.getLosers().contains(playerFromMatch));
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
		long count = this.matchService.findAll(pageable, j1, 2).getTotalElements();
		this.matchService.saveMatch(m2);
		assertNotEquals(0, m2.getId().longValue());
		assertNotNull(m2.getId());

		long finalCount = this.matchService.findAll(pageable, j1, 2).getTotalElements();
		assertEquals(count + 1, finalCount);
	}

    @Test
	@Transactional
	void shouldDeleteMatch() {
		long count = this.matchService.findAll(pageable, j1, 2).getTotalElements();
		this.matchService.saveMatch(m2);
		assertNotEquals(0, m2.getId().longValue());
		assertNotNull(m2.getId());

		long finalCount = this.matchService.findAll(pageable, j1, 2).getTotalElements();
		assertEquals(count + 1, finalCount);

        this.matchService.deleteMatch(m2);
        long finalFinalCount = this.matchService.findAll(pageable, j1, 2).getTotalElements();
        assertEquals(count + 1, finalFinalCount);
        assertThrows(ResourceNotFoundException.class, () -> this.matchService.findMatchById(m2.getId()));
	}

    @Test
    @WithMockUser(username = "Random", authorities = "PLAYER")
    void shouldFindAllByFilter() {
        assertTrue(this.matchService.findAllByFilter("active",pageable).stream().map(m -> m.getId()).toList().contains(mStarted.getId()));
        assertTrue(this.matchService.findAllByFilter("joinable",pageable).stream().map(m -> m.getId()).toList().contains(mWaiting.getId()));
        assertTrue(this.matchService.findAllByFilter("watchable",pageable).stream().map(m -> m.getId()).toList().contains(mStarted.getId()));
        assertTrue(this.matchService.findAllByFilter("finished",pageable).stream().map(m -> m.getId()).toList().contains(mFinished.getId()));
        assertTrue(this.matchService.findAllByFilter("invitations",pageable).stream().map(m -> m.getId()).toList().contains(mHidden.getId()));
        assertTrue(this.matchService.findAllByFilter("yjrgfh",pageable).stream().map(m -> m.getId()).toList().isEmpty());
    }

    @Test
    void shouldFindMatchesOfUser() {
        assertTrue(this.matchService.findMatchesOfUser(j30,"created",pageable).stream().map(m -> m.getId()).toList().contains(mFinished.getId()));
        assertTrue(this.matchService.findMatchesOfUser(j30,"played",pageable).stream().map(m -> m.getId()).toList().contains(mFinished.getId()));
        assertTrue(this.matchService.findMatchesOfUser(j1,"started",pageable).stream().map(m -> m.getId()).toList().contains(mStarted.getId()));
        assertTrue(this.matchService.findMatchesOfUser(j3,"started",pageable).stream().map(m -> m.getId()).toList().isEmpty());
        assertTrue(this.matchService.findMatchesOfUser(j1,"all",pageable).stream().map(m -> m.getId()).toList().contains(mStarted.getId()));
        assertTrue(this.matchService.findMatchesOfUser(j1,"ghriek",pageable).stream().map(m -> m.getId()).toList().isEmpty());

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

        m2C = new CreateMatch();
        m2C.setMaxPlayers(8);m2C.setMode(MatchMode.COOPERATIVE);
        m2C.setName("Ye");
        m2C.setMatchGuests(List.of());
        this.matchService.initializeMatch(m2C, j6);
		assertNotEquals(0, m2.getId().longValue());
		assertNotNull(m2.getId());

        m2C = new CreateMatch();
        m2C.setMaxPlayers(2);m2C.setMode(MatchMode.BATTLEROYALE);
        m2C.setName("No");
        m2C.setMatchGuests(List.of());
        this.matchService.initializeMatch(m2C, j6);
		assertNotEquals(0, m2.getId().longValue());
		assertNotNull(m2.getId());

	}

    @Test
	@Transactional
	void shouldNotInitializeMatch() {
		this.matchService.saveMatch(m2);

        CreateMatch m2C = new CreateMatch();
        m2C.setMaxPlayers(2);m2C.setMode(MatchMode.COOPERATIVE);
        m2C.setName("Hola");
        m2C.setMatchGuests(List.of());
		InvalidMatchException exception = assertThrows(InvalidMatchException.class,
                    () -> this.matchService.initializeMatch(m2C, j6));
        assertEquals("Max players must be greater than 2 for cooperative matches", exception.getMessage());

	}
    
    @Test
	@Transactional
	void shouldFinishMatch() {
        matchService.finishMatch(m2,List.of(j1));
        assertTrue(m2.getWinners().size()==1);
        assertTrue(m2.getWinners().contains(j1));
        assertTrue(m2.getEndDate()!=null);
	}

    @Test
	@Transactional
	void shouldFinishMatchWithNoWinners() {
        matchService.finishMatch(m2, List.of());
        assertTrue(m2.getWinners().isEmpty());
        assertTrue(m2.getEndDate()!=null);
    }

    @Test
	@Transactional
	void shouldFinishMatchInCooperative() {
        User winner = mStarted.getPlayers().get(0);
        List<User> losers = new ArrayList<>(mStarted.getPlayers()); losers.remove(winner);
        mStarted.setLosers(losers);
        mStarted.setMode(MatchMode.COOPERATIVE);
        List<User> winners = new ArrayList<>(); winners.add(winner);
        matchService.finishMatch(mStarted,winners);
        assertTrue(mStarted.getWinners().size()==2);
        assertTrue(mStarted.getWinners().contains(winner));
        assertTrue(mStarted.getWinners().contains(mStarted.getPlayers().get(1)));
        assertTrue(mStarted.getEndDate()!=null);
    }

    @Test
	@Transactional
	void shouldFinishMatchInCooperativeWithOneWinner() {
        User winner = mStarted.getPlayers().get(0);
        List<User> losers = new ArrayList<>(mStarted.getPlayers()); losers.remove(winner);
        mStarted.setLosers(losers);
        losers.add(mStarted.getPlayers().get(1));
        mStarted.setMode(MatchMode.COOPERATIVE);
        List<User> winners = new ArrayList<>(); winners.add(winner);
        matchService.finishMatch(mStarted,winners);
        assertTrue(mStarted.getWinners().size()==1);
        assertTrue(mStarted.getWinners().contains(winner));
        assertTrue(mStarted.getEndDate()!=null);
    }



    @Test
	@Transactional
	void shouldFinishMatchInCooperativeWithNoWinners() {
        matchService.finishMatch(m2,List.of());
        m2.setMode(MatchMode.COOPERATIVE);
        assertTrue(m2.getWinners().isEmpty());
        assertTrue(m2.getEndDate()!=null);

    }


    @Test
	@Transactional
	void shouldStartMatch() {
        mComplete=matchService.startMatch(mComplete);
        assertEquals(mComplete.getMatchOrder().size(), 6);
        assertEquals(mComplete.getRound(), 1);
        assertTrue(mComplete.getStartDate()!=null);
	}

    @Test
	@Transactional
	void shouldMarkLoserFromMatch() {
        User loser = mStarted.getMatchOrder().get(0);
        matchService.markLoserFromMatch(mStarted, loser, false);
        assertTrue(mStarted.getLosers().size()==1);
        matchService.markLoserFromMatch(mStarted, loser, false);
        assertTrue(mStarted.getLosers().size()==1);

        User loser2 = mStarted.getMatchOrder().get(1);
        mStarted.setMode(MatchMode.COOPERATIVE);
        matchService.markLoserFromMatch(mStarted, loser2, false);
        assertTrue(mStarted.getLosers().size()==2);
	}

    @Test
	@Transactional
	void shouldNotMarkLoserFromMatch() {
        User loser = mStarted.getMatchOrder().get(0);
        mStarted.getMatchOrder().remove(loser);
        matchService.markLoserFromMatch(mStarted, loser, false);
        assertTrue(mStarted.getLosers().size()==0);
	}

    @Test
	@Transactional
	void shouldMarkLoserFromMatchExited() {
        User loser = mStarted.getMatchOrder().get(0);
        matchService.markLoserFromMatch(mStarted, loser, true);
        assertTrue(mStarted.getLosers().size()==1);
        matchService.markLoserFromMatch(mStarted, loser, true);
        assertTrue(mStarted.getLosers().size()==1);

        User loser2 = mStarted.getMatchOrder().get(1);
        mStarted.setMode(MatchMode.COOPERATIVE);
        matchService.markLoserFromMatch(mStarted, loser2, true);
        assertTrue(mStarted.getLosers().size()==3);
	}

    @Test
	@Transactional
	void shouldCheckMuchTimeHasPassed() {
        mComplete=matchService.startMatch(mComplete);
        User firstPlayer = mComplete.getMatchOrder().get(0);
        State statePlayer = stateService.getTurnOfPlayer(mComplete,firstPlayer);
        statePlayer.setStartTime(LocalDateTime.of(LocalDate.MIN, LocalTime.MIN));
        stateService.saveState(statePlayer);
        matchService.checkTimeHasPassed(mComplete);
        mComplete=matchService.findMatchById(mComplete.getId());
        assertTrue(mComplete.getLosers().contains(firstPlayer));
        assertTrue(mComplete.getTurn().equals(1));
	}

    @Test
	@Transactional
	void shouldCheckTimeHasPassed() {
        mComplete=matchService.startMatch(mComplete);
        User firstPlayer = mComplete.getMatchOrder().get(0);
        State statePlayer = stateService.getTurnOfPlayer(mComplete,firstPlayer);
        statePlayer.setStartTime(LocalDateTime.now().minusSeconds(65));
        stateService.saveState(statePlayer);
        matchService.checkTimeHasPassed(mComplete);
        mComplete=matchService.findMatchById(mComplete.getId());
        assertTrue(mComplete.getLosers().contains(firstPlayer));
        assertFalse(mComplete.getTurn().equals(1));
	}

    @Test
	@Transactional
	void shouldCheckTimeHasBarelyPassed() {
        mComplete=matchService.startMatch(mComplete);
        User firstPlayer = mComplete.getMatchOrder().get(0);
        State statePlayer = stateService.getTurnOfPlayer(mComplete,firstPlayer);
        statePlayer.setStartTime(LocalDateTime.now().minusSeconds(1));
        stateService.saveState(statePlayer);
        matchService.checkTimeHasPassed(mComplete);
        mComplete=matchService.findMatchById(mComplete.getId());
        assertFalse(mComplete.getLosers().contains(firstPlayer));
        assertFalse(mComplete.getTurn().equals(1));
	}

    @Test
	@Transactional
	void shouldCheckGameOver() {
        User firstPlayer = mStarted.getMatchOrder().get(0);
        matchService.checkGameOver(mStarted, List.of(new Card(), new Card()));
        assertFalse(mStarted.getLosers().contains(firstPlayer));

        State statePlayer = stateService.getTurnOfPlayer(mStarted,firstPlayer);
        statePlayer.setEnergyType(EnergyType.BRAKE);
        matchService.checkGameOver(mStarted, List.of(new Card()));
        assertFalse(mStarted.getLosers().contains(firstPlayer));

        mStarted.setRound(4);
        matchService.checkGameOver(mStarted, List.of(new Card(), new Card()));
        assertFalse(mStarted.getLosers().contains(firstPlayer));

        mStarted.setMode(MatchMode.COOPERATIVE);
        matchService.checkGameOver(mStarted, List.of(new Card(), new Card()));
        assertFalse(mStarted.getLosers().contains(firstPlayer));

        matchService.checkGameOver(mStarted, List.of());
        assertTrue(mStarted.getLosers().contains(firstPlayer));
	}

    @Test
	@Transactional
	void shouldCheckFinishMatch() {
        User loser1 = mStarted.getMatchOrder().get(0);
        User loser2 = mStarted.getMatchOrder().get(1);
        mStarted.getLosers().add(loser1);
        assertFalse(matchService.checkFinishMatch(mStarted, mStarted.getMatchOrder()));
        mStarted.getLosers().add(loser2);
        assertTrue(matchService.checkFinishMatch(mStarted, mStarted.getMatchOrder()));
        mStarted.setMode(MatchMode.COOPERATIVE);
        assertTrue(matchService.checkFinishMatch(mStarted, mStarted.getMatchOrder()));
	}

    @Test
	@Transactional
	void shouldCheckPossiblePositions() {
        Integer boardSize = mFinished.getBoardSize();
        List<Card> allCardsPlaced = cardRepository.findAllCardsPlacedOfMatch(mFinished.getId());

        User loser = mFinished.getLosers().get(0);
        List<Card> allCardsPlacedOfPlayer = cardRepository.findAllCardsPlacedOfPlayer(mFinished.getId(),loser.getId());
        Card lastCardPlaced = allCardsPlacedOfPlayer.get(allCardsPlacedOfPlayer.size()-1);
        assertFalse(matchService.checkPossiblePositions(loser,allCardsPlaced,lastCardPlaced,boardSize));

        User winner = mFinished.getWinners().get(0);
        allCardsPlacedOfPlayer = cardRepository.findAllCardsPlacedOfPlayer(mFinished.getId(),winner.getId());
        lastCardPlaced = allCardsPlacedOfPlayer.get(allCardsPlacedOfPlayer.size()-1);
        assertTrue(matchService.checkPossiblePositions(winner,allCardsPlaced,lastCardPlaced,boardSize));
	}

    @Test
	@Transactional
	void shouldCheckPossiblePositionsForCooperative() {
        User loser = mFinished.getLosers().get(0);
        List<Card> allCardsPlacedOfPlayer = cardRepository.findAllCardsPlacedOfPlayer(mFinished.getId(),loser.getId());
        List<Card> allCardsPlaced = cardRepository.findAllCardsPlacedOfMatch(mFinished.getId());
        Card lastCardPlaced = allCardsPlacedOfPlayer.get(allCardsPlacedOfPlayer.size()-1);
        assertFalse(matchService.checkPossiblePositionsForCooperative(loser,allCardsPlaced,lastCardPlaced,mFinished.getBoardSize()));

        mStarted.setMode(MatchMode.COOPERATIVE);
        allCardsPlaced = cardRepository.findAllCardsPlacedOfMatch(mStarted.getId());
        User player = mStarted.getPlayers().get(0);
        allCardsPlacedOfPlayer = cardRepository.findAllCardsPlacedOfPlayer(mStarted.getId(),player.getId());
        lastCardPlaced = allCardsPlacedOfPlayer.get(allCardsPlacedOfPlayer.size()-1);
        RawCard rc = new RawCard(); rc.setId(1);

        Card cardToJump = new Card();
        cardToJump.setId(404);
        cardToJump.setMatch(mStarted);
        cardToJump.setPlayer(mStarted.getPlayers().get(1));
        cardToJump.setX(lastCardPlaced.getX());
        cardToJump.setY(lastCardPlaced.getY()-1);
        cardToJump.setPlacedDate(LocalDateTime.now());
        cardToJump.setRotation(0);
        cardToJump.setRawCard(rc);

        allCardsPlaced.add(cardToJump);
        assertTrue(matchService.checkPossiblePositionsForCooperative(player,allCardsPlaced,lastCardPlaced,mStarted.getBoardSize()));
	}

    @Test
	@Transactional
	void shouldCheckUserCanBeInMatch() {
        //Forman parte de la partida
        matchService.checkUserCanBeInMatch(mStarted,mStarted.getPlayers().get(0));
        matchService.checkUserCanBeInMatch(mHidden,mHidden.getPlayers().get(0));
        //Es admin
        matchService.checkUserCanBeInMatch(mStarted,jad);
        matchService.checkUserCanBeInMatch(mHidden,jad);
        //Le invitaron
        User jp = mHidden.getMatchGuests().get(0);
        matchService.checkUserCanBeInMatch(mHidden,jp);
        //Es amigo de todos
        User friend = mStarted.getPlayers().get(0).getFriends().stream().findFirst().get();
        matchService.checkUserCanBeInMatch(mStarted,friend);
        //No puede entrar porque no le invitaron
        assertThrows(AccessDeniedException.class, () -> matchService.checkUserCanBeInMatch(mHidden,j1));
        //No puede entrar porque no es amigo de todos
        assertThrows(AccessDeniedException.class, () -> matchService.checkUserCanBeInMatch(mStarted,jp));

	}

    @Test
	@Transactional
	void shouldUpdateNewTurn() {
        matchService.updateNewTurn(mStarted);
        assertTrue(mStarted.getTurn().equals(1));
        mStarted.getLosers().add(mStarted.getMatchOrder().get(2));
        matchService.updateNewTurn(mStarted);
        assertTrue(mStarted.getRound().equals(3));
        mStarted.getLosers().add(mStarted.getMatchOrder().get(1));
        matchService.updateNewTurn(mStarted);
        assertTrue(mStarted.getEndDate()!=null);
    }

}
