package es.us.dp1.l2_03_24_25.endofline.match;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.util.List;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import es.us.dp1.l2_03_24_25.endofline.user.Authorities;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@DataJpaTest
public class MatchRepositoryTests {
    
    @Autowired
    private MatchRepository matchRepository;

    private User j1,j2,j5, jp;
    private Authorities aj1,aj2;
    private Match m, mTerminada, mEmpezada, mCompleta, mEsperando, mHidden;
    Pageable pageable;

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

        jp = new User();
        jp.setId(31);
        jp.setUsername("Penelope");
        jp.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        jp.setAuthority(aj1);
        jp.setMatchesWon(0);

        m = new Match();
        m.setId(1);
        m.setName("Partida empezada");
        m.setMode(MatchMode.BATTLEROYALE);
        m.setMaxPlayers(3);
        m.setCreator(j1);
        m.setPlayers(List.of(j1,j5));

        mEmpezada=matchRepository.findById(1).get();
        mEsperando=matchRepository.findById(2).get();
        mCompleta=matchRepository.findById(3).get();
        mTerminada=matchRepository.findById(11).get();
        mHidden=matchRepository.findById(6).get();

        pageable=PageRequest.of(0, Integer.MAX_VALUE);
    }

    @Test
    void shouldfindByPlayersIdAndNotLosersIdAndEndDateIsNull() {
        assertTrue(this.matchRepository.findByPlayersIdAndNotLosersIdAndEndDateIsNull(j1.getId()).get().getName().equals(m.getName()));
    }

    @Test
    void shouldNotfindByPlayersIdAndNotLosersIdAndEndDateIsNull() {
        assertThrows(NoSuchElementException.class, () -> this.matchRepository.findByPlayersIdAndNotLosersIdAndEndDateIsNull(j2.getId()).get());
    }

    @Test
    void shouldFindByEndDateIsNotNull() {
        Page<Match> endDateIsNotNull = this.matchRepository.findByEndDateIsNotNull(j1, pageable, 2);
        assertEquals(endDateIsNotNull.getTotalElements(), 3L);
        assertTrue(endDateIsNotNull.getContent().contains(mTerminada));
    }

    @Test
    void shouldFindByStartDateIsNotNull() {
        Page<Match> startDateIsNotNull = this.matchRepository.findByStartDateIsNotNull(pageable);
        assertEquals(startDateIsNotNull.getTotalElements(), 4L);
        assertTrue(this.matchRepository.findByStartDateIsNotNull(pageable).getContent().contains(mEmpezada));
    }

    @Test
    void shouldFindByStatusCompleto() {
        Page<Match> statusCompleto = this.matchRepository.findByStatusCompleto(j1, pageable);
        assertEquals(statusCompleto.getTotalElements(), 2L);
        assertTrue(this.matchRepository.findByStatusCompleto(j1, pageable).getContent().contains(mCompleta));
    }

    @Test
    void shouldFindByStatusEsperando() {
        Page<Match> statusEsperando = this.matchRepository.findByStatusEsperando(j1, pageable);
        assertEquals(statusEsperando.getTotalElements(), 4L);
        assertTrue(this.matchRepository.findByStatusEsperando(j1, pageable).getContent().contains(mEsperando));
    }

    @Test
    void shouldFindWatchable() {
        Page<Match> watchable = this.matchRepository.findWatchable(j1, pageable, 2);
        assertEquals(watchable.getTotalElements(), 1L);
        assertTrue(watchable.getContent().contains(mEmpezada));
    }

    @Test
    void shouldFindActive() {
        Page<Match> active = this.matchRepository.findByEndDateIsNull(j1, pageable, 2);
        assertEquals(active.getTotalElements(), 7L);
        assertTrue(active.getContent().contains(mEmpezada));
        assertTrue(active.getContent().contains(mCompleta));
        assertTrue(active.getContent().contains(mEmpezada));
    }

    @Test
    void shouldFindFinished() {
        Page<Match> findFinished = this.matchRepository.findByEndDateIsNotNull(j1, pageable, 2);
        assertEquals(findFinished.getTotalElements(), 3L);
        assertTrue(findFinished.getContent().contains(mTerminada));
    }

    @Test
    void shouldFindAllMatchesCreatedByUser() {
        List<Match> allMatchesCreatedByUser = this.matchRepository.findByCreatorIdAndEndDateIsNotNull(30,pageable);
        assertEquals(allMatchesCreatedByUser.size(), 1);
        assertTrue(allMatchesCreatedByUser.contains(mTerminada));
    }

    @ParameterizedTest
    @ValueSource(ints = { 1,2,3,5,7,8,9,11,12,13,14,15,16,17,18,19,20,22,23,24,25,26 })
    void shouldNotFindAllMatchesCreatedByUser(int id) {
        List<Match> allMatchesCreatedByUser = this.matchRepository.findByCreatorIdAndEndDateIsNotNull(id,pageable);
        assertEquals(allMatchesCreatedByUser.size(), 0);
    }

    @ParameterizedTest
    @ValueSource(ints = { 30, 31 })
    void shouldFindAllMatchesPlayedByUser(int id) {
        List<Match> allMatchesPlayedByUser = this.matchRepository.findAllMatchesPlayedByUser(id,pageable);
        assertEquals(allMatchesPlayedByUser.size(), 1);
        assertTrue(allMatchesPlayedByUser.contains(mTerminada));
    }

    @ParameterizedTest
    @ValueSource(ints = { 14,15,16,17,18,19 })
    void shouldNotFindAllMatchesPlayedByUser(int id) {
        List<Match> allMatchesPlayedByUser = this.matchRepository.findAllMatchesPlayedByUser(id,pageable);
        assertEquals(allMatchesPlayedByUser.size(), 0);
    }

    @Test
    void shouldFindAllMatchesInPage() {
        List<Match> allMatches = this.matchRepository.findAll(pageable).getContent();
        assertEquals(allMatches.size(), 11);
        assertTrue(allMatches.contains(mEmpezada));
    }

    @Test
    void shouldFindAllMatchesByAuthority() {
        List<Match> allMatchesByAuthority = this.matchRepository.findAllByAuthority(pageable, j1, 2).getContent();
        assertEquals(allMatchesByAuthority.size(), 10);
        assertTrue(allMatchesByAuthority.contains(mEmpezada));
        assertFalse(allMatchesByAuthority.contains(mHidden));

        allMatchesByAuthority = this.matchRepository.findAllByAuthority(pageable, jp, 2).getContent();
        assertEquals(allMatchesByAuthority.size(), 11);
        assertTrue(allMatchesByAuthority.contains(mHidden));

        allMatchesByAuthority = this.matchRepository.findAllByAuthority(pageable, j1, 1).getContent();
        assertEquals(allMatchesByAuthority.size(), 11);
        assertTrue(allMatchesByAuthority.contains(mHidden));
    }

    @Test
    void shouldFindInvitations() {
        List<Match> allInvitations = this.matchRepository.findInvitations(jp, pageable).getContent();
        assertEquals(allInvitations.size(), 1);
        assertTrue(allInvitations.contains(mHidden));
    }

    @Test
    @ValueSource(ints = {1,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20})
    void shouldNotFindInvitations() {
        List<Match> allInvitations = this.matchRepository.findInvitations(j1, pageable).getContent();
        assertTrue(allInvitations.isEmpty());
    }

    @Test
    void shouldFindAvgNumberOfPlayersInMatch() {
        Double avgNumberOfPlayersInMatch = this.matchRepository.findAvgNumberOfPlayersInMatch();
        assertTrue(avgNumberOfPlayersInMatch.equals(2.5));
    }

    @Test
    void shouldFindAvgNumberOfPlayersInBattleRoyale() {
        Double avgNumberOfPlayersInBattleRoyale = this.matchRepository.findAvgNumberOfPlayersInBattleRoyale();
        assertTrue(avgNumberOfPlayersInBattleRoyale.equals(2.3333333333333335));
    }

    @Test
    void shouldFindAvgNumberOfPlayersInCooperative() {
        Double avgNumberOfPlayersInCooperative = this.matchRepository.findAvgNumberOfPlayersInCooperative();
        assertTrue(avgNumberOfPlayersInCooperative.equals(3.0));
    }    

}
