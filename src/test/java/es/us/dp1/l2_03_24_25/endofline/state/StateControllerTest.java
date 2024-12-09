package es.us.dp1.l2_03_24_25.endofline.state;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDateTime;
import java.util.ArrayList;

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
import org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import com.fasterxml.jackson.databind.ObjectMapper;

import es.us.dp1.l2_03_24_25.endofline.card.CardService;
import es.us.dp1.l2_03_24_25.endofline.configuration.SecurityConfiguration;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
import es.us.dp1.l2_03_24_25.endofline.match.MatchService;
import es.us.dp1.l2_03_24_25.endofline.state.StateRestController;
import es.us.dp1.l2_03_24_25.endofline.state.StateService;
import es.us.dp1.l2_03_24_25.endofline.user.Authorities;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;

@WebMvcTest(controllers = StateRestController.class, excludeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = WebSecurityConfigurer.class), excludeAutoConfiguration = SecurityConfiguration.class)
public class StateControllerTest {

    private static final String BASE_URL = "/api/v1/states";

    @SuppressWarnings("unused")
	@Autowired
	private StateRestController stateController;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CardService cardService;

    @MockBean
    private StateService stateService;

    @MockBean
    private MatchService matchService;

    @MockBean
    private UserService userService;

    private Authorities aj1;
    private User j1,j5,j6;
    private Match m1,m2;
    private State s1;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders
                .webAppContextSetup(context)
                .apply(SecurityMockMvcConfigurers.springSecurity())
                .build();

        aj1 = new Authorities();
        aj1.setId(2);
        aj1.setAuthority("PLAYER");
        j1 = new User();
        j1.setId(4);
        j1.setUsername("player1");
        j1.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j1.setAuthority(aj1);
        j1.setMatchesWon(0);

        j5 = new User();
        j5.setId(8);
        j5.setUsername("player5");
        j5.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j5.setAuthority(aj1);
        j5.setMatchesWon(0);

        j6 = new User();
        j6.setId(15);
        j6.setUsername("bpp4634");
        j6.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");
        j6.setAuthority(aj1);
        j6.setMatchesWon(0);

        m1 = new Match();
        m1.setId(1);
        m1.setName("Partida empezada");
        m1.setMode(MatchMode.BATTLEROYALE);
        m1.setMaxPlayers(3);
        m1.setCreator(j1);
        ArrayList<User> m1Players = new ArrayList<>(); m1Players.add(j1);m1Players.add(j5);
        m1.setPlayers(m1Players);

        m2 = new Match();
        m2.setId(29);
        m2.setName("Perdone que tendria para un cafe?");
        m2.setMode(MatchMode.BATTLEROYALE);
        m2.setMaxPlayers(2);
        m2.setCreator(j6);
        ArrayList<User> m2Players = new ArrayList<>(); m2Players.add(j6);
        m2.setPlayers(m2Players);

        s1 = new State();
        s1.setId(1);
        s1.setEnergy(1);
        s1.setStartTime(LocalDateTime.of(2022, 2, 11, 22, 22, 0));
        s1.setPlayer(j5);
        s1.setMatch(m1);
        s1.setEnergyType(EnergyType.EXTRA_GAS);
    }

    @Test
    @WithMockUser(value = "admin1", authorities = { "ADMIN" })
    void shouldFindStateOfPlayerInMatch() throws Exception {
        when(matchService.findMatchById(m1.getId())).thenReturn(m1);
        when(userService.findUserById(j1.getId())).thenReturn(j1);
        when(stateService.getTurnOfPlayer(m1, j1)).thenReturn(s1);

        mockMvc.perform(get(BASE_URL + "/matches/"+m1.getId()+"/users/"+j1.getId())).andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(s1.getId()))
                .andExpect(jsonPath("$.energy").value(s1.getEnergy()))
                .andExpect(jsonPath("$.match.id").value(m1.getId()))
                .andExpect(jsonPath("$.user.id").value(j1.getId()));
    }

    @Test
    @WithMockUser(value = "admin1", authorities = { "ADMIN" })
    void shouldNotFindStateOfPlayerInMatch() throws Exception {
        when(this.stateService.getTurnOfPlayer(m1,j6)).thenThrow(ResourceNotFoundException.class);
		mockMvc.perform(get(BASE_URL + "/matches/"+m1.getId()+"/users/"+j6.getId())).andExpect(status().isNotFound());
    }
    
    @Test
    @WithMockUser(value = "user1", authorities = { "USER" })
    void shouldUseEnergySuccessfully() throws Exception {

    
        when(userService.findCurrentUser()).thenReturn(j1);
        when(matchService.findMatchById(m1.getId())).thenReturn(m1);
        when(userService.findUserById(j1.getId())).thenReturn(j1);
        when(stateService.getTurnOfPlayer(m1, j1)).thenReturn(s1);

        doNothing().when(cardService).createNewCard(m1, j1);
        doNothing().when(stateService).saveState(any(State.class));
    
        mockMvc.perform(patch("/api/v1/states/matches/{matchId}/users/{userId}/energy/{energyType}", m1.getId(), j1.getId(), EnergyType.REVERSE)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.energy").value(1))
                .andExpect(jsonPath("$.energyType").isEmpty());
    }
    
    
}
