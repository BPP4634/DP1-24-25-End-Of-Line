package es.us.dp1.l2_03_24_25.endofline.match;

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

import java.sql.Date;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.security.config.annotation.web.WebSecurityConfigurer;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.context.annotation.FilterType;
import org.springframework.http.MediaType;

import es.us.dp1.l2_03_24_25.endofline.configuration.SecurityConfiguration;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.statistic.AchievementRestController;
import es.us.dp1.l2_03_24_25.endofline.user.Authorities;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;

@WebMvcTest(controllers = AchievementRestController.class, excludeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = WebSecurityConfigurer.class), excludeAutoConfiguration = SecurityConfiguration.class)
public class MatchControllerTests {
    
    private static final String BASE_URL = "/api/v1/matches";

    @Autowired
	private ObjectMapper objectMapper;

    @MockBean
    private UserService userService;

    @MockBean
    private MatchService matchService;

    @MockBean
    private MatchRestController matchController;

    @Autowired
	private MockMvc mockMvc;

    private User j1, j2,j3;
    private Match m1, m2, mEmpezada;
    private MatchDTO mEmpezadaDTO;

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

        Match mEmpezada = new Match();
        mEmpezada.setId(30);
        mEmpezada.setName("Esta partida ya ha empezado");
        mEmpezada.setMode(MatchMode.BATTLEROYALE);
        mEmpezada.setStartDate(any(Date.class));
        mEmpezada.setMaxPlayers(2);
        mEmpezada.setCreator(j2);
        mEmpezada.setPlayers(List.of(j3,j2));

        MatchDTO mEmpezadaDTO = new MatchDTO(mEmpezada);

        Match mTerminada = new Match();
        mTerminada.setId(31);
        mTerminada.setName("Esta partida ya ha terminado");
        mTerminada.setMode(MatchMode.BATTLEROYALE);
        mTerminada.setEndDate(any(Date.class));
        mTerminada.setMaxPlayers(3);
        mTerminada.setCreator(j3);
        mTerminada.setPlayers(List.of(j1,j2,j3));
    }

    @Test
    void shouldFindAll() throws Exception {
        when(this.matchService.findAll()).thenReturn(List.of(m1,m2));

        mockMvc.perform(get(BASE_URL)).andExpect(status().isOk()).andExpect(jsonPath("$.size()").value(2))
				.andExpect(jsonPath("$[?(@.id == 28)].name").value("Apatruyando la ciudad"))
				.andExpect(jsonPath("$[?(@.id == 29)].name").value("Perdone que tendria para un cafe?"));
    }

    @Test
    void shouldFindWaiting() throws Exception {
        when(this.matchController.findWaiting().getBody()).thenReturn(List.of());

        mockMvc.perform(get(BASE_URL + "/joinable")).andExpect(status().isOk()).andExpect(jsonPath("$.size()").value(0));
    }

    @Test
    void shouldFindStarted() throws Exception {
        when(this.matchController.findWatchable().getBody()).thenReturn(List.of(mEmpezadaDTO));

        mockMvc.perform(get(BASE_URL + "/watchable")).andExpect(status().isOk()).andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[?(@.id == 30)].name").value("Esta partida ya ha empezado"));
    }

    @Test
	void shouldFindMatchById() throws Exception {
		when(this.matchService.findMatchById(m1.getId())).thenReturn(m1);
		mockMvc.perform(get(BASE_URL + "/{matchId}", m1.getId())).andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(m1.getId()))
				.andExpect(jsonPath("$.name").value(m1.getName()))
				.andExpect(jsonPath("$.mode").value(m1.getMode()));
	}

    @Test
	void shouldReturnNotFoundMatchById() throws Exception {
		when(this.matchService.findMatchById(m1.getId())).thenThrow(ResourceNotFoundException.class);
		mockMvc.perform(get(BASE_URL + "/{matchId}", m1.getId())).andExpect(status().isNotFound());
	}

    @Test
    void shouldFindMatchCurrentUserPlaying() throws Exception {
        when(this.userService.findCurrentUser()).thenReturn(j2);
        when(this.matchService.findCurrentMatchOfPlayer(any(User.class)).get()).thenReturn(mEmpezada);

        mockMvc.perform(get(BASE_URL + "/actual")).andExpect(status().isOk()).andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[?(@.id == 30)].name").value("Esta partida ya ha empezado"));
    }

    @Test
	void shouldCreateMatch() throws Exception {
		mockMvc.perform(post(BASE_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(m1))).andExpect(status().isCreated());
	}

    @Test
    void shouldAddNewPlayer() throws Exception {
        when(this.matchService.findMatchById(m1.getId())).thenReturn(m1);
        when(this.userService.findCurrentUser()).thenReturn(j2);
        when(this.matchService.addNewPlayer(m1, j2));

        mockMvc.perform(put(BASE_URL + "/join/{matchId}", m1.getId()).with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(m1))).andExpect(status().isOk())
				.andExpect(jsonPath("$.name").value("Apatruyando la ciudad"));
	}

    @Test
	void shouldDeleteOwnPlayerFromMatch() throws Exception {
		when(this.userService.findCurrentUser()).thenReturn(j1);
		doNothing().when(this.matchService).removePlayerFromMatch(Optional.of(m1), j1, j1);

		mockMvc.perform(delete(BASE_URL + "/exit").with(csrf()));
    }

    @Test
	void shouldDeleteMatch() throws Exception {
		when(this.matchService.findMatchById(any(Match.class).getId())).thenReturn(m1);
		doNothing().when(this.matchService).deleteMatch(m1.getId());

		mockMvc.perform(delete(BASE_URL + "/{matchId}", m1.getId()).with(csrf())).andExpect(status().isNoContent());
    }

    @Test
    void shouldDeleteOtherPlayerFromMatch() throws Exception {
        when(this.matchService.findMatchById(any(Match.class).getId())).thenReturn(mEmpezada);
        when(this.userService.findUserById(any(User.class).getId())).thenReturn(j3);
        when(this.userService.findCurrentUser()).thenReturn(j2);
		doNothing().when(this.matchService).removePlayerFromMatch(Optional.of(mEmpezada), j3, j2);

		mockMvc.perform(delete(BASE_URL + "/{matchId}/player/{playerId}",m1.getId(),j1.getId()).with(csrf()));
    }

    @Test
    void shouldNotDeleteOtherPlayerFromNotFoundMatch() throws Exception {
        when(this.matchService.findMatchById(any(Match.class).getId())).thenThrow(ResourceNotFoundException.class);
        when(this.userService.findUserById(any(User.class).getId())).thenReturn(j3);
        when(this.userService.findCurrentUser()).thenReturn(j2);
		doNothing().when(this.matchService).removePlayerFromMatch(Optional.of(mEmpezada), j3, j2);

		mockMvc.perform(delete(BASE_URL + "/{matchId}/player/{playerId}",m1.getId(),j1.getId()).with(csrf())).andExpect(status().isNotFound());
    }

    @Test
    void shouldNotDeleteOtherNotFoundPlayerFromMatch() throws Exception {
        when(this.matchService.findMatchById(any(Match.class).getId())).thenReturn(mEmpezada);
        when(this.userService.findUserById(any(User.class).getId())).thenThrow(ResourceNotFoundException.class);
        when(this.userService.findCurrentUser()).thenReturn(j2);
		doNothing().when(this.matchService).removePlayerFromMatch(Optional.of(mEmpezada), j3, j2);

		mockMvc.perform(delete(BASE_URL + "/{matchId}/player/{playerId}",m1.getId(),j1.getId()).with(csrf())).andExpect(status().isNotFound());
    }
}
