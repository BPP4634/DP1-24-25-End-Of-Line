package es.us.dp1.l2_03_24_25.endofline.user;

import static org.junit.jupiter.api.Assertions.*;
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

import java.util.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.web.WebSecurityConfigurer;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import es.us.dp1.l2_03_24_25.endofline.configuration.SecurityConfiguration;
import es.us.dp1.l2_03_24_25.endofline.exceptions.AccessDeniedException;

/**
 * Test class for the {@link VetController}
 */
@WebMvcTest(controllers = UserRestController.class, excludeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = WebSecurityConfigurer.class), excludeAutoConfiguration = SecurityConfiguration.class)
class UserControllerTests {

	private static final int TEST_USER_ID = 1;
	private static final int TEST_AUTH_ID = 1;
	private static final String BASE_URL = "/api/v1/users";

	@SuppressWarnings("unused")
	@Autowired
	private UserRestController userController;

	@MockBean
	private UserService userService;

	@MockBean
	private AuthoritiesService authService;

	@Autowired
	private ObjectMapper objectMapper;

	@Autowired
	private MockMvc mockMvc;

	private Authorities auth, auth1, auth2;
	private User user, logged;

	@BeforeEach
	void setup() {
		auth = new Authorities();
		auth.setId(TEST_AUTH_ID);
		auth.setAuthority("VET");

		auth1 = new Authorities();
		auth1.setId(TEST_AUTH_ID);
		auth1.setAuthority("ADMIN");

		auth2 = new Authorities();
		auth2.setId(TEST_AUTH_ID);
		auth2.setAuthority("PLAYER");

		user = new User();
		user.setId(1);
		user.setUsername("user");
		user.setPassword("password");
		user.setAuthority(auth);

		when(this.userService.findCurrentUser()).thenReturn(getUserFromDetails(
				(UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()));
	}

	private User getUserFromDetails(UserDetails details) {
		logged = new User();
		logged.setUsername(details.getUsername());
		logged.setPassword(details.getPassword());
		Authorities aux = new Authorities();
		for (GrantedAuthority auth : details.getAuthorities()) {
			aux.setAuthority(auth.getAuthority());
		}
		logged.setAuthority(aux);
		return logged;
	}

	@Test
	@WithMockUser("admin")
	void shouldFindAll() throws Exception {
		logged.setAuthority(auth1);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		User juan = new User();
		juan.setId(3);
		juan.setUsername("Juan");

		when(this.userService.findAllByPage(any(Pageable.class))).thenReturn(new PageImpl<>(List.of(user, sara, juan)));

		mockMvc.perform(get(BASE_URL)).andExpect(status().isOk()).andExpect(jsonPath("$.content.size()").value(3))
				.andExpect(jsonPath("$.content[?(@.id == 1)].username").value("user"))
				.andExpect(jsonPath("$.content[?(@.id == 2)].username").value("Sara"))
				.andExpect(jsonPath("$.content[?(@.id == 3)].username").value("Juan"));
	}

	@Test
	@WithMockUser("player")
	void shouldNotFindAll() throws Exception {
		logged.setAuthority(auth2);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		User juan = new User();
		juan.setId(3);
		juan.setUsername("Juan");

		when(this.userService.findAllByPage(any(Pageable.class))).thenReturn(new PageImpl<>(List.of(user, sara, juan)));

		mockMvc.perform(get(BASE_URL)).andExpect(status().isForbidden())
				.andExpect(result -> assertTrue(result.getResolvedException() instanceof AccessDeniedException));
	}

	@Test
	@WithMockUser("admin")
	void shouldFindAllWithAuthority() throws Exception {
		logged.setAuthority(auth1);

		Authorities aux = new Authorities();
		aux.setId(2);
		aux.setAuthority("AUX");

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");
		sara.setAuthority(aux);

		User juan = new User();
		juan.setId(3);
		juan.setUsername("Juan");
		juan.setAuthority(auth);

		when(this.userService.findAllByAuthority(auth.getAuthority())).thenReturn(new PageImpl<>(List.of(user, juan)));

		mockMvc.perform(get(BASE_URL).param("auth", "VET")).andExpect(status().isOk())
				.andExpect(jsonPath("$.content.size()").value(2))
				.andExpect(jsonPath("$.content[?(@.id == 1)].username").value("user"))
				.andExpect(jsonPath("$.content[?(@.id == 3)].username").value("Juan"));
	}

	@Test
	@WithMockUser("player")
	void shouldNotFindAllWithAuthority() throws Exception {
		logged.setAuthority(auth2);

		Authorities aux = new Authorities();
		aux.setId(2);
		aux.setAuthority("AUX");

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");
		sara.setAuthority(aux);

		User juan = new User();
		juan.setId(3);
		juan.setUsername("Juan");
		juan.setAuthority(auth);

		when(this.userService.findAllByAuthority(auth.getAuthority())).thenReturn(List.of(user, juan));

		mockMvc.perform(get(BASE_URL).param("auth", "VET")).andExpect(status().isForbidden())
				.andExpect(result -> assertTrue(result.getResolvedException() instanceof AccessDeniedException));
	}

	@Test
	@WithMockUser("user")
	void shouldFindAllNoFriendsOfMinePageable() throws Exception {
		logged.setId(TEST_USER_ID);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		User juan = new User();
		juan.setId(3);
		juan.setUsername("Juan");

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		when(this.userService.getAllNoFriendsOfMinePageable(any(User.class), any(Pageable.class)))
				.thenReturn(new PageImpl<>(List.of(sara, juan)));

		mockMvc.perform(
				get(BASE_URL).param("following", "false")).andExpect(status().isOk())
				.andExpect(jsonPath("$.content.size()").value(2))
				.andExpect(jsonPath("$.content[?(@.id == 2)].username").value("Sara"))
				.andExpect(jsonPath("$.content[?(@.id == 3)].username").value("Juan"));
	}

	@Test
	@WithMockUser("user")
	void shouldFindAllFriendsOfMinePageable() throws Exception {
		logged.setId(TEST_USER_ID);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		User juan = new User();
		juan.setId(3);
		juan.setUsername("Juan");

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		when(this.userService.getAllFriendsOfMinePageable(any(User.class), any(Pageable.class)))
				.thenReturn(new PageImpl<>(List.of(sara, juan)));

		mockMvc.perform(
				get(BASE_URL).param("following", "true")).andExpect(status().isOk())
				.andExpect(jsonPath("$.content.size()").value(2))
				.andExpect(jsonPath("$.content[?(@.id == 2)].username").value("Sara"))
				.andExpect(jsonPath("$.content[?(@.id == 3)].username").value("Juan"));
	}

	@Test
	@WithMockUser("user")
	void shouldFindAllFriendsOnlineOfMine() throws Exception {
		logged.setId(TEST_USER_ID);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		User juan = new User();
		juan.setId(3);
		juan.setUsername("Juan");

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		when(this.userService.getAllFriendsOnlineOfMine(any(User.class), any(Pageable.class)))
				.thenReturn(new PageImpl<>(List.of(sara, juan)));

		mockMvc.perform(
				get(BASE_URL).param("following", "true").param("online", "true"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.content.size()").value(2))
				.andExpect(jsonPath("$.content[?(@.id == 2)].username").value("Sara"))
				.andExpect(jsonPath("$.content[?(@.id == 3)].username").value("Juan"));
	}

	@Test
	@WithMockUser("user")
	void shouldFindAllFriendRequests() throws Exception {
		logged.setId(TEST_USER_ID);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		User juan = new User();
		juan.setId(3);
		juan.setUsername("Juan");

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		when(this.userService.findAllFriendRequests(any(User.class), any(Pageable.class)))
				.thenReturn(new PageImpl<>(List.of(sara, juan)));

		mockMvc.perform(get(BASE_URL + "/{userId}/friendrequests", TEST_USER_ID))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.content.size()").value(2))
				.andExpect(jsonPath("$.content[?(@.id == 2)].username").value("Sara"))
				.andExpect(jsonPath("$.content[?(@.id == 3)].username").value("Juan"));
	}

	@Test
	@WithMockUser("user")
	void shouldNotReturnAllFriendRequests() throws Exception {
		logged.setId(2);

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);

		mockMvc.perform(
				get(BASE_URL + "/{userId}/friendrequests", TEST_USER_ID))
				.andExpect(status().isForbidden())
				.andExpect(result -> assertTrue(result.getResolvedException() instanceof AccessDeniedException));
	}

	@Test
	@WithMockUser("user")
	void shouldNotReturnAllFriendRequestsBecauseNotFoundActualUser() throws Exception {
		logged.setId(TEST_USER_ID);

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(null);
		mockMvc.perform(
				get(BASE_URL + "/{userId}/friendrequests", TEST_USER_ID))
				.andExpect(status().isNotFound());
	}

	@Test
	@WithMockUser("user")
	void shouldFindAllAuths() throws Exception {
		Authorities aux = new Authorities();
		aux.setId(2);
		aux.setAuthority("AUX");

		when(this.authService.findAll()).thenReturn(List.of(auth, aux));

		mockMvc.perform(get(BASE_URL + "/authorities")).andExpect(status().isOk())
				.andExpect(jsonPath("$.size()").value(2)).andExpect(jsonPath("$[?(@.id == 1)].authority").value("VET"))
				.andExpect(jsonPath("$[?(@.id == 2)].authority").value("AUX"));
	}

	@Test
	@WithMockUser("admin")
	void shouldReturnUser() throws Exception {
		logged.setAuthority(auth1);
		logged.setId(TEST_USER_ID);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");
		sara.setAuthority(auth2);
		Integer saraId = sara.getId();

		when(this.userService.findUserById(saraId)).thenReturn(sara);

		mockMvc.perform(get(BASE_URL + "/{id}",  saraId)).andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(saraId))
				.andExpect(jsonPath("$.username").value(sara.getUsername()))
				.andExpect(jsonPath("$.authority.authority").value(sara.getAuthority().getAuthority()));
	}

	@Test
	@WithMockUser("user")
	void shouldReturnOwnUser() throws Exception {
		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");
		sara.setAuthority(auth2);
		Integer saraId = sara.getId();

		logged.setId(saraId);

		when(this.userService.findUserById(saraId)).thenReturn(sara);

		mockMvc.perform(get(BASE_URL + "/{userId}", saraId)).andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(saraId))
				.andExpect(jsonPath("$.username").value(sara.getUsername()))
				.andExpect(jsonPath("$.authority.authority").value(sara.getAuthority().getAuthority()));
	}

	@Test
	@WithMockUser("user")
	void shouldNotReturnUser() throws Exception {
		logged.setId(2);

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);

		mockMvc.perform(
				get(BASE_URL + "/{userId}", TEST_USER_ID))
				.andExpect(status().isForbidden())
				.andExpect(result -> assertTrue(result.getResolvedException() instanceof AccessDeniedException));
	}

	@Test
	@WithMockUser("user")
	void shouldNotReturnNotFoundUser() throws Exception {
		logged.setId(TEST_USER_ID);

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(null);
		mockMvc.perform(
				get(BASE_URL + "/{userId}", TEST_USER_ID))
				.andExpect(status().isNotFound());
	}

	@Test
	@WithMockUser("admin")
	void shouldCreateUser() throws Exception {
		logged.setAuthority(auth1);

		User aux = new User();
		aux.setUsername("Prueba");
		aux.setPassword("Prueba");
		aux.setAuthority(auth);

		mockMvc.perform(post(BASE_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(aux))).andExpect(status().isCreated());
	}

	@Test
	@WithMockUser("player")
	void shouldNotCreateUser() throws Exception {
		logged.setAuthority(auth2);

		User aux = new User();
		aux.setUsername("Prueba");
		aux.setPassword("Prueba");
		aux.setAuthority(auth);

		mockMvc.perform(post(BASE_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(aux))).andExpect(status().isForbidden())
				.andExpect(result -> assertTrue(result.getResolvedException() instanceof AccessDeniedException));
	}

	@Test
	@WithMockUser("user")
	void shouldCreateFriendRequest() throws Exception {
		logged.setId(TEST_USER_ID);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		user.setFriendRequests(Set.of(sara));

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		when(this.userService.findUserById(sara.getId())).thenReturn(sara);
		when(this.userService.addFriendRequest(user, sara)).thenReturn(user);

		mockMvc.perform(post(BASE_URL + "/{userId}/friendrequests/{userToFollowId}", TEST_USER_ID, sara.getId())
				.with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(user))).andExpect(status().isCreated())
				.andExpect(jsonPath("$.friendRequests").value("Sara"));
	}

	@Test
	@WithMockUser("user")
	void shouldNotCreateFriendRequest() throws Exception {
		logged.setId(2);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		user.setFriendRequests(Set.of(sara));

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		when(this.userService.findUserById(sara.getId())).thenReturn(sara);

		mockMvc.perform(post(BASE_URL + "/{userId}/friendrequests/{userToFollowId}", TEST_USER_ID, sara.getId())
				.with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(user))).andExpect(status().isForbidden())
				.andExpect(result -> assertTrue(result.getResolvedException() instanceof AccessDeniedException));
	}

	@Test
	@WithMockUser("user")
	void shouldReturnNotFoundFriendRequestSenderUser() throws Exception {
		logged.setId(TEST_USER_ID);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		user.setFriendRequests(Set.of(sara));

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(null);
		when(this.userService.findUserById(sara.getId())).thenReturn(sara);

		mockMvc.perform(post(BASE_URL + "/{userId}/friendrequests/{userToFollowId}", TEST_USER_ID, sara.getId())
				.with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(user)))
				.andExpect(status().isNotFound());
	}

	@Test
	@WithMockUser("user")
	void shouldReturnNotFoundUserToSendFriendRequest() throws Exception {
		logged.setId(TEST_USER_ID);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		user.setFriendRequests(Set.of(sara));

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		when(this.userService.findUserById(sara.getId())).thenReturn(null);

		mockMvc.perform(post(BASE_URL + "/{userId}/friendrequests/{userToFollowId}", TEST_USER_ID, sara.getId())
				.with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(user)))
				.andExpect(status().isNotFound());
	}

	@Test
	@WithMockUser("user")
	void shouldUpdateUser() throws Exception {
		logged.setAuthority(auth1);
		logged.setId(TEST_USER_ID);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");
		Integer saraId = sara.getId();

		sara.setUsername("UPDATED");
		sara.setPassword("CHANGED");

		when(this.userService.findUserById(saraId)).thenReturn(sara);
		when(this.userService.updateUser(any(User.class), any(Integer.class))).thenReturn(sara);

		mockMvc.perform(put(BASE_URL + "/{id}", saraId).with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(sara))).andExpect(status().isOk())
				.andExpect(jsonPath("$.username").value("UPDATED"));
	}

	@Test
	@WithMockUser("user")
	void shouldUpdateOwnUser() throws Exception {
		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");
		Integer saraId = sara.getId();

		logged.setId(saraId);

		sara.setUsername("UPDATED");
		sara.setPassword("CHANGED");

		when(this.userService.findUserById(saraId)).thenReturn(sara);
		when(this.userService.updateUser(any(User.class), any(Integer.class))).thenReturn(sara);

		mockMvc.perform(put(BASE_URL + "/{id}", saraId).with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(sara))).andExpect(status().isOk())
				.andExpect(jsonPath("$.username").value("UPDATED"));
	}

	@Test
	@WithMockUser("user")
	void shouldNotUpdateUser() throws Exception {
		logged.setAuthority(auth2);
		logged.setId(2);

		user.setUsername("UPDATED");
		user.setPassword("CHANGED");

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		when(this.userService.updateUser(any(User.class), any(Integer.class))).thenReturn(user);

		mockMvc.perform(put(BASE_URL + "/{id}", TEST_USER_ID).with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(user))).andExpect(status().isForbidden())
				.andExpect(result -> assertTrue(result.getResolvedException() instanceof AccessDeniedException));
	}

	@Test
	@WithMockUser("user")
	void shouldReturnNotFoundUpdateUser() throws Exception {
		logged.setAuthority(auth1);

		user.setUsername("UPDATED");
		user.setPassword("UPDATED");

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(null);
		when(this.userService.updateUser(any(User.class), any(Integer.class))).thenReturn(user);

		mockMvc.perform(put(BASE_URL + "/{id}", TEST_USER_ID).with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(user))).andExpect(status().isNotFound());
	}

	@Test
	@WithMockUser("user")
	void shouldAcceptFriendRequest() throws Exception {
		logged.setId(TEST_USER_ID);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		user.setFriends(Set.of(sara));

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		when(this.userService.findUserById(sara.getId())).thenReturn(sara);
		when(this.userService.acceptFriendRequest(user, sara)).thenReturn(user);

		mockMvc.perform(put(BASE_URL + "/{userId}/friendrequests/{userToFollowId}", TEST_USER_ID, sara.getId())
				.with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(user))).andExpect(status().isOk())
				.andExpect(jsonPath("$.friends").value("Sara"));
	}

	@Test
	@WithMockUser("user")
	void shouldNotAcceptFriendRequest() throws Exception {
		logged.setId(2);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		user.setFriendRequests(Set.of(sara));

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		when(this.userService.findUserById(sara.getId())).thenReturn(sara);

		mockMvc.perform(put(BASE_URL + "/{userId}/friendrequests/{userToFollowId}", TEST_USER_ID, sara.getId())
				.with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(user))).andExpect(status().isForbidden())
				.andExpect(result -> assertTrue(result.getResolvedException() instanceof AccessDeniedException));
	}

	@Test
	@WithMockUser("user")
	void shouldReturnNotFoundAccepterUser() throws Exception {
		logged.setId(TEST_USER_ID);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		user.setFriendRequests(Set.of(sara));

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(null);
		when(this.userService.findUserById(sara.getId())).thenReturn(sara);

		mockMvc.perform(put(BASE_URL + "/{userId}/friendrequests/{userToFollowId}", TEST_USER_ID, sara.getId())
				.with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(user)))
				.andExpect(status().isNotFound());
	}

	@Test
	@WithMockUser("user")
	void shouldReturnNotFoundUserToFollow() throws Exception {
		logged.setId(TEST_USER_ID);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		user.setFriendRequests(Set.of(sara));

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		when(this.userService.findUserById(sara.getId())).thenReturn(null);

		mockMvc.perform(put(BASE_URL + "/{userId}/friendrequests/{userToFollowId}", TEST_USER_ID, sara.getId())
				.with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(user)))
				.andExpect(status().isNotFound());
	}

	@Test
	@WithMockUser("user")
	void shouldDenyFriendRequest() throws Exception {
		logged.setId(TEST_USER_ID);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		User juan = new User();
		juan.setId(3);
		juan.setUsername("Juan");

		user.setFriendRequests(Set.of(juan));

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		when(this.userService.findUserById(sara.getId())).thenReturn(sara);
		when(this.userService.deleteFriendRequest(user, sara)).thenReturn(user);

		mockMvc.perform(delete(BASE_URL + "/{userId}/friendrequests/{userToFollowId}", TEST_USER_ID, sara.getId())
				.with(csrf())).andExpect(status().isOk())
				.andExpect(jsonPath("$.message").value("Friend request denied!"));
	}

	@Test
	@WithMockUser("user")
	void shouldNotDenyFriendRequest() throws Exception {
		logged.setId(2);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		user.setFriendRequests(Set.of(sara));

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		when(this.userService.findUserById(sara.getId())).thenReturn(sara);

		mockMvc.perform(delete(BASE_URL + "/{userId}/friendrequests/{userToFollowId}", TEST_USER_ID, sara.getId())
				.with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(user))).andExpect(status().isForbidden())
				.andExpect(result -> assertTrue(result.getResolvedException() instanceof AccessDeniedException));
	}

	@Test
	@WithMockUser("user")
	void shouldReturnNotFoundFriendRequestDenierUser() throws Exception {
		logged.setId(TEST_USER_ID);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		user.setFriendRequests(Set.of(sara));

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(null);
		when(this.userService.findUserById(sara.getId())).thenReturn(sara);

		mockMvc.perform(delete(BASE_URL + "/{userId}/friendrequests/{userToFollowId}", TEST_USER_ID, sara.getId())
				.with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(user)))
				.andExpect(status().isNotFound());
	}

	@Test
	@WithMockUser("user")
	void shouldReturnNotFoundUserToDenyFollow() throws Exception {
		logged.setId(TEST_USER_ID);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		user.setFriendRequests(Set.of(sara));

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		when(this.userService.findUserById(sara.getId())).thenReturn(null);

		mockMvc.perform(delete(BASE_URL + "/{userId}/friendrequests/{userToFollowId}", TEST_USER_ID, sara.getId())
				.with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(user)))
				.andExpect(status().isNotFound());
	}

	@Test
	@WithMockUser("user")
	void shouldDeleteFriend() throws Exception {
		logged.setId(TEST_USER_ID);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		User juan = new User();
		juan.setId(3);
		juan.setUsername("Juan");

		user.setFriends(Set.of(sara));

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		when(this.userService.findUserById(juan.getId())).thenReturn(juan);
		when(this.userService.deleteFriend(user, juan)).thenReturn(user);

		mockMvc.perform(delete(BASE_URL + "/{userId}/friends/{userToFollowId}", TEST_USER_ID, juan.getId())
				.with(csrf())).andExpect(status().isOk())
				.andExpect(jsonPath("$.message").value("Friend deleted!"));
	}

	@Test
	@WithMockUser("user")
	void shouldNotDeleteFriend() throws Exception {
		logged.setId(2);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		User juan = new User();
		juan.setId(3);
		juan.setUsername("Juan");

		user.setFriends(Set.of(sara));

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		when(this.userService.findUserById(juan.getId())).thenReturn(juan);

		mockMvc.perform(delete(BASE_URL + "/{userId}/friends/{userToFollowId}", TEST_USER_ID, juan.getId())
				.with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(user))).andExpect(status().isForbidden())
				.andExpect(result -> assertTrue(result.getResolvedException() instanceof AccessDeniedException));
	}

	@Test
	@WithMockUser("user")
	void shouldReturnNotFoundDeleterUser() throws Exception {
		logged.setId(TEST_USER_ID);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		User juan = new User();
		juan.setId(3);
		juan.setUsername("Juan");

		user.setFriends(Set.of(sara));

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(null);
		when(this.userService.findUserById(juan.getId())).thenReturn(juan);

		mockMvc.perform(delete(BASE_URL + "/{userId}/friends/{userToFollowId}", TEST_USER_ID, juan.getId())
				.with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(user)))
				.andExpect(status().isNotFound());
	}

	@Test
	@WithMockUser("user")
	void shouldReturnNotFoundFriendUser() throws Exception {
		logged.setId(TEST_USER_ID);

		User sara = new User();
		sara.setId(2);
		sara.setUsername("Sara");

		User juan = new User();
		juan.setId(3);
		juan.setUsername("Juan");

		user.setFriends(Set.of(sara));

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		when(this.userService.findUserById(juan.getId())).thenReturn(null);

		mockMvc.perform(delete(BASE_URL + "/{userId}/friends/{userToFollowId}", TEST_USER_ID, juan.getId())
				.with(csrf()).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(user)))
				.andExpect(status().isNotFound());
	}

	@Test
	@WithMockUser("user")
	void shouldUpdate() throws Exception {
		logged.setId(TEST_USER_ID);

		user.setUsername("UPDATED");

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		when(this.userService.updateUser(any(User.class), any(Integer.class))).thenReturn(user);

		mockMvc.perform(
				put(BASE_URL + "/{userId}", TEST_USER_ID).with(csrf()).contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(user)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.username").value("UPDATED"));
	}

	@Test
	@WithMockUser("user")
	void shouldNotUpdate() throws Exception {
		logged.setId(2);

		user.setUsername("UPDATED");

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);

		mockMvc.perform(
				put(BASE_URL + "/{userId}", TEST_USER_ID).with(csrf()).contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(user)))
				.andExpect(status().isForbidden())
				.andExpect(result -> assertTrue(result.getResolvedException() instanceof AccessDeniedException));
	}

	@Test
	@WithMockUser("user")
	void shouldReturnNotFoundUpdateUserProfile() throws Exception {
		logged.setId(TEST_USER_ID);

		user.setUsername("UPDATED");

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(null);
		mockMvc.perform(
				put(BASE_URL + "/{userId}", TEST_USER_ID).with(csrf()).contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(user)))
				.andExpect(status().isNotFound());
	}

	@Test
	@WithMockUser("admin")
	void shouldDeleteOtherUser() throws Exception {
		logged.setId(2);
		logged.setAuthority(auth1);

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		doNothing().when(this.userService).deleteUser(TEST_USER_ID);

		mockMvc.perform(delete(BASE_URL + "/{id}", TEST_USER_ID).with(csrf())).andExpect(status().isOk())
				.andExpect(jsonPath("$.message").value("User deleted!"));
	}

	@Test
	@WithMockUser("player")
	void shouldNotDeleteOtherUser() throws Exception {
		logged.setId(2);
		logged.setAuthority(auth2);

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		doNothing().when(this.userService).deleteUser(TEST_USER_ID);

		mockMvc.perform(delete(BASE_URL + "/{id}", TEST_USER_ID).with(csrf())).andExpect(status().isForbidden())
				.andExpect(result -> assertTrue(result.getResolvedException() instanceof AccessDeniedException));
	}

	@Test
	@WithMockUser("admin")
	void shouldNotDeleteLoggedUser() throws Exception {
		logged.setId(TEST_USER_ID);
		logged.setAuthority(auth1);

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(user);
		doNothing().when(this.userService).deleteUser(TEST_USER_ID);

		mockMvc.perform(delete(BASE_URL + "/{id}", TEST_USER_ID).with(csrf())).andExpect(status().isForbidden())
				.andExpect(result -> assertTrue(result.getResolvedException() instanceof AccessDeniedException));
	}

	@Test
	@WithMockUser("admin")
	void shouldReturnNotFoundDeleteUser() throws Exception {
		logged.setId(2);
		logged.setAuthority(auth1);

		when(this.userService.findUserById(TEST_USER_ID)).thenReturn(null);
		doNothing().when(this.userService).deleteUser(TEST_USER_ID);

		mockMvc.perform(delete(BASE_URL + "/{id}", TEST_USER_ID).with(csrf())).andExpect(status().isNotFound());
	}

}
