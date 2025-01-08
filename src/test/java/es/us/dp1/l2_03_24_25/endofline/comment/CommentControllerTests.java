package es.us.dp1.l2_03_24_25.endofline.comment;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.web.WebSecurityConfigurer;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import org.springframework.context.annotation.FilterType;
import es.us.dp1.l2_03_24_25.endofline.configuration.SecurityConfiguration;
import es.us.dp1.l2_03_24_25.endofline.exceptions.AccessDeniedException;

import com.fasterxml.jackson.databind.ObjectMapper;

import es.us.dp1.l2_03_24_25.endofline.comment.payload.CreateComment;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
import es.us.dp1.l2_03_24_25.endofline.match.MatchService;
import es.us.dp1.l2_03_24_25.endofline.user.Authorities;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;

@WebMvcTest(controllers = CommentRestController.class, excludeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = WebSecurityConfigurer.class), excludeAutoConfiguration = SecurityConfiguration.class)
public class CommentControllerTests {

    private static final String BASE_URL = "/api/v1/comments";

    @MockBean
    private CommentService cs;

    @MockBean
    private UserService us;

    @MockBean
    private MatchService ms;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private ObjectMapper objectMapper;

    private Match m1;
    private Comment c1;
    private User u1, u2;
    private Authorities auth;
    private CreateComment cc;

    @BeforeEach
    public void setup() {

        mockMvc = MockMvcBuilders
                .webAppContextSetup(context)
                .apply(SecurityMockMvcConfigurers.springSecurity())
                .build();

        auth = new Authorities();
        auth.setId(1);
        auth.setAuthority("PLAYER");

        u1 = new User();
        u1.setId(30);
        u1.setUsername("player1");
        u1.setAuthority(null);
        u1.setAuthority(auth);

        u2 = new User();
        u2.setId(31);
        u2.setUsername("player2");
        u2.setAuthority(null);
        u2.setAuthority(auth);

        m1 = new Match();
        m1.setId(30);
        m1.setName("Partida");
        m1.setMode(MatchMode.COOPERATIVE);
        m1.setStartDate(new Date());
        m1.setMaxPlayers(4);
        m1.setCreator(u1);
        m1.setPlayers(List.of(u1));
        m1.setLosers(List.of());
        m1.setTurn(1);
        m1.setRound(1);
        m1.setMatchOrder(List.of(u1));
        m1.setMatchGuests(List.of());

        c1 = new Comment();
        c1.setId(30);
        c1.setText("hola");
        c1.setMatch(m1);
        c1.setUser(u1);

        cc = new CreateComment();
        cc.setText("hola");
    }

    @Test
    @WithMockUser(username = "player1", authorities = { "PLAYER" })
    public void shouldGetAllMessagesOfMatch() throws Exception {
        when(ms.findMatchById(m1.getId())).thenReturn(m1);
        when(us.findCurrentUser()).thenReturn(u1);
        doNothing().when(ms).checkUserCanBeInMatch(m1, u1);
        when(cs.getAllMessagesOfMatch(m1)).thenReturn(new ArrayList<>(List.of(c1)));

        mockMvc.perform(get(BASE_URL + "/matches/" + m1.getId()).with(csrf()))
                .andExpect(status().isOk())
                .andExpect(content().string(objectMapper.writeValueAsString(List.of(new CommentDTO(c1)))));
    }

    @Test
    @WithMockUser(username = "player1", authorities = { "PLAYER" })
    public void shouldAddComment() throws Exception {
        when(us.findCurrentUser()).thenReturn(u1);
        when(us.findUserById(u1.getId())).thenReturn(u1);
        when(ms.findMatchById(m1.getId())).thenReturn(m1);
        doNothing().when(ms).checkUserCanBeInMatch(m1, u1);
        when(cs.addComment(any(), any(), any())).thenReturn(c1);

        mockMvc.perform(post(BASE_URL + "/matches/" + m1.getId() + "/users/" + u1.getId())
                .with(csrf()).contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(cc))).andExpect(status().isCreated())
                .andExpect(content().string(objectMapper.writeValueAsString(new CommentDTO(c1))));

    }

    @Test
    @WithMockUser(username = "player1", authorities = { "PLAYER" })
    public void shouldNotAddComment() throws Exception {
        when(us.findCurrentUser()).thenReturn(u1);
        when(us.findUserById(u1.getId())).thenReturn(u1);
        when(ms.findMatchById(m1.getId())).thenReturn(m1);
        doNothing().when(ms).checkUserCanBeInMatch(m1, u1);
        when(cs.addComment(any(), any(), any())).thenReturn(c1);

        mockMvc.perform(post(BASE_URL + "/matches/" + m1.getId() + "/users/" + u2.getId())
                .with(csrf()).contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(cc))).andExpect(status().isForbidden())
                .andExpect(result -> assertTrue(result.getResolvedException() instanceof AccessDeniedException));

    }
}
