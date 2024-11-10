package es.us.dp1.l2_03_24_25.endofline.match;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.user.Authorities;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@SpringBootTest
@AutoConfigureTestDatabase
public class MatchServiceTests {
    
    @Autowired
    private MatchService matchService;

    private User j1, j2, j3;
    private Match m1, m2;
    private Authorities testeo;

    @BeforeEach
    void setup() {
        Authorities testeo = new Authorities();
        testeo.setId(21);
        testeo.setAuthority("FRAN SE DONDE VIVES");
        User j1 = new User();
        j1.setId(33);
        j1.setUsername("DonTrabuco");
        j1.setPassword("elmillorAdministrativoDeLaHaciendaPublica");
        j1.setAuthority(testeo);
        j1.setMatchesWon(800);

        User j2 = new User();
        j2.setId(34);
        j2.setUsername("Foskito");
        j2.setPassword("bombardeenVillanuevaDelPardillo");
        j2.setAuthority(testeo);
        j2.setMatchesWon(799);

        User j3 = new User();
        j3.setId(35);
        j3.setUsername("Estegen");
        j3.setPassword("ConLaCorreaBienPuesta");
        j3.setAuthority(testeo);
        j3.setMatchesWon(801);

        Match m1 = new Match();
        m1.setId(28);
        m1.setName("Apatruyando la ciudad");
        m1.setMode(MatchMode.BATTLEROYALE);
        m1.setMaxPlayers(2);
        m1.setCreator(j1);
        m1.setPlayers(List.of(j1));

        Match m2 = new Match();
        m2.setId(29);
        m2.setName("Perdone que tendria para un cafe?");
        m2.setMode(MatchMode.BATTLEROYALE);
        m2.setMaxPlayers(2);
        m2.setCreator(j2);
        m2.setPlayers(List.of(j3,j2));
    }

    @Test
    void shouldFindAll() {
        when(this.matchService.findAll()).thenReturn(List.of(m1));
        assertEquals(this.matchService.findAll(), List.of(m1));
    }

    @Test
    void shouldFindMatchById() {
        when(this.matchService.findMatchById(m1.getId())).thenReturn(m1);
        assertEquals(this.matchService.findMatchById(m1.getId()), m1);
    }

    @Test
    void shouldNotFindMatchById() {
        assertThrows(ResourceNotFoundException.class, () -> this.matchService.findMatchById(m1.getId()));
    }

    @Test
    @Transactional
    void shouldAddNewPlayer() {
        int original = m1.getPlayers().size();
        this.matchService.addNewPlayer(m1, j2);
        assertNotEquals(original, m1.getPlayers().size());
    }

    //Mirar este y el de arriba por si fuera necesario hacer antes un save de la partida para que quede "registrada" de alguna manera
    //También mirar si al hacer un Transactional que modifique datos, se haga un rollback al final del test, o si se hace automáticamente
    @Test
    @Transactional
    void shouldDeletePlayerFromMatch() {
        int original = m2.getPlayers().size();
        this.matchService.exitGame(j3);
        assertNotEquals(original, m2.getPlayers().size());
    }

    @Test
    void shouldFindCurrentMatchOfPlayer() {
        when(this.matchService.findCurrentMatchOfPlayer(j1).get()).thenReturn(m1);
        assertEquals(this.matchService.findCurrentMatchOfPlayer(j1).get(), m1);
    }

    @Test
    void shouldNotCurrentMatchOfPlayer() {
        User paco = new User();
        j3.setId(39);
        j3.setUsername("Pakote");
        j3.setAuthority(testeo);
        assertThrows(ResourceNotFoundException.class, () -> this.matchService.findCurrentMatchOfPlayer(paco));
    }

    @Test
	@Transactional
	void shouldSaveMatch() {
		int count = this.matchService.findAll().size();
		this.matchService.saveMatch(m1);
		assertNotEquals(0, m1.getId().longValue());
		assertNotNull(m1.getId());

		int finalCount = this.matchService.findAll().size();
		assertEquals(count + 1, finalCount);
	}

    @Test
	@Transactional
	void shouldDeleteMatch() {
		int count = this.matchService.findAll().size();
		this.matchService.saveMatch(m1);
		assertNotEquals(0, m1.getId().longValue());
		assertNotNull(m1.getId());

		int finalCount = this.matchService.findAll().size();
		assertEquals(count + 1, finalCount);

        this.matchService.deleteMatch(m1.getId());
        assertEquals(this.matchService.findAll().size(), count);
        assertThrows(ResourceNotFoundException.class, () -> this.matchService.findMatchById(m1.getId())); //Ver si es necesario
	}
}
