package es.us.dp1.l2_03_24_25.endofline.user;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
public class AuthoritiesRepositoryTests {
    
    @Autowired
    AuthoritiesRepository authoritiesRepository;

    @Test
    public void shouldFindByName() {
        Authorities auth = new Authorities();
        auth.setId(1);
        auth.setAuthority("ADMIN");
        assertEquals(this.authoritiesRepository.findByName(auth.getAuthority()).get().getId(),auth.getId());
    }

    @Test
    public void shouldNotFindByName() {
        assertThrows(NoSuchElementException.class, () -> this.authoritiesRepository.findByName("pelotudo").get());
    }
}
