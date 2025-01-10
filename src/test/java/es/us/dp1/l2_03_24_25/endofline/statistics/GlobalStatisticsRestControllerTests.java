package es.us.dp1.l2_03_24_25.endofline.statistics;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class GlobalStatisticsRestControllerTests {

    private static final String BASE_URL = "/api/v1/statistics";

    @Autowired
	private MockMvc mockMvc;
    
    @Test
    void shouldGetGlobalStatistics() throws Exception {
        mockMvc.perform(get(BASE_URL)).andExpect(status().isOk());
    }
    
}
