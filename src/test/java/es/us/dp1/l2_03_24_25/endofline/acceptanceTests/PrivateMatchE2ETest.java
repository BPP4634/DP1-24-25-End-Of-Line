package es.us.dp1.l2_03_24_25.endofline.acceptanceTests;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import com.fasterxml.jackson.databind.ObjectMapper;

import es.us.dp1.l2_03_24_25.endofline.auth.payload.request.LoginRequest;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
import es.us.dp1.l2_03_24_25.endofline.match.MatchRepository;
import es.us.dp1.l2_03_24_25.endofline.match.payload.CreateMatch;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserRepository;

@ExtendWith(SpringExtension.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, classes = {
        es.us.dp1.l2_03_24_25.endofline.GameApplication.class })
@DirtiesContext
public class PrivateMatchE2ETest {

    private static final String BASE_URL = "/api/v1";

    @Autowired
    private WebApplicationContext context;
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private MatchRepository matchRepository;

    private LoginRequest loginRequest, loginRequest2;
    private CreateMatch createMatch;
    private User u1, u2, u3;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders
                .webAppContextSetup(context)
                .apply(SecurityMockMvcConfigurers.springSecurity())
                .build();

        loginRequest = new LoginRequest();
        loginRequest.setUsername("josmorcor3");
        loginRequest.setPassword("0wn3r");

        loginRequest2 = new LoginRequest();
        loginRequest2.setUsername("cks4123");
        loginRequest2.setPassword("0wn3r");

        createMatch = new CreateMatch();
        createMatch.setName("Partida E2E");
        createMatch.setMaxPlayers(2);
        createMatch.setMode(MatchMode.BATTLEROYALE);
        createMatch.setMatchGuests(List.of(loginRequest2.getUsername()));

    }

    @Test
    @WithMockUser(username = "josmorcor3", authorities = { "PLAYER" })
    public void shouldLogInAndCreateAPrivateMatch() throws Exception {

        // El usuario josmorcor3 inicia sesión
        mockMvc.perform(post(BASE_URL + "/auth/signin").with(csrf()).contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginRequest))).andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value(loginRequest.getUsername()));

        u1 = userRepository.findByUsername(loginRequest.getUsername()).get();

        assertTrue(u1.getOnline().equals(true));

        u2 = userRepository.findByUsername(loginRequest2.getUsername()).get();

        // El usuario josmorcor3 acepta la petición de amistad de cks4123
        mockMvc.perform(put(BASE_URL + "/users/" + u1.getId() + "/friendrequests/" + u2.getId())
                .with(csrf())).andExpect(status().isOk())
                .andExpect(jsonPath("$.friends").value("cks4123"));

        List<User> friendsRequests = userRepository.findAllFriends(u1.getId(), PageRequest.of(0, Integer.MAX_VALUE))
                .toList();
        assertTrue(friendsRequests.stream().map(u -> u.getId()).toList().contains(u2.getId()));

        List<Match> intialMatches = (List<Match>) matchRepository.findAll();
        int matchCount = intialMatches.size();

        // El usuario josmorcor3 crea una partida privada con cks4123 como único
        // invitado
        mockMvc.perform(post(BASE_URL + "/matches").with(csrf()).contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(createMatch))).andExpect(status().isCreated());

        List<Match> finalMatches = (List<Match>) matchRepository.findAll();
        int matchFinalCount = finalMatches.size();

        assertTrue(matchCount + 1 == matchFinalCount);
    }

    @Test
    @WithMockUser(username = "cks4123", authorities = { "PLAYER" })
    public void shouldLogInAndJoinAMatch() throws Exception {

        // El usuario cks4123 inicia sesión
        mockMvc.perform(post(BASE_URL + "/auth/signin").with(csrf()).contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginRequest2))).andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value(loginRequest2.getUsername()));

        u2 = userRepository.findByUsername(loginRequest2.getUsername()).get();

        assertTrue(u2.getOnline().equals(true));

        Match match = matchRepository.findById(100).get();
        Integer numPlayers = match.getPlayers().size();

        // El usuario cks4123 se une a la partida creada por el usuario josmorcor3
        mockMvc.perform(post(BASE_URL + "/matches/" + match.getId() + "/users/" + u2.getId()).with(csrf()))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.name").value("Partida E2E"));

        Integer finalNumPlayers = matchRepository.findById(match.getId()).get().getPlayers().size();

        assertTrue(numPlayers + 1 == finalNumPlayers);
    }

    @Test
    @WithMockUser(username = "josmorcor3", authorities = { "PLAYER" })
    public void shouldStartPrivateMatch() throws Exception {

        Match match = matchRepository.findById(100).get();

        assertTrue(match.getStartDate() == null);

        // El usuario josmorcor3 arranca la partida previamente creada
        mockMvc.perform(patch(BASE_URL + "/matches/" + match.getId() +
                "/start").with(csrf())
                .contentType(MediaType.APPLICATION_JSON)).andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Partida E2E"))
                .andExpect(jsonPath("$.status").value("EMPEZADO"));

        assertTrue(matchRepository.findById(match.getId()).get().getStartDate() != null);

    }

    @Test
    @WithMockUser(username = "player7", authorities = { "PLAYER" })
    public void shouldNotWatchMatch() throws Exception {

        Match match = matchRepository.findById(100).get();
        u3 = userRepository.findByUsername("player7").get();

        // El usuario player7 intenta acceder a una partida privada
        mockMvc.perform(patch(BASE_URL + "/matches/" + match.getId() + "/spectate/" + u3.getId()).with(csrf())
                .contentType(MediaType.APPLICATION_JSON)).andExpect(status().isForbidden());
    }
}
