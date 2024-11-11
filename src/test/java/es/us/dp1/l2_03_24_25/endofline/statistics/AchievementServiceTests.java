package es.us.dp1.l2_03_24_25.endofline.statistics;

import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.statistic.Achievement;
import es.us.dp1.l2_03_24_25.endofline.statistic.AchievementService;
import es.us.dp1.l2_03_24_25.endofline.statistic.Metric;

@SpringBootTest
@AutoConfigureTestDatabase
public class AchievementServiceTests {
    
    @Autowired
    private AchievementService achievementService;

    private Achievement a1, a2;

    @BeforeEach
    void setup() {
        a1 = new Achievement();
        a1.setId(1);
        a1.setName("Experiencia basica");
        a1.setDescription("Juega 10 partidas o mas");
        a1.setThreshold(10.0);
        a1.setMetric(Metric.GAMES_PLAYED);

        a2 = new Achievement();
        a2.setId(51);
        a2.setName("Dale miloco sal de casa");
        a2.setDescription("Para wey");
        a2.setThreshold(100.0);
        a2.setMetric(Metric.GAMES_PLAYED);
    }

    @Test
    void shouldGetAchievements() {
        assertTrue(this.achievementService.getAchievements().contains(a1));
    }

    @Test
    void shouldGetAchievementById() {
        assertTrue(this.achievementService.getAchievementById(a1.getId()).getName().equals(a1.getName()));
    }

    @Test
    void shouldNotGetById() {
        assertTrue(this.achievementService.getAchievementById(a2.getId())==null);
    }

    @Test
    void shouldGetAchievementByName() {
        assertEquals(this.achievementService.getAchievementByName(a1.getName()).getId(),a1.getId());
    }

    @Test
    void shouldNotGetByName() {
        assertThrows(ResourceNotFoundException.class, () -> this.achievementService.getAchievementByName(a1.getName()));
    }

    @Test
	@Transactional
	void shouldSaveAchievement() {
		int count = this.achievementService.getAchievements().size();
		this.achievementService.saveAchievement(a2);
		assertNotEquals(0, a2.getId().longValue());
		assertNotNull(a2.getId());

		int finalCount = this.achievementService.getAchievements().size();
		assertEquals(count + 1, finalCount);
	}

    @Test
	@Transactional
	void shouldDeleteAchievement() {
		int count = this.achievementService.getAchievements().size();
		this.achievementService.saveAchievement(a1);
		assertNotEquals(0, a1.getId().longValue());
		assertNotNull(a1.getId());

		int finalCount = this.achievementService.getAchievements().size();
		assertEquals(count + 1, finalCount);

        this.achievementService.deleteAchievementById(a1.getId());
        assertEquals(this.achievementService.getAchievements().size(), count);
        assertThrows(ResourceNotFoundException.class, () -> this.achievementService.getAchievementById(a1.getId()));
	}
}
