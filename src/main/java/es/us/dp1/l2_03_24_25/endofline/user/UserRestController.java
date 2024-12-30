/*
 * Copyright 2002-2013 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package es.us.dp1.l2_03_24_25.endofline.user;

import java.util.Comparator;
import java.util.List;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l2_03_24_25.endofline.auth.payload.response.MessageResponse;
import es.us.dp1.l2_03_24_25.endofline.exceptions.AccessDeniedException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.user.payload.EditUserRequest;
import es.us.dp1.l2_03_24_25.endofline.util.AuxForPageable;
import es.us.dp1.l2_03_24_25.endofline.util.RestPreconditions;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/users")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Users")
class UserRestController {

	private final UserService userService;
	private final AuthoritiesService authService;
	private static final String ADMIN = "ADMIN";

	@Autowired
	public UserRestController(UserService userService, AuthoritiesService authService) {
		this.userService = userService;
		this.authService = authService;
	}

	@GetMapping
	public ResponseEntity<List<User>> findAll(
			@RequestParam(name = "auth", required = false) String auth,
			@RequestParam(name = "page", required = false) Integer page,
			@RequestParam(name = "size", required = false) Integer size) {
		List<User> res;
		Pageable pageable = AuxForPageable.obtainPage(page, size);
		User currentUser = userService.findCurrentUser();
		if (currentUser.hasAuthority(ADMIN)) {
			if (auth != null) {
				res = (List<User>) userService.findAllByAuthority(auth);
			} else
				res = userService.findAllByPage(pageable);
		} else {
			throw new AccessDeniedException();
		}
		return new ResponseEntity<>(res, HttpStatus.OK);
	}

	@GetMapping(value = "{userId}/friends")
	public ResponseEntity<List<UserDTO>> findAllUsers(
			@PathVariable("userId") Integer userId,
			@RequestParam(name = "following", required = true) String following,
			@RequestParam(name = "online", required = true) String online,
			@RequestParam(name = "page", required = false) Integer page,
			@RequestParam(name = "size", required = false) Integer size) {
		List<User> users = null;
		Pageable pageable = AuxForPageable.obtainPage(page, size);
		User user = userService.findUserById(userId);
		if (user == null) {
			throw new ResourceNotFoundException("User " + userId + " not found");
		}
		User currentUser = userService.findCurrentUser();
		if (currentUser.getId().equals(userId)) {
			if (following.equals("false")) {
				users = userService.findAllNoFollowingUsers(user, pageable);
			} else if (following.equals("true") && online.equals("false")) {
				users = userService.findAllFriends(user, pageable);
			} else if (following.equals("true") && online.equals("true")) {
				users = userService.findAllFriendsOnline(user, pageable);
			}
		} else {
			throw new AccessDeniedException();
		}
		List<UserDTO> res = users.stream().map(UserDTO::new).sorted(Comparator.comparing(UserDTO::getId)).toList();
		return new ResponseEntity<>(res, HttpStatus.OK);
	}

	@GetMapping(value = "{userId}/friendrequests")
	public ResponseEntity<List<UserDTO>> findAllFriendRequests(
			@PathVariable("userId") Integer userId,
			@RequestParam(name = "page", required = false) Integer page,
			@RequestParam(name = "size", required = false) Integer size) {
		List<User> users;
		Pageable pageable = AuxForPageable.obtainPage(page, size);
		User user = userService.findUserById(userId);
		if (user == null) {
			throw new ResourceNotFoundException("User " + userId + " not found");
		}
		User currentUser = userService.findCurrentUser();
		if (currentUser.getId().equals(userId)) {
			users = userService.findAllFriendRequests(user, pageable);
		} else {
			throw new AccessDeniedException();
		}
		List<UserDTO> res = users.stream().map(UserDTO::new).sorted(Comparator.comparing(UserDTO::getId)).toList();
		return new ResponseEntity<>(res, HttpStatus.OK);
	}

	@GetMapping("authorities")
	public ResponseEntity<List<Authorities>> findAllAuths() {
		List<Authorities> res = (List<Authorities>) authService.findAll();
		return new ResponseEntity<>(res, HttpStatus.OK);
	}

	@GetMapping(value = "{id}")
	public ResponseEntity<User> findById(@PathVariable("id") Integer id) {
		User user = userService.findUserById(id);
		if (user == null) {
			throw new ResourceNotFoundException("User " + id + " not found");
		}
		User currentUser = userService.findCurrentUser();
		User res;
		if (currentUser.hasAuthority(ADMIN)) {
			res = userService.findUserById(id);
		} else {
			throw new AccessDeniedException();
		}
		return new ResponseEntity<>(res, HttpStatus.OK);
	}

	@GetMapping(value = "profile/{userId}")
	public ResponseEntity<UserDTO> findOwnUserById(
			@PathVariable("userId") Integer userId) {
		User user = userService.findUserById(userId);
		if (user == null) {
			throw new ResourceNotFoundException("User " + userId + " not found");
		}
		User currentUser = userService.findCurrentUser();
		UserDTO u;
		if (currentUser.getId().equals(userId)) {
			u = new UserDTO(user);
		} else {
			throw new AccessDeniedException();
		}
		return new ResponseEntity<>(u, HttpStatus.OK);
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<User> create(@RequestBody @Valid User user) {
		User currentUser = userService.findCurrentUser();
		User savedUser;
		if (currentUser.hasAuthority(ADMIN)) {
			savedUser = userService.saveUser(user);
		} else {
			throw new AccessDeniedException();
		}
		return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
	}

	@PutMapping(value = "{userId}")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<User> update(@PathVariable("userId") Integer id, @RequestBody @Valid User user) {
		User currentUser = userService.findCurrentUser();
		if (currentUser.hasAuthority(ADMIN)) {
			RestPreconditions.checkNotNull(userService.findUserById(id), "User", "ID", id);
		} else {
			throw new AccessDeniedException();
		}
		return new ResponseEntity<>(this.userService.updateUser(user, id), HttpStatus.OK);
	}

	@PutMapping(value = "{userId}/friendrequests/{userToFollowId}")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<UserDTO> updateFriendRequest(
			@PathVariable("userId") Integer userId,
			@PathVariable("userToFollowId") Integer userToFollowId,
			@RequestParam(name = "accept", required = true) String accept,
			@RequestParam(name = "send", required = true) String send) {
		User user = userService.findUserById(userId);
		if (user == null) {
			throw new ResourceNotFoundException("User " + userId + " not found");
		}
		User userToFollow = userService.findUserById(userToFollowId);
		if (userToFollow == null) {
			throw new ResourceNotFoundException("User " + userToFollowId + " not found");
		}
		User currentUser = userService.findCurrentUser();
		if (currentUser.getId().equals(userId)) {
			if (accept.equals("true") && send.equals("false")) {
				user = userService.acceptFriendRequest(user, userToFollow);
			} else if (accept.equals("false") && send.equals("false")) {
				user = userService.deleteFriendRequest(user, userToFollow);
			} else if (accept.equals("false") && send.equals("true")) {
				user = userService.addFriendRequest(user, userToFollow);
			}
		} else {
			throw new AccessDeniedException();
		}
		UserDTO userUpdated = new UserDTO(user);
		return new ResponseEntity<>(userUpdated, HttpStatus.OK);
	}

	@PutMapping(value = "{userId}/friends/{friendId}")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<UserDTO> deleteFriend(
			@PathVariable("userId") Integer userId,
			@PathVariable("friendId") Integer friendId) {
		User user = userService.findUserById(userId);
		if (user == null) {
			throw new ResourceNotFoundException("User " + userId + " not found");
		}
		User friend = userService.findUserById(friendId);
		if (friend == null) {
			throw new ResourceNotFoundException("User " + friendId + " not found");
		}
		User currentUser = userService.findCurrentUser();
		if (currentUser.getId().equals(userId)) {
			user = userService.deleteFriend(user, friend);
		} else {
			throw new AccessDeniedException();
		}
		UserDTO userUpdated = new UserDTO(user);
		return new ResponseEntity<>(userUpdated, HttpStatus.OK);
	}

	@PutMapping(value = "/profile/{userId}")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<UserDTO> updateOwnUserProfile(
			@PathVariable("userId") Integer userId,
			@RequestBody @Valid EditUserRequest userRequest) {
		User currentUser = userService.findCurrentUser();
		if (!currentUser.getId().equals(userId)) {
			throw new AccessDeniedException();
		}
		User user = userService.findUserById(userId);
		RestPreconditions.checkNotNull(user, "User", "ID", userId);
		user.setUsername(userRequest.getUsername());
		user.setPassword(userRequest.getPassword());
		UserDTO updatedUser = new UserDTO(this.userService.updateUser(user, userId));
		return new ResponseEntity<>(updatedUser, HttpStatus.OK);
	}

	@DeleteMapping(value = "{userId}")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<MessageResponse> delete(@PathVariable("userId") int id) {
		User currentUser = userService.findCurrentUser();
		if (currentUser.hasAuthority(ADMIN)) {
			RestPreconditions.checkNotNull(userService.findUserById(id), "User", "ID", id);
			if (userService.findCurrentUser().getId() != id) {
				userService.deleteUser(id);
				return new ResponseEntity<>(new MessageResponse("User deleted!"), HttpStatus.OK);
			} else
				throw new AccessDeniedException("You can't delete yourself!");
		} else {
			throw new AccessDeniedException();
		}
	}

}
