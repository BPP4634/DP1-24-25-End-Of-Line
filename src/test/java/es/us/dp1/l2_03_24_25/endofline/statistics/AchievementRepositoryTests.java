package es.us.dp1.l2_03_24_25.endofline.statistics;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Service;

import es.us.dp1.l2_03_24_25.endofline.statistic.Metric;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.statistic.Achievement;
import es.us.dp1.l2_03_24_25.endofline.statistic.AchievementRepository;

@DataJpaTest(includeFilters = @ComponentScan.Filter(Service.class))
public class AchievementRepositoryTests {
    
    @Autowired
    private AchievementRepository achievementRepository;

    private Achievement a1, a2;

    @BeforeEach
    void setup() {
        Achievement a1 = new Achievement();
        a1.setId(50);
        a1.setName("Sete da al pelo");
        a1.setDescription("Juegate esta");
        a1.setThreshold(10.0);
        a1.setMetric(Metric.GAMES_PLAYED);

        Achievement a2 = new Achievement();
        a2.setId(51);
        a2.setName("Dale miloco sal de casa");
        a2.setDescription("Para wey");
        a2.setThreshold(100.0);
        a2.setMetric(Metric.GAMES_PLAYED);
    }

    @Test
    void shouldFindAll() {
        when(this.achievementRepository.findAll()).thenReturn(List.of(a1,a2));

        assertEquals(this.achievementRepository.findAll(),List.of(a1,a2));
    }

    @Test
    void shouldFindByName() {
        when(this.achievementRepository.findByName(a1.getName())).thenReturn(a1);
        assertEquals(this.achievementRepository.findByName(a1.getName()), a1);
    }

    @Test
    void shouldNotFindByName() {
        assertThrows(ResourceNotFoundException.class, () -> this.achievementRepository.findByName(a1.getName()));
    }


}
