package es.us.dp1.l2_03_24_25.endofline.user;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Service;

import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;

@DataJpaTest(includeFilters = @ComponentScan.Filter(Service.class))
public class AuthoritiesRepositoryTests {
    
    @Autowired
    private AuthoritiesRepository authoritiesRepository;

    @Test
    void shouldFindByName() {
        Authorities auth = new Authorities();
        auth.setId(5);
        auth.setAuthority("MANU_PRO");
        when(this.authoritiesRepository.findByName(auth.getAuthority()).get()).thenReturn(auth);
        assertEquals(this.authoritiesRepository.findByName(auth.getAuthority()).get(),auth);
    }

    @Test
    void shouldNotFindByName() {
        assertThrows(ResourceNotFoundException.class, () -> this.authoritiesRepository.findByName("pelotudo"));
    }
}
