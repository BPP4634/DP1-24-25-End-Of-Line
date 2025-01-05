package es.us.dp1.l2_03_24_25.endofline.card;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
import es.us.dp1.l2_03_24_25.endofline.user.Authorities;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import jakarta.persistence.EntityManager;

@DataJpaTest
public class CardRepositoryTests {

    @Autowired
    private CardRepository cardRepository;

    @Autowired
    EntityManager em;

    private Card c1, c2, c3;
    private RawCard r1, r2;
    private Match m1;
    private User u1;
    private Authorities aj1;

    @BeforeEach
    void setup() {

        aj1 = new Authorities();
        aj1.setId(2);
        aj1.setAuthority("PLAYER");

        u1 = new User();
        u1.setUsername("player20");
        u1.setAuthority(aj1);
        em.persist(u1);

        m1 = new Match();
        m1.setName("Partida empezada");
        m1.setMode(MatchMode.BATTLEROYALE);
        m1.setMaxPlayers(3);
        m1.setCreator(u1);
        em.persist(m1);

        r1 = new RawCard();
        em.persist(r1);

        r2 = new RawCard();
        em.persist(r2);

        c1 = new Card();
        c1.setPlayer(u1);
        c1.setMatch(m1);
        c1.setPlacedDate(LocalDateTime.now());
        c1.setRawCard(r1);
        c1.setX(2);
        em.persist(c1);

        c2 = new Card();
        c2.setPlayer(u1);
        c2.setMatch(m1);
        c2.setRawCard(r2);
        em.persist(c2);

        c3 = new Card();
        c3.setPlayer(u1);
        c3.setMatch(m1);
        c3.setRawCard(r1);
        em.persist(c3);

    }

    @Test
    public void shouldFindAllCardsPlacedOfMatch() {
        assertTrue(this.cardRepository.findAllCardsPlacedOfMatch(m1.getId()).stream().map(c -> c.getId()).toList()
                .contains(c1.getId()));
        assertFalse(this.cardRepository.findAllCardsPlacedOfMatch(m1.getId()).stream().map(c -> c.getId()).toList()
                .contains(c3.getId()));
    }

    @Test
    public void shouldFindAllCardsNotPlacedOfMatch() {
        assertTrue(this.cardRepository.findAllCardsNotPlacedOfMatch(m1.getId()).stream().map(c -> c.getId()).toList()
                .contains(c3.getId()));
        assertFalse(this.cardRepository.findAllCardsNotPlacedOfMatch(m1.getId()).stream().map(c -> c.getId()).toList()
                .contains(c1.getId()));
    }

    @Test
    public void shouldFindAllCardsPlacedOfPlayer() {
        assertTrue(this.cardRepository.findAllCardsPlacedOfPlayer(m1.getId(), u1.getId()).stream()
                .map(c -> c.getId()).toList()
                .contains(c1.getId()));
        assertFalse(this.cardRepository.findAllCardsPlacedOfPlayer(m1.getId(), u1.getId()).stream()
                .map(c -> c.getId()).toList()
                .contains(c3.getId()));
    }

    @Test
    public void shouldFindAllCardsNotPlacedOfPlayer() {
        assertTrue(this.cardRepository.findAllCardsNotPlacedOfPlayer(m1.getId(), u1.getId()).stream()
                .map(c -> c.getId()).toList()
                .contains(c3.getId()));
        assertFalse(this.cardRepository.findAllCardsNotPlacedOfPlayer(m1.getId(), u1.getId()).stream()
                .map(c -> c.getId()).toList()
                .contains(c1.getId()));
    }

    @Test
    public void shouldFindNumberOfCardsNotPlacedOfPlayer() {
        assertEquals(this.cardRepository.findNumberOfCardsNotPlacedOfPlayer(m1.getId(), u1.getId()), 2);
    }

}
