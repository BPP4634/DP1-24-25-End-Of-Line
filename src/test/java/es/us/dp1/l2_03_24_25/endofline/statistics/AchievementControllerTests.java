package es.us.dp1.l2_03_24_25.endofline.statistics;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.web.WebSecurityConfigurer;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import es.us.dp1.l2_03_24_25.endofline.configuration.SecurityConfiguration;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.statistic.Achievement;
import es.us.dp1.l2_03_24_25.endofline.statistic.AchievementRestController;
import es.us.dp1.l2_03_24_25.endofline.statistic.AchievementService;
import es.us.dp1.l2_03_24_25.endofline.statistic.Metric;
import es.us.dp1.l2_03_24_25.endofline.user.Authorities;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;

@WebMvcTest(controllers = AchievementRestController.class, excludeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = WebSecurityConfigurer.class), excludeAutoConfiguration = SecurityConfiguration.class)
public class AchievementControllerTests {
    
    private static final String BASE_URL = "/api/v1/achievements";

	@SuppressWarnings("unused")
	@Autowired
	private AchievementRestController achievementController;

    @Autowired
	private ObjectMapper objectMapper;

    @Autowired
	private MockMvc mockMvc;

    @MockBean
    private AchievementService achievementService;

	@MockBean
    private UserService userService;

    private Achievement a1, a2;

	private User user, userNotAdmin;

	private Authorities admin, notAdmin;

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

		admin = new Authorities();
		admin.setAuthority("ADMIN");

		notAdmin = new Authorities();
		notAdmin.setAuthority("PLAYER");

		user = new User();
		user.setAuthority(admin);
		user.setUsername("admin");
		userNotAdmin = new User();
		userNotAdmin.setAuthority(notAdmin);
		userNotAdmin.setUsername("not admin");
    }

    @Test
	@WithMockUser(value = "admin1", authorities = { "ADMIN" })
    void shouldFindAll() throws Exception{
        when(this.achievementService.getAchievements()).thenReturn(List.of(a1,a2));

        mockMvc.perform(get(BASE_URL)).andExpect(status().isOk()).andExpect(jsonPath("$.size()").value(2))
				.andExpect(jsonPath("$[?(@.id == 1)].name").value("Experiencia basica"))
				.andExpect(jsonPath("$[?(@.id == 51)].name").value("Dale miloco sal de casa"));
    }

    @Test
	@WithMockUser(value = "admin1", authorities = { "ADMIN" })
	void shouldFindAchievement() throws Exception {
		when(this.achievementService.getAchievementById(a1.getId())).thenReturn(a1);
		mockMvc.perform(get(BASE_URL + "/{id}", a1.getId())).andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(a1.getId()))
				.andExpect(jsonPath("$.name").value(a1.getName()))
				.andExpect(jsonPath("$.description").value(a1.getDescription()));
	}

    @Test
	@WithMockUser(value = "admin1", authorities = { "ADMIN" })
	void shouldReturnNotFoundAchievement() throws Exception {
		when(this.achievementService.getAchievementById(a1.getId())).thenThrow(ResourceNotFoundException.class);
		mockMvc.perform(get(BASE_URL + "/{id}", a1.getId())).andExpect(status().isNotFound());
	}

    @Test
	@WithMockUser(value = "admin1", authorities = { "ADMIN" })
	void shouldCreateAchievement() throws Exception {
		when(userService.findCurrentUser()).thenReturn(user);
		mockMvc.perform(post(BASE_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(a2))).andExpect(status().isCreated());
	}

	@Test
	@WithMockUser(value = "bpp4634")
	void shouldNotCreateAchievement() throws Exception {
		when(userService.findCurrentUser()).thenReturn(userNotAdmin);
		mockMvc.perform(post(BASE_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(a2))).andExpect(status().isForbidden());
	}

    @Test
	@WithMockUser(value = "admin1", authorities = { "ADMIN" })
	void shouldUpdateAchievement() throws Exception {
		when(userService.findCurrentUser()).thenReturn(user);
		
		a1.setName("UPDATED");
		a1.setDescription("CHANGED");

		when(this.achievementService.getAchievementById(a1.getId())).thenReturn(a1);
		when(this.achievementService.saveAchievement(any(Achievement.class))).thenReturn(a1);

		mockMvc.perform(put(BASE_URL + "/{id}", a1.getId()).with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(a1))).andExpect(status().isNoContent());
	}

	@Test
	@WithMockUser(value = "bpp4634")
	void shouldNotUpdateAchievement() throws Exception {
		when(userService.findCurrentUser()).thenReturn(userNotAdmin);
		
		a1.setName("UPDATED");
		a1.setDescription("CHANGED");

		when(this.achievementService.getAchievementById(a1.getId())).thenReturn(a1);
		when(this.achievementService.saveAchievement(any(Achievement.class))).thenReturn(a1);

		mockMvc.perform(put(BASE_URL + "/{id}", a1.getId()).with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(a1))).andExpect(status().isForbidden());
	}

    @Test
	@WithMockUser(value = "admin1", authorities = { "ADMIN" })
	void shouldReturnNotfoundUpdateAchievement() throws Exception {
		a1.setName("UPDATED");
		a1.setDescription("UPDATED");

		when(this.achievementService.getAchievementById(a1.getId())).thenThrow(ResourceNotFoundException.class);
		when(this.achievementService.saveAchievement(any(Achievement.class))).thenReturn(a1);

		mockMvc.perform(put(BASE_URL + "/{id}", a1.getId()).with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(a1))).andExpect(status().isNotFound());
	}

    @Test
	@WithMockUser(value = "admin1", authorities = { "ADMIN" })
	void shouldDeleteAchievement() throws Exception {
		when(userService.findCurrentUser()).thenReturn(user);

		when(this.achievementService.getAchievementById(a2.getId())).thenReturn(a2);
		doNothing().when(this.achievementService).deleteAchievementById(a2.getId());

		mockMvc.perform(delete(BASE_URL + "/{id}", a2.getId()).with(csrf())).andExpect(status().isNoContent());
    }

	@Test
	@WithMockUser(value = "bpp4634")
	void shouldNotDeleteAchievement() throws Exception {
		when(userService.findCurrentUser()).thenReturn(userNotAdmin);

		when(this.achievementService.getAchievementById(a2.getId())).thenReturn(a2);
		doNothing().when(this.achievementService).deleteAchievementById(a2.getId());

		mockMvc.perform(delete(BASE_URL + "/{id}", a2.getId()).with(csrf())).andExpect(status().isForbidden());
    }
}
