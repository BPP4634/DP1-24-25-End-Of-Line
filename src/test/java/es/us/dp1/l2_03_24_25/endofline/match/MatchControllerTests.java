package es.us.dp1.l2_03_24_25.endofline.match;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.http.MediaType;
import es.us.dp1.l2_03_24_25.endofline.user.Authorities;
import es.us.dp1.l2_03_24_25.endofline.user.User;

import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class MatchControllerTests {
    
    private static final String BASE_URL = "/api/v1/matches";

    @SuppressWarnings("unused")
	@Autowired
    private MatchRestController matchRestController;


    @Autowired
    private WebApplicationContext context;

    @Autowired
	private ObjectMapper objectMapper;

	private MockMvc mockMvc;

    private User j1, j5, j6;
    private Authorities aj1;
    private Match m1, m2;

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
        
    }

    
    @Test
    void shouldFindAll() throws Exception {
        mockMvc.perform(get(BASE_URL)).andExpect(status().isOk()).andExpect(jsonPath("$.size()").value(4))
        .andExpect(jsonPath("$[?(@.id == 1)].name").value("Partida empezada"));
    }


    //2 siguientes test a cambiar
    @Test
    void shouldFindWaiting() throws Exception {
        mockMvc.perform(get(BASE_URL + "/joinable")).andExpect(status().isOk()).andExpect(jsonPath("$.size()").value(1))
        .andExpect(jsonPath("$[?(@.id == 2)].name").value("Partida esperando"));
    }

    @Test
    void shouldFindStarted() throws Exception {
        mockMvc.perform(get(BASE_URL + "/watchable")).andExpect(status().isOk()).andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[?(@.id == 1)].name").value("Partida empezada"));
    }

    @Test
	void shouldFindMatchById() throws Exception {
		mockMvc.perform(get(BASE_URL + "/{matchId}", m1.getId()))
				.andExpect(jsonPath("$.id").value(m1.getId()))
				.andExpect(jsonPath("$.name").value(m1.getName()))
				.andExpect(jsonPath("$.mode").value(m1.getMode().toString()));
	}

    @Test
	void shouldReturnNotFoundMatchById() throws Exception {
		mockMvc.perform(get(BASE_URL + "/{matchId}", m2.getId())).andExpect(status().isNotFound());
	}

    @Test
    @WithMockUser(username = "player1")
    void shouldFindMatchCurrentUserPlaying() throws Exception {
        mockMvc.perform(get(BASE_URL + "/actual")).andExpect(jsonPath("$.id").value(m1.getId()))
        .andExpect(jsonPath("$.name").value(m1.getName()))
        .andExpect(jsonPath("$.mode").value(m1.getMode().toString()));
    }

    
    @Test
    @WithMockUser(value = "admin1", authorities = { "ADMIN" })
	void shouldCreateMatch() throws Exception {
		mockMvc.perform(post(BASE_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(m2))).andExpect(status().isCreated());
	}

    @Test
    @WithMockUser(value = "bpp4634")
    void shouldAddNewPlayer() throws Exception {

        mockMvc.perform(put(BASE_URL + "/join/{matchId}", m1.getId()).with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(m1))).andExpect(status().isOk())
				.andExpect(jsonPath("$.name").value("Partida empezada"));
	}

    @Test
	void shouldDeleteOwnPlayerFromMatch() throws Exception {

		mockMvc.perform(delete(BASE_URL + "/exit").with(csrf()));
    }

    @Test
	void shouldDeleteMatch() throws Exception {

		mockMvc.perform(delete(BASE_URL + "/{matchId}", 4).with(csrf())).andExpect(status().isNoContent());
    }

    @Test
    void shouldDeleteOtherPlayerFromMatch() throws Exception {

		mockMvc.perform(delete(BASE_URL + "/{matchId}/player/{playerId}",m1.getId(),j1.getId()).with(csrf()));
    }

    @Test
    void shouldNotDeleteOtherPlayerFromNotFoundMatch() throws Exception {
		mockMvc.perform(delete(BASE_URL + "/{matchId}/player/{playerId}",m2.getId(),j1.getId()).with(csrf())).andExpect(status().isNotFound());
    }

    @Test
    void shouldNotDeleteOtherNotFoundPlayerFromMatch() throws Exception {
		mockMvc.perform(delete(BASE_URL + "/{matchId}/player/{playerId}",m1.getId(),j6.getId()).with(csrf())).andExpect(status().isNotFound());
    }
}
