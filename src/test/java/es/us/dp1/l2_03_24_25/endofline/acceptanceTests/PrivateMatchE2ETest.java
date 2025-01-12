package es.us.dp1.l2_03_24_25.endofline.acceptanceTests;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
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
import es.us.dp1.l2_03_24_25.endofline.comment.Comment;
import es.us.dp1.l2_03_24_25.endofline.comment.CommentRepository;
import es.us.dp1.l2_03_24_25.endofline.comment.payload.CreateComment;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
import es.us.dp1.l2_03_24_25.endofline.match.MatchRepository;
import es.us.dp1.l2_03_24_25.endofline.match.payload.CreateMatch;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserRepository;
import es.us.dp1.l2_03_24_25.endofline.user.payload.CreateFriendRequest;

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
    @Autowired
    private CommentRepository commentRepository;

    private LoginRequest loginRequest, loginRequest2;
    private CreateFriendRequest createFriendRequest;
    private CreateMatch createMatch;
    private CreateComment createComment;
    private User u1, u2, u3;
    private Match match;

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

        createFriendRequest = new CreateFriendRequest();
        createFriendRequest.setUsername("cks4123");

        createMatch = new CreateMatch();
        createMatch.setName("Partida E2E");
        createMatch.setMaxPlayers(2);
        createMatch.setMode(MatchMode.BATTLEROYALE);
        createMatch.setMatchGuests(List.of(loginRequest.getUsername()));

        createComment = new CreateComment();
        createComment.setText("hola");

    }

    @Test
    @WithMockUser(username = "josmorcor3", authorities = { "PLAYER" })
    public void shouldLogInAndSendFriendRequest() throws Exception {

        // El usuario josmorcor3 inicia sesión
        mockMvc.perform(post(BASE_URL + "/auth/signin").with(csrf()).contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginRequest))).andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value(loginRequest.getUsername()));

        u1 = userRepository.findByUsername(loginRequest.getUsername()).get();
        assertTrue(u1.getOnline().equals(true));

        //El usuario josmorcor3 envía una invitación de amistad al usuario cks4123
        mockMvc.perform(post(BASE_URL + "/users/" + u1.getId() +"/friendrequests")
				.with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(createFriendRequest))).andExpect(status().isCreated());

        u2 = userRepository.findByUsername(loginRequest2.getUsername()).get();
        List<User> friendRequestsOfU2 = userRepository.findAllFriendRequests(u2.getId(), PageRequest.of(0, Integer.MAX_VALUE)).toList();
        assertTrue(friendRequestsOfU2.stream().map(u->u.getId()).toList().contains(u1.getId()));

    }

    @Test
    @WithMockUser(username = "cks4123", authorities = { "PLAYER" })
    public void shouldLogInAndCreateAPrivateMatch() throws Exception {

        // El usuario cks4123 inicia sesión
        mockMvc.perform(post(BASE_URL + "/auth/signin").with(csrf()).contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginRequest2))).andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value(loginRequest2.getUsername()));

        u2 = userRepository.findByUsername(loginRequest2.getUsername()).get();
        assertTrue(u2.getOnline().equals(true));

        u1 = userRepository.findByUsername(loginRequest.getUsername()).get();

        // El usuario cks4123 acepta la invitación de amistad de josmorcor3
        mockMvc.perform(patch(BASE_URL + "/users/" + u2.getId() + "/friendrequests/" + u1.getId())
                .with(csrf())).andExpect(status().isOk())
                .andExpect(jsonPath("$.friends").value("josmorcor3"));

        List<User> friends = userRepository.findAllFriends(u2.getId(), PageRequest.of(0, Integer.MAX_VALUE))
                .toList();
        assertTrue(friends.stream().map(u -> u.getId()).toList().contains(u1.getId()));

        List<Match> initialMatches = (List<Match>) matchRepository.findAll();
        int matchCount = initialMatches.size();

        // El usuario cks4123 crea una partida privada con josmorcor3 como único invitado
        mockMvc.perform(post(BASE_URL + "/matches").with(csrf()).contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(createMatch))).andExpect(status().isCreated());

        List<Match> finalMatches = (List<Match>) matchRepository.findAll();
        int matchFinalCount = finalMatches.size();
        assertEquals(matchCount + 1, matchFinalCount);
    }

    @Test
    @WithMockUser(username = "josmorcor3", authorities = { "PLAYER" })
    public void shouldJoinPrivateMatch() throws Exception {

        match = matchRepository.findById(100).get();
        Integer numPlayers = match.getPlayers().size();

        u1 = userRepository.findByUsername(loginRequest.getUsername()).get();

        // El usuario josmorcor3 se une a la partida creada por el usuario cks4321
        mockMvc.perform(post(BASE_URL + "/matches/" + match.getId() + "/users/" + u1.getId()).with(csrf()))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.name").value("Partida E2E"));

        Integer finalNumPlayers = matchRepository.findById(match.getId()).get().getPlayers().size();

        assertEquals(numPlayers + 1, finalNumPlayers);
    }

    @Test
    @WithMockUser(username = "cks4123", authorities = { "PLAYER" })
    public void shouldStartPrivateMatch() throws Exception {

        match = matchRepository.findById(100).get();
        assertTrue(match.getStartDate() == null);

        // El usuario cks4321 arranca la partida previamente creada
        mockMvc.perform(patch(BASE_URL + "/matches/" + match.getId() +
                "/start").with(csrf())
                .contentType(MediaType.APPLICATION_JSON)).andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Partida E2E"))
                .andExpect(jsonPath("$.status").value("STARTED"));

        assertTrue(matchRepository.findById(match.getId()).get().getStartDate() != null);

        u2 = userRepository.findByUsername(loginRequest2.getUsername()).get();
        List<Comment> initialComments = commentRepository.findByMatchId(match.getId());
        int commentsCount = initialComments.size();

        //El usuario cks4321 escribe un mensaje en el chat de la partida
        mockMvc.perform(post(BASE_URL + "/comments/matches/" + match.getId() + "/users/" + u2.getId())
                .with(csrf()).contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(createComment))).andExpect(status().isCreated());

        List<Comment> finalComments = commentRepository.findByMatchId(match.getId());
        int finalCommentsCount = finalComments.size();
        assertEquals(commentsCount + 1, finalCommentsCount);
    }

    @Test
    @WithMockUser(username = "player1", authorities = { "PLAYER" })
    public void shouldNotWatchMatch() throws Exception {

        match = matchRepository.findById(100).get();
        u3 = userRepository.findByUsername("player1").get();

        // El usuario player7 intenta acceder a una partida privada
        mockMvc.perform(patch(BASE_URL + "/matches/" + match.getId() + "/spectate/" + u3.getId()).with(csrf())
                .contentType(MediaType.APPLICATION_JSON)).andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "josmorcor3", authorities = { "PLAYER" })
    public void shouldExitMatchaAndLogOut() throws Exception {

        match = matchRepository.findById(100).get();
        u1 = userRepository.findByUsername(loginRequest.getUsername()).get();
        u2 = userRepository.findByUsername(loginRequest2.getUsername()).get();

        // El usuario josmorcor3 abandona la partida privada
        mockMvc.perform(delete(BASE_URL + "/matches/" + match.getId() + "/users/" + u1.getId())
        .with(csrf())).andExpect(status().isOk());

        assertFalse(match.getPlayers().contains(u1));

        // Se actualiza el estado de la partida
        mockMvc.perform(get(BASE_URL + "/matches/{matchId}", match.getId()))
                                .andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(match.getId()))
				.andExpect(jsonPath("$.name").value(match.getName()))
				.andExpect(jsonPath("$.mode").value(match.getMode().toString()));

        match = matchRepository.findById(100).get();
        assertTrue(match.getEndDate() != null);
        assertTrue(match.getWinners().stream().map(u -> u.getId()).toList().contains(u2.getId()));

        // El usuario josmorcor3 cierra sesión
        mockMvc.perform(patch(BASE_URL + "/auth/logout/{userId}", u1.getId())
				.with(csrf())).andExpect(status().isOk())
				.andExpect(jsonPath("$.message").value("User logged out successfully"));

        u1 = userRepository.findByUsername(loginRequest.getUsername()).get();
        assertTrue(u1.getOnline().equals(false));
    }
}
