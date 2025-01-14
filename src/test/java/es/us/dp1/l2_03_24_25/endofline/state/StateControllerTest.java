package es.us.dp1.l2_03_24_25.endofline.state;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.security.config.annotation.web.WebSecurityConfigurer;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.card.CardService;
import es.us.dp1.l2_03_24_25.endofline.card.RawCard;
import es.us.dp1.l2_03_24_25.endofline.configuration.SecurityConfiguration;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
import es.us.dp1.l2_03_24_25.endofline.match.MatchService;
import es.us.dp1.l2_03_24_25.endofline.user.Authorities;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;

@WebMvcTest(controllers = StateRestController.class, excludeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = WebSecurityConfigurer.class), excludeAutoConfiguration = SecurityConfiguration.class)
public class StateControllerTest {

    private static final String BASE_URL = "/api/v1/states";

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private MockMvc mockMvc;

    @MockBean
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
    private State s1,s2;
    private Card c1;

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

        j5 = new User();
        j5.setId(8);

        j6 = new User();
        j6.setId(15);
        j6.setUsername("bpp4634");
        j6.setPassword("$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e");

        m1 = new Match();
        m1.setId(1);
        m1.setName("Partida empezada");
        m1.setMode(MatchMode.BATTLEROYALE);
        m1.setMaxPlayers(3);
        m1.setCreator(j1);


        m2 = new Match();
        m2.setId(29);
        m2.setName("Perdone que tendria para un cafe?");
        m2.setMode(MatchMode.BATTLEROYALE);
        m2.setMaxPlayers(2);
        m2.setCreator(j6);
        ArrayList<User> m2Players = new ArrayList<>(); m2Players.add(j6); m2Players.add(j5);
        m2.setPlayers(m2Players);
        m2.setRound(3);

        RawCard r1 = new RawCard();
        r1.setId(19);
        c1 = new Card();
        c1.setId(90);
        c1.setMatch(m2);
        c1.setPlayer(j6);
        c1.setRawCard(r1);

        s1 = new State();
        s1.setId(1);
        s1.setEnergy(0);
        s1.setStartTime(LocalDateTime.of(2022, 2, 11, 22, 22, 0));
        s1.setPlayer(j5);
        s1.setMatch(m1);
        s1.setEnergyType(EnergyType.EXTRA_GAS);

        s2 = new State();
        s2.setId(3);
        s2.setEnergy(2);
        s2.setStartTime(LocalDateTime.of(2022, 2, 11, 22, 22, 0));
        s2.setPlayer(j6);
        s2.setMatch(m2);
        s2.setEnergyType(EnergyType.EXTRA_GAS);

    }

    @Test
    @WithMockUser(value = "admin1", authorities = { "ADMIN" })
    void shouldFindStateOfPlayerInMatch() throws Exception {
        when(matchService.findMatchById(m2.getId())).thenReturn(m2);
        when(userService.findUserById(j6.getId())).thenReturn(j6);
        when(stateService.getTurnOfPlayer(m2, j6)).thenReturn(s2);

        mockMvc.perform(get(BASE_URL + "/matches/" + m2.getId() + "/users/" + j6.getId()))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(s2.getId()))
            .andExpect(jsonPath("$.energy").value(s2.getEnergy()))
            .andExpect(jsonPath("$.player.id").value(j6.getId()));
    }
    
    @Test
    @WithMockUser(value = "bpp4634")
    void shouldNotFindStateOfPlayerInMatch() throws Exception {
        when(matchService.findMatchById(1)).thenReturn(m1);
        when(userService.findUserById(4)).thenReturn(j1);
        when(stateService.getTurnOfPlayer(m1, j1)).thenThrow(ResourceNotFoundException.class);
		mockMvc.perform(get(BASE_URL + "/matches/{matchId}/users/{userId}",1,4)).andExpect(status().isNotFound());
    }
    
    @Test
    @WithMockUser(username = "bpp4634", authorities = "PLAYER")
    public void shouldUseEnergy() throws Exception{

        when(userService.findCurrentUser()).thenReturn(j6);
        when(userService.findUserById(j6.getId())).thenReturn(j6);
        when(matchService.findCurrentMatchOfPlayer(j6)).thenReturn(m2);
        when(matchService.findMatchById(m2.getId())).thenReturn(m2);
        m2.setMatchOrder(List.of(j1,j6));
        m2.setTurn(1);
        m2.setRound(3);
        when(stateService.getTurnOfPlayer(m2,j6)).thenReturn(s2);
        when(cardService.createNewCard(m2,j6)).thenReturn(c1);
        s2.setEnergyType(null);
 
        mockMvc.perform(
            patch(BASE_URL + "/matches/" + m2.getId() + "/users/" + j6.getId() +"/energy/" + EnergyType.EXTRA_GAS)            
            .with(csrf())
        ).andExpect(status().isOk())
        .andExpect(jsonPath("$.energy").value(1));

        verify(userService, times(1)).findCurrentUser();
        verify(userService, times(1)).findUserById(j6.getId());
        verify(matchService, times(1)).findMatchById(m2.getId());
        verify(stateService, times(1)).getTurnOfPlayer(m2, j6);
        verify(cardService, times(1)).createNewCard(m2, j6);
        verify(stateService, times(1)).saveState(any(State.class)); 
    }

    @Test
    @WithMockUser(username = "bpp4634", authorities = "PLAYER")
    public void shouldNotUseEnergyNotTheUser() throws Exception{

        when(userService.findCurrentUser()).thenReturn(j1);
        when(userService.findUserById(j6.getId())).thenReturn(j6);
        when(matchService.findCurrentMatchOfPlayer(j6)).thenReturn(m2);
        when(matchService.findMatchById(m2.getId())).thenReturn(m2);
        when(stateService.getTurnOfPlayer(m2,j6)).thenReturn(s2);
        when(cardService.createNewCard(m2,j6)).thenReturn(c1);
 
        mockMvc.perform(
            patch(BASE_URL + "/matches/" + m2.getId() + "/users/" + j6.getId() +"/energy/" + EnergyType.EXTRA_GAS)            
            .with(csrf())
        ).andExpect(status().isForbidden());
   }

   @Test
   @WithMockUser(username = "bpp4634", authorities = "PLAYER")
   public void shouldNotUseEnergyBeforeRoundTwo() throws Exception{

       when(userService.findCurrentUser()).thenReturn(j6);
       when(userService.findUserById(j6.getId())).thenReturn(j6);
       when(matchService.findCurrentMatchOfPlayer(j6)).thenReturn(m2);
       when(matchService.findMatchById(m2.getId())).thenReturn(m2);
       m2.setRound(1);
       when(stateService.getTurnOfPlayer(m2,j6)).thenReturn(s2);
       when(cardService.createNewCard(m2,j6)).thenReturn(c1);

       mockMvc.perform(
           patch(BASE_URL + "/matches/" + m2.getId() + "/users/" + j6.getId() +"/energy/" + EnergyType.EXTRA_GAS)            
           .with(csrf())
       ).andExpect(status().isForbidden());
  }

    @Test
    @WithMockUser(username = "bpp4634", authorities = "PLAYER")
    public void shouldNotUseEnergyOutOfTurn() throws Exception{

        when(userService.findCurrentUser()).thenReturn(j6);
        when(userService.findUserById(j6.getId())).thenReturn(j6);
        when(matchService.findCurrentMatchOfPlayer(j6)).thenReturn(m2);
        when(matchService.findMatchById(m2.getId())).thenReturn(m2);
        m2.setMatchOrder(List.of(j1,j6));
        m2.setTurn(0);
        m2.setRound(3);
        when(stateService.getTurnOfPlayer(m2,j6)).thenReturn(s2);
        when(cardService.createNewCard(m2,j6)).thenReturn(c1);
 
        mockMvc.perform(
            patch(BASE_URL + "/matches/" + m2.getId() + "/users/" + j6.getId() +"/energy/" + EnergyType.EXTRA_GAS)            
            .with(csrf())
        ).andExpect(status().isForbidden());
   }

   
   @Test
   @WithMockUser(username = "bpp4634", authorities = "PLAYER")
   public void shouldNotUseEnergyNotEnoughEnergy() throws Exception{

    when(userService.findCurrentUser()).thenReturn(j6);
    when(userService.findUserById(j6.getId())).thenReturn(j6);
    when(matchService.findCurrentMatchOfPlayer(j6)).thenReturn(m2);
    when(matchService.findMatchById(m2.getId())).thenReturn(m2);
    m2.setMatchOrder(List.of(j1,j6));
    m2.setTurn(1);
    m2.setRound(3);
    when(stateService.getTurnOfPlayer(m2,j6)).thenReturn(s2);
    when(cardService.createNewCard(m2,j6)).thenReturn(c1);
    s2.setEnergy(0);

    mockMvc.perform(
        patch(BASE_URL + "/matches/" + m2.getId() + "/users/" + j6.getId() +"/energy/" + EnergyType.EXTRA_GAS)            
        .with(csrf())
    ).andExpect(status().isForbidden());

}

   @Test
   @WithMockUser(username = "bpp4634", authorities = "PLAYER")
   public void shouldNotUseEnergyTwoTimes() throws Exception{

       when(userService.findCurrentUser()).thenReturn(j6);
       when(userService.findUserById(j6.getId())).thenReturn(j6);
       when(matchService.findCurrentMatchOfPlayer(j6)).thenReturn(m2);
       when(matchService.findMatchById(m2.getId())).thenReturn(m2);
       m2.setMatchOrder(List.of(j1,j6));
       m2.setTurn(1);
       m2.setRound(3);
       when(stateService.getTurnOfPlayer(m2,j6)).thenReturn(s2);
       when(cardService.createNewCard(m2,j6)).thenReturn(c1);
       s2.setEnergy(3);
       s2.setEnergyType(EnergyType.BRAKE);

       mockMvc.perform(
           patch(BASE_URL + "/matches/" + m2.getId() + "/users/" + j6.getId() +"/energy/" + EnergyType.EXTRA_GAS)            
           .with(csrf())
       ).andExpect(status().isForbidden());
  }

  @Test
  @WithMockUser(username = "bpp4634", authorities = "PLAYER")
  public void shouldNotUseEnergyNonExistentEnergy() throws Exception{

      when(userService.findCurrentUser()).thenReturn(j6);
      when(userService.findUserById(j6.getId())).thenReturn(j6);
      when(matchService.findCurrentMatchOfPlayer(j6)).thenReturn(m2);
      when(matchService.findMatchById(m2.getId())).thenReturn(m2);
      m2.setMatchOrder(List.of(j1,j6));
      m2.setTurn(1);
      m2.setRound(3);
      when(stateService.getTurnOfPlayer(m2,j6)).thenReturn(s2);
      when(cardService.createNewCard(m2,j6)).thenReturn(c1);
      s2.setEnergy(3);
      s2.setEnergyType(null);

      mockMvc.perform(
          patch(BASE_URL + "/matches/" + m2.getId() + "/users/" + j6.getId() +"/energy/NOTHING")            
          .with(csrf())
      ).andExpect(status().isForbidden());
 }

   @Test
   @WithMockUser(username = "bpp4634", authorities = "PLAYER")
   public void shouldNotUseEnergyReverseNorJumpTeammate() throws Exception{

    when(userService.findCurrentUser()).thenReturn(j6);
    when(userService.findUserById(j6.getId())).thenReturn(j6);
    when(matchService.findCurrentMatchOfPlayer(j6)).thenReturn(m2);
    when(matchService.findMatchById(m2.getId())).thenReturn(m2);
    when(stateService.getTurnOfPlayer(m2,j6)).thenReturn(s2);
    when(cardService.createNewCard(m2,j6)).thenReturn(c1);

    m2.setMatchOrder(List.of(j1,j6));
    m2.setTurn(1);
    m2.setRound(3);
    s2.setEnergy(3);
    s2.setEnergyType(null);

    m2.setMode(MatchMode.BATTLEROYALE);

    mockMvc.perform(
        patch(BASE_URL + "/matches/" + m2.getId() + "/users/" + j6.getId() +"/energy/" + EnergyType.REVERSE)            
        .with(csrf())
    ).andExpect(status().isForbidden());

    mockMvc.perform(
        patch(BASE_URL + "/matches/" + m2.getId() + "/users/" + j6.getId() +"/energy/" + EnergyType.JUMP_TEAMMATE)            
        .with(csrf())
    ).andExpect(status().isForbidden());

    m2.setMode(MatchMode.COOPERATIVE);

    mockMvc.perform(
        patch(BASE_URL + "/matches/" + m2.getId() + "/users/" + j6.getId() +"/energy/" + EnergyType.JUMP_TEAMMATE)            
        .with(csrf())
    ).andExpect(status().isForbidden());
  }

}
    
