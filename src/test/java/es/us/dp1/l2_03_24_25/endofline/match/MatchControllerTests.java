package es.us.dp1.l2_03_24_25.endofline.match;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.ArrayList;
import java.util.List;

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

import es.us.dp1.l2_03_24_25.endofline.match.payload.CreateMatch;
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
    private CreateMatch c1;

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
        m2.setMatchGuests(List.of());

        c1 = new CreateMatch();
        c1.setMaxPlayers(8);
        c1.setMode(MatchMode.BATTLEROYALE);
        c1.setName("Hola");
        c1.setMatchGuests(List.of());
    }

    
    @Test
    @WithMockUser(username = "player1", authorities = "PLAYER")
    void shouldFindAll() throws Exception {
        mockMvc.perform(get(BASE_URL)).andExpect(status().isOk()).andExpect(jsonPath("$.size()").value(11))
        .andExpect(jsonPath("$.content[?(@.id == 1)].name").value("Partida empezada"));
    }


    @Test
    @WithMockUser(username = "player3", authorities = "PLAYER")
    void shouldFindWaiting() throws Exception {
        mockMvc.perform(get(BASE_URL + "?filter=joinable")).andExpect(status().isOk()).andExpect(jsonPath("$.size()").value(11))
        .andExpect(jsonPath("$.content[?(@.id == 2)].name").value("Partida esperando"));
    }

    @Test
    @WithMockUser(username = "player1", authorities = "PLAYER")
    void shouldFindWatchable() throws Exception {
        mockMvc.perform(get(BASE_URL + "?filter=watchable")).andExpect(status().isOk()).andExpect(jsonPath("$.size()").value(11))
                .andExpect(jsonPath("$.content[?(@.id == 1)].name").value("Partida empezada"));
    }

    @Test
    @WithMockUser(username = "player1", authorities = "PLAYER")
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
    @WithMockUser(value = "bpp4634", authorities = "PLAYER")
	void shouldCreateMatch() throws Exception {
		mockMvc.perform(post(BASE_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(c1))).andExpect(status().isCreated());
	}

    @Test
	void shouldNotCreateMatch() throws Exception {
		mockMvc.perform(post(BASE_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(c1))).andExpect(status().isForbidden());
	}

    @Test
    @WithMockUser(value = "player3")
	void shouldNotCreateMatchIfAlreadyInAMatch() throws Exception {
		mockMvc.perform(post(BASE_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(c1))).andExpect(status().isForbidden());
	}

    @Test
	void shouldFindMatchesOfUser() throws Exception {
        mockMvc.perform(get(BASE_URL+"/users/{userId}?filter=started",j1.getId())).andExpect(status().isOk()).andExpect(jsonPath("$.size()").value(1))
        .andExpect(jsonPath("$[?(@.id == 1)].name").value("Partida empezada"));
	}

    @Test
    @WithMockUser(value = "bbp9011")
    void shouldAddNewPlayer() throws Exception {
        mockMvc.perform(post(BASE_URL + "/{matchId}/users/{userId}", 2, 17).with(csrf())
				).andExpect(status().isCreated()).andExpect(jsonPath("$.name").value("Partida esperando"));
	}

    @Test
    @WithMockUser(value = "bpp4634", authorities = "PLAYER")
    void shouldNotAddNewPlayerNotAllowed() throws Exception {
        mockMvc.perform(post(BASE_URL + "/{matchId}/users/{userId}", 2, 5)
				).andExpect(status().isForbidden());
	}

    @Test
    @WithMockUser(value = "bbp9011")
    void shouldNotAddNewPlayerNotFound() throws Exception {
        mockMvc.perform(post(BASE_URL + "/{matchId}/users/{userId}", 2, 160).with(csrf())
				).andExpect(status().isNotFound());
	}

    @Test
    @WithMockUser(value = "bbp9011")
    void shouldNotAddNewPlayerToNotWaitingMatch() throws Exception {
        mockMvc.perform(post(BASE_URL + "/{matchId}/users/{userId}", 1, 15).with(csrf())
        ).andExpect(status().isForbidden());
	}

    @Test
    @WithMockUser(value = "LuckyNacho")
	void shouldStartMatch() throws Exception {
        mockMvc.perform(patch(BASE_URL + "/{matchId}/start", 3).with(csrf())
            .contentType(MediaType.APPLICATION_JSON)).andExpect(status().isOk())
			.andExpect(jsonPath("$.name").value("Partida completa esperando"))
            .andExpect(jsonPath("$.status").value("EMPEZADO"));
    }

    @Test
    @WithMockUser(value = "Meowsky")
	void shouldNotStartMatch() throws Exception {
        mockMvc.perform(patch(BASE_URL + "/{matchId}/start", 200).with(csrf())
            .contentType(MediaType.APPLICATION_JSON)).andExpect(status().isNotFound());

        mockMvc.perform(patch(BASE_URL + "/{matchId}/start", 3).with(csrf())
            .contentType(MediaType.APPLICATION_JSON)).andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(value = "Forever_alone")
	void shouldNotStartIncompleteMatch() throws Exception {
        mockMvc.perform(patch(BASE_URL + "/{matchId}/start", 5).with(csrf())
        .contentType(MediaType.APPLICATION_JSON)).andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(value = "player7")
	void shouldNotStartIncompleteCooperativeMatch() throws Exception {
        mockMvc.perform(patch(BASE_URL + "/{matchId}/start", 4).with(csrf())
        .contentType(MediaType.APPLICATION_JSON)).andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(value = "player1")
	void shouldNotStartStartedMatch() throws Exception {
        mockMvc.perform(patch(BASE_URL + "/{matchId}/start", 1).with(csrf())
        .contentType(MediaType.APPLICATION_JSON)).andExpect(status().isForbidden());
    }


    @Test
	void shouldDeleteOwnPlayerFromMatch() throws Exception {
		mockMvc.perform(delete(BASE_URL + "/exit").with(csrf()));
    }

    @Test
    @WithMockUser(value = "admin1")
	void shouldDeleteMatch() throws Exception {
		mockMvc.perform(delete(BASE_URL + "/{matchId}", 4).with(csrf())).andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(value = "LuckyNacho")
	void shouldNotDeleteMatch() throws Exception {
		mockMvc.perform(delete(BASE_URL + "/{matchId}", 4).with(csrf())).andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(value = "LuckyNacho")
    void shouldKickPlayerFromMatch() throws Exception {
		mockMvc.perform(delete(BASE_URL + "/{matchId}/users/{playerId}",3,25).with(csrf())).andExpect(status().isOk());
    }

    @Test
    @WithMockUser(value = "Nano")
    void shoulDeleteOwnPlayerFromMatch() throws Exception {
		mockMvc.perform(delete(BASE_URL + "/{matchId}/users/{playerId}",3,24).with(csrf())).andExpect(status().isOk());
    }

    @Test
    @WithMockUser(value = "player1")
    void shouldNotDeleteOtherPlayerFromNotFoundMatch() throws Exception {
		mockMvc.perform(delete(BASE_URL + "/{matchId}/users/{playerId}",m2.getId(),j1.getId()).with(csrf())).andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(value = "LuckyNacho")
    void shouldNotDeleteOtherNotFoundPlayerFromMatch() throws Exception {
		mockMvc.perform(delete(BASE_URL + "/{matchId}/users/{playerId}",3,30).with(csrf())).andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(value = "admin1", authorities = "ADMIN")
	void shouldSpectateMatchBeingAdmin() throws Exception {
        mockMvc.perform(patch(BASE_URL + "/{matchId}/spectate/{userId}", 1, 1).with(csrf())
            .contentType(MediaType.APPLICATION_JSON)).andExpect(status().isOk());
    }

    @Test
    @WithMockUser(value = "player7", authorities = "PLAYER")
	void shouldSpectateMatchBeingPlayer() throws Exception {
        mockMvc.perform(patch(BASE_URL + "/{matchId}/spectate/{userId}", 1, 10).with(csrf())
            .contentType(MediaType.APPLICATION_JSON)).andExpect(status().isOk());
    }

    @Test
    @WithMockUser(value = "Random", authorities = "PLAYER")
	void shouldSpectateMatchBeingFriend() throws Exception {
        mockMvc.perform(patch(BASE_URL + "/{matchId}/spectate/{userId}", 1, 28).with(csrf())
            .contentType(MediaType.APPLICATION_JSON)).andExpect(status().isOk());
    }

    @Test
    @WithMockUser(value = "Meowsky")
	void shouldNotSpectateMatch() throws Exception {
        mockMvc.perform(patch(BASE_URL + "/{matchId}/spectate/{userId}", 200, 20).with(csrf())
            .contentType(MediaType.APPLICATION_JSON)).andExpect(status().isNotFound());

        mockMvc.perform(patch(BASE_URL + "/{matchId}/spectate/{userId}", 1, 20).with(csrf())
            .contentType(MediaType.APPLICATION_JSON)).andExpect(status().isForbidden());

        mockMvc.perform(patch(BASE_URL + "/{matchId}/spectate/{userId}", 1, 26).with(csrf())
        .contentType(MediaType.APPLICATION_JSON)).andExpect(status().isForbidden());
    }

}
