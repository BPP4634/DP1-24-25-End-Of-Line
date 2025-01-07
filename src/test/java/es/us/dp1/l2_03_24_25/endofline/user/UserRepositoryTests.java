package es.us.dp1.l2_03_24_25.endofline.user;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Date;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.stream.StreamSupport;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.card.RawCard;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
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
    private Match m1, m2, m3;
    private RawCard rc1;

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
        j1.setTotalPlayTime(54321L);
        j1.setRecordGameTime(3321L);
        em.persist(j1);

        j2.setUsername("player101");
        j2.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j2.setAuthority(aj1);
        j2.setFriendRequests(Set.of(j1));
        j2.setTotalPlayTime(54321L);
        j2.setRecordGameTime(5321L);
        em.persist(j2);

        j3.setUsername("player102");
        j3.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j3.setAuthority(aj1);
        j3.setOnline(true);
        j3.setFriends(Set.of(j1));
        j3.setTotalPlayTime(4321L);
        j3.setRecordGameTime(3321L);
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

        m1 = new Match();
        m1.setMode(MatchMode.COOPERATIVE);
        m1.setCreator(j1);
        m1.setMaxPlayers(4);
        m1.setPlayers(List.of(j1, j2, j3));
        m1.setStartDate(Date.from(Instant.now()));
        m1.setWinners(List.of(j2));
        em.persist(m1);

        m2 = new Match();
        m2.setMode(MatchMode.COOPERATIVE);
        m2.setCreator(j1);
        m2.setMaxPlayers(4);
        m2.setPlayers(List.of(j1, j2));
        m2.setStartDate(Date.from(Instant.now()));
        m2.setWinners(List.of(j2));
        em.persist(m2);

        m3 = new Match();
        m3.setMode(MatchMode.COOPERATIVE);
        m3.setCreator(j1);
        m3.setMaxPlayers(4);
        m3.setPlayers(List.of(j1, j2));
        m3.setStartDate(Date.from(Instant.now()));
        m3.setWinners(List.of(j2));
        em.persist(m3);

        rc1 = new RawCard();
        em.persist(rc1);

        createCards();

    }

    private List<Card> createCards() {
        List<Card> cards = new ArrayList<>();
        for (int i = 0; i <= 20; i++) {
            Card card = new Card();
            card.setPlayer(j1);
            card.setX(1);
            card.setMatch(m1);
            card.setRawCard(rc1);
            em.persist(card);
        }
        return cards;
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

    @Test
    void shouldFindMaxMatchesPlayedByPlayer() {
        assertEquals(userRepository.findMaxMatchesPlayedByPlayer(), 3);
    }

    @Test
    void shouldFindPlayersThatPlayedMoreMatches() {
        assertTrue(userRepository.findPlayersThatPlayedMoreMatches().contains(j1.getUsername()));
    }

    @Test
    void shouldFindMaxMatchesWonByPlayer() {
        assertEquals(userRepository.findMaxMatchesWonByPlayer(), 3);
    }

    @Test
    void shouldFindPlayersThatWonMoreMatches() {
        assertTrue(userRepository.findPlayersThatWonMoreMatches().contains(j2.getUsername()));
    }

    @Test
    void shouldFindMaxCardsPlacedByPlayer() {
        assertEquals(userRepository.findMaxCardsPlacedByPlayer(), 21);
    }

    @Test
    void shouldFindPlayersThatPlacedMoreCards() {
        assertTrue(userRepository.findPlayersThatPlacedMoreCards().contains(j1.getUsername()));
    }

    @Test
    void shouldFindTotalPlayTimeByPlayers() {
        Long totalTime = j1.getTotalPlayTime() + j2.getTotalPlayTime() + j3.getTotalPlayTime();
        assertTrue(userRepository.findTotalPlayTimeByPlayers() > totalTime);
    }

    @Test
    void shouldFindMaxPlayTimeByPlayers() {
        assertEquals(userRepository.findMaxPlayTimeByPlayers(), j1.getTotalPlayTime());
    }

    @Test
    void shouldFindPlayersThatPlayedMoreTime() {
        assertTrue(userRepository.findPlayersThatPlayedMoreTime().contains(j1.getUsername()));

    }

    @Test
    void shouldFindMinTimeByPlayerInOneMatch() {
        assertEquals(userRepository.findMinTimeByPlayerInOneMatch(), j2.getRecordGameTime());
    }

    @Test
    void shouldFindPlayersThatPlayedFaster() {
        assertTrue(userRepository.findPlayersThatPlayedFaster().contains(j2.getUsername()));
    }

    @Test
    void shouldFindOrderByMatchesPlayedDesc() {
        assertTrue(userRepository.findOrderByMatchesPlayedDesc().get(0).getId().equals(j1.getId()));
    }

    @Test
    void shouldFindOrderByMatchesWonDesc() {
        assertTrue(userRepository.findOrderByMatchesWonDesc().get(0).getId().equals(j2.getId()));
    }

}
