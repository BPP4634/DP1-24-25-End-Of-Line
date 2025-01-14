package es.us.dp1.l2_03_24_25.endofline.statistics;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import es.us.dp1.l2_03_24_25.endofline.statistic.GlobalStatisticsService;

@SpringBootTest
@AutoConfigureTestDatabase
public class GlobalStatisticsServiceTests {

    @Autowired
    private GlobalStatisticsService globalStatisticsService;

    @Test
    void shouldFindGlobalStatistics() {
        assertTrue(globalStatisticsService.getGlobalStatistics().getTotalPlayers().equals(40));
    }
    
}
