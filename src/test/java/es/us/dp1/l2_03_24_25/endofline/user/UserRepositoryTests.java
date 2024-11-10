package es.us.dp1.l2_03_24_25.endofline.user;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Service;

import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;

@DataJpaTest(includeFilters = @ComponentScan.Filter(Service.class))
public class UserRepositoryTests {
    
    @Autowired
    private UserRepository userRepository;

    private User j1,j2;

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
    }

    @Test
	void shouldFindUserByUsername() {
		when(this.userRepository.findByUsername(j1.getUsername()).get()).thenReturn(j1);
		assertEquals(this.userRepository.findByUsername(j1.getUsername()), j1);
	}

    @Test
	void shouldNotFindUserByUsername() {
		assertThrows(ResourceNotFoundException.class, () -> this.userRepository.findByUsername(j1.getUsername()));
	}

    @Test
	void shouldFindUserById() {
        when(this.userRepository.findById(j1.getId()).get()).thenReturn(j1);
		assertEquals(this.userRepository.findById(j1.getId()), j1);
	}
    @Test
	void shouldNotFindUserById() {
		assertThrows(ResourceNotFoundException.class, () -> this.userRepository.findById(j1.getId()));
	}

    @Test
    void shouldFindAllByAuthority() {
        when(this.userRepository.findAllByAuthority(j1.getAuthority().getAuthority())).thenReturn(List.of(j1,j2));
        assertEquals(this.userRepository.findAllByAuthority(j1.getAuthority().getAuthority()),List.of(j1,j2));
    }

    @Test
	void shouldNotFindAllByAuthority() {
	    assertThrows(ResourceNotFoundException.class, () -> userRepository.findAllByAuthority(j1.getAuthority().getAuthority()));
	}
}
