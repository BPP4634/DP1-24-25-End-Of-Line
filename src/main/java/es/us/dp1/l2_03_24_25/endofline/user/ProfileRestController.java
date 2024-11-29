package es.us.dp1.l2_03_24_25.endofline.user;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotOwnedException;
import es.us.dp1.l2_03_24_25.endofline.util.RestPreconditions;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/profile")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Profile")
public class ProfileRestController {

	private final UserService userService;
	private final AuthoritiesService authService;
	private final PasswordEncoder passwordEncoder;

	@Autowired
	public ProfileRestController(UserService userService, AuthoritiesService authService,
			PasswordEncoder passwordEncoder) {
		this.userService = userService;
		this.authService = authService;
		this.passwordEncoder = passwordEncoder;
	}

	@GetMapping
	public ResponseEntity<List<UserDTO>> findAllUsersExceptTheCurrentOne() {
		User currentUser = userService.findCurrentUser();
		List<UserDTO> users = userService.findAllUsersExceptTheCurrentOne(currentUser).stream().map(UserDTO::new)
				.toList();
		return new ResponseEntity<>(users, HttpStatus.OK);
	}

	@GetMapping("authorities")
	public ResponseEntity<List<Authorities>> findAllAuths() {
		List<Authorities> res = (List<Authorities>) authService.findAll();
		return new ResponseEntity<>(res, HttpStatus.OK);
	}

	@GetMapping(value = "{id}")
	public ResponseEntity<UserDTO> findById(@PathVariable("id") Integer id) {
		User user = userService.findUserById(id);
		if (user == null) {
			throw new ResourceNotFoundException("User " + id + " not found");
		}
		UserDTO u = new UserDTO(user);
		return new ResponseEntity<>(u, HttpStatus.OK);
	}

	@GetMapping(value = "friends/{id}")
	public ResponseEntity<List<UserDTO>> findAllFriends(@PathVariable("id") Integer id) {
		User user = userService.findUserById(id);
		if (user == null) {
			throw new ResourceNotFoundException("User " + id + " not found");
		}
		List<UserDTO> friends = user.getFriends().stream().map(UserDTO::new).toList();
		return new ResponseEntity<>(friends, HttpStatus.OK);
	}

	@GetMapping(value = "friends/{id}/online")
	public ResponseEntity<List<UserDTO>> findAllFriendsOnline(@PathVariable("id") Integer id) {
		User user = userService.findUserById(id);
		if (user == null) {
			throw new ResourceNotFoundException("User " + id + " not found");
		}
		List<UserDTO> friends = user.getFriends().stream().filter(u->u.getOnline()).map(UserDTO::new).toList();
		return new ResponseEntity<>(friends, HttpStatus.OK);
	}

	@GetMapping(value = "friendrequests/{id}")
	public ResponseEntity<List<UserDTO>> findAllFriendRequests(@PathVariable("id") Integer id) {
		User user = userService.findUserById(id);
		if (user == null) {
			throw new ResourceNotFoundException("User " + id + " not found");
		}
		List<UserDTO> friendRequests = user.getFriendRequests().stream().map(UserDTO::new).toList();
		return new ResponseEntity<>(friendRequests, HttpStatus.OK);
	}

	@PutMapping(value = "friendrequest/{userToFollowId}")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<UserDTO> sendFriendRequest(@PathVariable("userToFollowId") Integer userToFollowId) {
		User currentUser = userService.findCurrentUser();
		User userToFollow = userService.findUserById(userToFollowId);
		User userUpdated = userService.addFriendRequest(currentUser, userToFollow);
		UserDTO u = new UserDTO(userUpdated);
		return new ResponseEntity<>(u, HttpStatus.OK);
	}

	@PutMapping(value = "friends/accept/{userToFollowId}")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<UserDTO> acceptFriendRequest(@PathVariable("userToFollowId") Integer userToFollowId) {
		User currentUser = userService.findCurrentUser();
		User userToFollow = userService.findUserById(userToFollowId);
		User userUpdated = userService.acceptFriendRequest(currentUser, userToFollow);
		UserDTO u = new UserDTO(userUpdated);
		return new ResponseEntity<>(u, HttpStatus.OK);
	}

	@PutMapping(value = "friends/deny/{userToFollowId}")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<UserDTO> deleteFriendRequest(@PathVariable("userToFollowId") Integer userToFollowId) {
		User currentUser = userService.findCurrentUser();
		User userToFollow = userService.findUserById(userToFollowId);
		User userUpdated = userService.deleteFriendRequest(currentUser, userToFollow);
		UserDTO u = new UserDTO(userUpdated);
		return new ResponseEntity<>(u, HttpStatus.OK);
	}

	@PutMapping(value = "friends/unfollow/{friendId}")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<UserDTO> deleteFriend(@PathVariable("friendId") Integer friendId) {
		User currentUser = userService.findCurrentUser();
		User userToFollow = userService.findUserById(friendId);
		User userUpdated = userService.deleteFriend(currentUser, userToFollow);
		UserDTO u = new UserDTO(userUpdated);
		return new ResponseEntity<>(u, HttpStatus.OK);
	}

	@PutMapping(value = "{userId}")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<User> update(@PathVariable("userId") Integer id, @RequestBody @Valid User user) {
		if (userService.findCurrentUser().getId() != user.getId()) {
			throw new ResourceNotOwnedException(user);
		}
		RestPreconditions.checkNotNull(userService.findUserById(id), "User", "ID", id);
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return new ResponseEntity<>(this.userService.updateUser(user, id), HttpStatus.OK);
	}

}
