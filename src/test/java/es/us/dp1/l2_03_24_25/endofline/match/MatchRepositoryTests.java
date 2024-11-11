package es.us.dp1.l2_03_24_25.endofline.match;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Service;

import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.user.Authorities;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@DataJpaTest(includeFilters = @ComponentScan.Filter(Service.class))
public class MatchRepositoryTests {
    
    @Autowired
    private MatchRepository matchRepository;

    private User j1,j2;
    private Match m;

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

        Match m = new Match();
        m.setId(28);
        m.setName("Apatruyando la ciudad");
        m.setMode(MatchMode.BATTLEROYALE);
        m.setMaxPlayers(2);
        m.setCreator(j1);
        m.setPlayers(List.of(j1,j2));
    }

    @Test
    void shouldFindByPlayersIdAndEndDateIsNull() {
        when(this.matchRepository.findByPlayersIdAndEndDateIsNull(j1.getId()).get()).thenReturn(m);
        assertEquals(this.matchRepository.findByPlayersIdAndEndDateIsNull(j1.getId()).get(), m);
    }

    @Test
    void shouldNotFindByPlayersIdAndEndDateIsNull() {
        assertThrows(ResourceNotFoundException.class, () -> this.matchRepository.findByPlayersIdAndEndDateIsNull(j2.getId()).get());
    }
}
