package es.us.dp1.l2_03_24_25.endofline.card;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;

import es.us.dp1.l2_03_24_25.endofline.exceptions.AccessDeniedException;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
import es.us.dp1.l2_03_24_25.endofline.match.MatchService;
import es.us.dp1.l2_03_24_25.endofline.user.Authorities;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;

import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class CardControllerTests {

    private static final String BASE_URL = "/api/v1/cards";

    @MockBean
    private CardService cs;

    @MockBean
    private MatchService ms;

    @MockBean
    private UserService us;

	private MockMvc mockMvc;

    @Autowired
    private WebApplicationContext context;

    @Autowired
	private ObjectMapper objectMapper;

    private User j1, j5;
    private Authorities aj1;
    private Match m;
    private Card c1, c2, c3;
    private Card newCard1, newCard2;

    @BeforeEach
    public void setup() {
        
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

        m = new Match();
        m.setId(25);
        m.setName("testMatch");
        m.setStartDate(new Date());
        m.setCreator(j1);
        m.setMaxPlayers(8);
        m.setPlayers(List.of(j1, j5));
        m.setMode(MatchMode.BATTLEROYALE);
        m.setLosers(List.of());
        m.setTurn(1);
        m.setRound(1);
        m.setMatchOrder(List.of(j1, j5));

        RawCard r1 = new RawCard();
        r1.setId(19);

        c1 = new Card();
        c1.setId(90);
        c1.setMatch(m);
        c1.setPlayer(j1);
        c1.setRawCard(r1);

        c2 = new Card();
        c2.setId(91);
        c2.setMatch(m);
        c2.setPlayer(j5);
        c2.setX(5);
        c2.setY(3);
        c2.setPlacedDate(LocalDateTime.now().minusMinutes(2));
        c2.setRotation(0);
        c2.setRawCard(r1);

        c3 = new Card();
        c3.setId(92);
        c3.setMatch(m);
        c3.setPlayer(j5);
        c3.setX(5);
        c3.setY(2);
        c3.setPlacedDate(LocalDateTime.now());
        c3.setRotation(0);
        c3.setRawCard(r1);

        newCard1 = new Card();
        newCard1.setId(93);
        newCard1.setMatch(m);
        newCard1.setPlayer(j1);
        newCard1.setX(5);
        newCard1.setY(1);
        newCard1.setPlacedDate(LocalDateTime.now().plusMinutes(1));
        newCard1.setRotation(0);
        newCard1.setRawCard(r1);

        newCard2 = new Card();
        newCard2.setId(94);
        newCard2.setMatch(m);
        newCard2.setPlayer(j1);
        newCard2.setX(6);
        newCard2.setY(1);
        newCard2.setPlacedDate(LocalDateTime.now().plusMinutes(2));
        newCard2.setRotation(1);
        newCard2.setRawCard(r1);
    }

    @Test
    @WithMockUser(username = "player1", authorities = "PLAYER")
    public void searchAllCardsInHandOfMatch() throws Exception{

        when(ms.findMatchById(anyInt())).thenReturn(m);
        when(cs.getAllCards(m, false)).thenReturn(List.of(c1));

        mockMvc.perform(
            get(BASE_URL + "/matches/" + m.getId() + "?placed=false")
            .with(csrf())
        ).andExpect(status().isOk())
        .andExpect(content().string(objectMapper.writeValueAsString(List.of(new CardResponseDTO(c1)))));

    }    

    @Test
    @WithMockUser(username = "player1", authorities = "PLAYER")
    public void searchAllCardsPlacedOfMatch() throws Exception{

        when(ms.findMatchById(anyInt())).thenReturn(m);
        when(cs.getAllCards(m, true)).thenReturn(List.of(c2, c3));

        mockMvc.perform(
            get(BASE_URL + "/matches/" + m.getId() + "?placed=true")
            .with(csrf())
        ).andExpect(status().isOk())
        .andExpect(content().string(objectMapper.writeValueAsString(List.of(new CardResponseDTO(c2), new CardResponseDTO(c3)))));
    }

    @Test
    @WithMockUser(username = "player1", authorities = "PLAYER")
    public void searchAllCardsInHandOfPlayerInMatch() throws Exception{

        when(ms.findMatchById(anyInt())).thenReturn(m);
        when(us.findUserById(anyInt())).thenReturn(j1);
        when(cs.getAllCardsOfPlayer(m, j1, false)).thenReturn(List.of(c1));

        mockMvc.perform(
            get(BASE_URL + "/matches/" + m.getId() + "/users/" + j1.getId() + "?placed=false")
            .with(csrf())
        ).andExpect(status().isOk())
        .andExpect(content().string(objectMapper.writeValueAsString(List.of(new CardResponseDTO(c1)))));
    }

    @Test
    @WithMockUser(username = "player1", authorities = "PLAYER")
    public void searchAllCardsPlacedOfPlayerInMatch() throws Exception{

        when(ms.findMatchById(anyInt())).thenReturn(m);
        when(us.findUserById(anyInt())).thenReturn(j5);
        when(cs.getAllCardsOfPlayer(m, j5, true)).thenReturn(List.of(c2, c3));

        mockMvc.perform(
            get(BASE_URL + "/matches/" + m.getId() + "/users/" + j5.getId() + "?placed=true")
            .with(csrf())
        ).andExpect(status().isOk())
        .andExpect(content().string(objectMapper.writeValueAsString(List.of(new CardResponseDTO(c2), new CardResponseDTO(c3)))));
    }

    @Test
    @WithMockUser(username = "player1", authorities = "PLAYER")
    public void shouldChangeFirstCards() throws Exception {
        
        when(us.findCurrentUser()).thenReturn(j5);
        when(ms.findMatchById(anyInt())).thenReturn(m);
        when(us.findUserById(anyInt())).thenReturn(j5);
        when(cs.getAllCardsOfPlayer(m, j5, false)).thenReturn(List.of(c2,c3));

        mockMvc.perform(put(BASE_URL + "/matches/" + m.getId() + "/users/" + j5.getId()).with(csrf()))
        .andExpect(status().isOk()).andExpect(content().string(objectMapper.writeValueAsString(List.of(new CardResponseDTO(c2), new CardResponseDTO(c3)))));
    }

    @Test
    @WithMockUser(username = "player1", authorities = "PLAYER")
    public void shouldNotChangeFirstCardsOfOtherUser() throws Exception {
        
        when(us.findCurrentUser()).thenReturn(j5);
        when(ms.findMatchById(anyInt())).thenReturn(m);
        when(us.findUserById(anyInt())).thenReturn(j1);

        mockMvc.perform(put(BASE_URL + "/matches/" + m.getId() + "/users/" + j1.getId()).with(csrf()))
                .andExpect(status().isForbidden())
				.andExpect(result -> assertTrue(result.getResolvedException() instanceof AccessDeniedException));
    }

    @Test
    @WithMockUser(username = "player5", authorities = "PLAYER")
    public void makeValidTurn() throws Exception{

        when(us.findCurrentUser()).thenReturn(j5);
        when(us.findUserById(j5.getId())).thenReturn(j5);
        when(ms.findCurrentMatchOfPlayer(j5)).thenReturn(m);
        when(ms.findMatchById(m.getId())).thenReturn(m);

        
        mockMvc.perform(
            patch(BASE_URL + "/matches/" + m.getId() + "/users/" + j5.getId())            
            .with(csrf())
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(List.of(new CardRequestDTO(newCard1), new CardRequestDTO(newCard2))))
        ).andExpect(status().isOk());

        verify(ms, times(1)).updateNewTurn(m);
    
    }

    @Test
    @WithMockUser(username = "player1", authorities = "PLAYER")
    public void makeInvalidTurnNoPrivileges() throws Exception{
        when(us.findCurrentUser()).thenReturn(j1);
        when(us.findUserById(j5.getId())).thenReturn(j5);
        when(ms.findCurrentMatchOfPlayer(j5)).thenReturn(m);
        mockMvc.perform(
            patch(BASE_URL + "/matches/" + m.getId() + "/users/" + j5.getId())            
            .with(csrf())
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(List.of(new CardRequestDTO(newCard1))))
        ).andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "player1", authorities = "PLAYER")
    public void makeValidEmptyTurn() throws Exception{
        when(us.findCurrentUser()).thenReturn(j5);
        when(us.findUserById(j5.getId())).thenReturn(j5);
        when(ms.findCurrentMatchOfPlayer(j5)).thenReturn(m);
        when(ms.findMatchById(m.getId())).thenReturn(m);
        
        mockMvc.perform(
            patch(BASE_URL + "/matches/" + m.getId() + "/users/" + j5.getId())            
            .with(csrf())
        ).andExpect(status().isOk());

        verify(ms, times(1)).findMatchById(m.getId());
    }

    @Test
    @WithMockUser(username = "player1", authorities = "PLAYER")
    public void makeInvalidTurnBadTurn() throws Exception{
        when(us.findCurrentUser()).thenReturn(j1);
        when(us.findUserById(j1.getId())).thenReturn(j1);
        when(ms.findCurrentMatchOfPlayer(j1)).thenReturn(m);
        when(ms.findMatchById(m.getId())).thenReturn(m);

        
        mockMvc.perform(
            patch(BASE_URL + "/matches/" + m.getId() + "/users/" + j1.getId())            
            .with(csrf())
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(List.of(new CardRequestDTO(newCard1))))
        ).andExpect(status().isForbidden());

        verify(ms, times(1)).findMatchById(m.getId());
    }
}
