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

import java.util.List;
import java.util.stream.Collectors;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l2_03_24_25.endofline.auth.payload.response.JwtResponse;
import es.us.dp1.l2_03_24_25.endofline.auth.payload.response.MessageResponse;
import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.card.CardService;
import es.us.dp1.l2_03_24_25.endofline.comment.Comment;
import es.us.dp1.l2_03_24_25.endofline.comment.CommentService;
import es.us.dp1.l2_03_24_25.endofline.configuration.jwt.JwtUtils;
import es.us.dp1.l2_03_24_25.endofline.configuration.services.UserDetailsImpl;
import es.us.dp1.l2_03_24_25.endofline.exceptions.AccessDeniedException;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchService;
import es.us.dp1.l2_03_24_25.endofline.state.State;
import es.us.dp1.l2_03_24_25.endofline.state.StateService;
import es.us.dp1.l2_03_24_25.endofline.user.payload.CreateFriendRequest;
import es.us.dp1.l2_03_24_25.endofline.user.payload.EditUserRequest;
import es.us.dp1.l2_03_24_25.endofline.util.AuxForPageable;
import es.us.dp1.l2_03_24_25.endofline.util.RestPreconditions;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/users")
@SecurityRequirement(name = "bearerAuth")
@Slf4j
@Tag(name = "Users", description = "User management API")
class UserRestController {

	private final UserService userService;
	private final MatchService matchService;
	private final CardService cardService;
	private final StateService stateService;
	private final CommentService commentService;
	private final AuthoritiesService authService;
	private final AuthenticationManager authenticationManager;
	private final JwtUtils jwtUtils;
	private static final String ADMIN = "ADMIN";

	@Autowired
	public UserRestController(UserService userService, AuthoritiesService authService, MatchService matchService,
		CardService cardService, StateService stateService, CommentService commentService, JwtUtils jwtUtils,
		AuthenticationManager authenticationManager) {
		this.userService = userService;
		this.authService = authService;
		this.matchService = matchService;
		this.cardService = cardService;
		this.stateService = stateService;
		this.commentService = commentService;
		this.authenticationManager = authenticationManager;
		this.jwtUtils = jwtUtils;
	}

	@Operation(
		summary = "Retrieve a page of users",
		description = "Get a page of users with an optional filter by authority. "+
		"This operation must be performed by a user authenticated as a Admin.")
	@GetMapping
	public ResponseEntity<Page<User>> findAll(@RequestParam(required = false) String auth,
			Pageable pageable) {
		Page<User> res = null;
		User currentUser = userService.findCurrentUser();
		if (currentUser.hasAuthority(ADMIN) && auth != null) {
			res = (Page<User>) userService.findAllByAuthority(auth);
		} else if (currentUser.hasAuthority(ADMIN)) {
			res = userService.findAllByPage(pageable);
		} else {
			throw new AccessDeniedException(currentUser.getUsername() + " cannot retrieve users information");
		}
		return new ResponseEntity<>(res, HttpStatus.OK);
	}

	@Operation(
		summary = "Retrieve a page of user's friends by its userId",
		description = "Get a page of the user's friends with the option to filter "+
		"by those who are online. A user can only query their own friends.")
	@GetMapping(value = "{userId}/friends")
	public ResponseEntity<Page<LimitedUserDTO>> findAllFriends(
			@PathVariable("userId") Integer userId,
			@RequestParam(name = "online", required = false) String online,
			Pageable pageable) {
		User currentUser = userService.findCurrentUser();
		User user = userService.findUserById(userId);
		if (!currentUser.getId().equals(userId)) {
			throw new AccessDeniedException(currentUser.getUsername() + " cannot retrieve friends of " + user.getUsername());
		}
		Page<User> users;
		if (online == null) {
			users = userService.getAllFriendsOfMinePageable(user, pageable);
		} else {
			users = userService.getAllFriendsOnlineOfMine(user, pageable);
		}
		List<LimitedUserDTO> userDTOs = users.stream().map(LimitedUserDTO::new).toList();
		Page<LimitedUserDTO> res = new PageImpl<>(userDTOs, pageable, users.getTotalElements());
		return new ResponseEntity<>(res, HttpStatus.OK);
	}

	@Operation(
		summary = "Retrieve a page of user's friend requets by its userId",
		description = "Get a page of the user's friend requets. "+
		"A user can only query their own friend requests.")
	@GetMapping(value = "{userId}/friendrequests")
	public ResponseEntity<Page<LimitedUserDTO>> findAllFriendRequests(
			@PathVariable("userId") Integer userId,
			Pageable pageable) {
		Page<User> users;
		User user = userService.findUserById(userId);
		User currentUser = userService.findCurrentUser();
		if (currentUser.getId().equals(userId)) {
			users = userService.findAllFriendRequests(user, pageable);
		} else {
			throw new AccessDeniedException(currentUser.getUsername() + " cannot retrieve friend requets of " + user.getUsername());
		}
		List<LimitedUserDTO> userDTOs = users.stream().map(LimitedUserDTO::new).toList();
		Page<LimitedUserDTO> res = new PageImpl<>(userDTOs, pageable, users.getTotalElements());
		return new ResponseEntity<>(res, HttpStatus.OK);
	}
	
	@Operation(
		summary = "Retrieve a list of authorities",
		description = "Get a list of authorities. "+
		"This operation can be performed by every user.")
	@GetMapping("authorities")
	public ResponseEntity<List<Authorities>> findAllAuths() {
		List<Authorities> res = (List<Authorities>) authService.findAll();
		return new ResponseEntity<>(res, HttpStatus.OK);
	}

	@Operation(
		summary = "Retrieve a user by id",
		description = "Get a user by specifying their id")
	@GetMapping(value = "{id}")
	public ResponseEntity<UserDTO> findById(@PathVariable("id") Integer id) {
		User user = userService.findUserById(id);
		User currentUser = userService.findCurrentUser();
		UserDTO res;
		if (currentUser.getId().equals(id) || currentUser.hasAuthority(ADMIN)) {
			res = new UserDTO(user);
		} else {
			throw new AccessDeniedException(currentUser.getUsername() + " cannot retrieve user information of " + user.getUsername());
		}
		return new ResponseEntity<>(res, HttpStatus.OK);
	}

	@Operation(
		summary = "Create a user",
		description = "Create a new user. This operation must "+
		"be performed by a user authenticated as a Admin")
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<User> create(@RequestBody @Valid User user) {
		User currentUser = userService.findCurrentUser();
		User savedUser;
		if (currentUser.hasAuthority(ADMIN)) {
			savedUser = userService.saveUser(user);
		} else {
			throw new AccessDeniedException(currentUser.getUsername() + "cannot create user");
		}
		return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
	}

	@Operation(
		summary = "Create a friend request",
		description = "Add the requested user to the friend requests list of a user. "+
		"A user can only add themselves to the friend requests list of another user.")
	@PostMapping(value = "{userId}/friendrequests")
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<UserDTO> createFriendRequest(@RequestBody @Valid CreateFriendRequest userToFollow,
			@PathVariable("userId") Integer userId) {
		User currentUser = userService.findCurrentUser();
		User user = userService.findUserById(userId);
		if (currentUser.getId().equals(userId)) {
			user = userService.addFriendRequest(user, userToFollow);
		} else {
			throw new AccessDeniedException(currentUser.getUsername() + " cannot send friend request for " + user.getUsername());
		}
		UserDTO savedUser = new UserDTO(user);
		log.info(currentUser.getUsername() + " sent a friend request to " + userToFollow.getUsername());
		return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
	}

	@Operation(
		summary = "Update a user",
		description = "Update a user by specifying its userId and whose data is passed in the body of EditUserRequest object. "+
		"A user can only update their own data, except if this operation is performed by a user authenticated as a Admin.")
	@PutMapping(value = "{userId}")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<?> update(
			@PathVariable("userId") Integer userId,
			@RequestBody @Valid EditUserRequest userRequest) {
		User currentUser = userService.findCurrentUser();
		User user = userService.findUserById(userId);
		RestPreconditions.checkNotNull(user, "User", "ID", userId);
		user.setUsername(userRequest.getUsername());
		user.setPassword(userRequest.getPassword());
		UserDTO updatedUser = null;
		if (currentUser.getId().equals(userId)) {

			updatedUser = new UserDTO(this.userService.updateUser(user, userId));

			Authentication authentication = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(userRequest.getUsername(), userRequest.getPassword()));

			SecurityContextHolder.getContext().setAuthentication(authentication);
			String jwt = jwtUtils.generateJwtToken(authentication);

			UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
			List<String> roles = userDetails.getAuthorities().stream().map(item -> item.getAuthority())
					.collect(Collectors.toList());
					
			log.info(currentUser.getUsername() + " updated user information of " + userRequest.getUsername());
			return ResponseEntity.ok()
					.body(new JwtResponse(jwt, userDetails.getId(), userDetails.getUsername(), roles));
		} else if (currentUser.hasAuthority(ADMIN)) {
			updatedUser = new UserDTO(this.userService.updateUser(user, userId));
			log.info(currentUser.getUsername() + " updated user information of " + userRequest.getUsername());
			return ResponseEntity.ok().body(updatedUser);
		} else {
			throw new AccessDeniedException(currentUser.getUsername() + 
					" cannot update user information of " + user.getUsername());
		}
	}

	@Operation(
		summary = "Accept friend request",
		description = "Add the requested user to the friend list of a user. "+
		"A user can only add themselves to the friend list of another user.")
	@PatchMapping(value = "{userId}/friendrequests/{userToFollowId}")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<UserDTO> acceptFriendRequest(
			@PathVariable("userId") Integer userId,
			@PathVariable("userToFollowId") Integer userToFollowId) {
		User user = userService.findUserById(userId);
		User userToFollow = userService.findUserById(userToFollowId);
		User currentUser = userService.findCurrentUser();
		if (currentUser.getId().equals(userId)) {
			user = userService.acceptFriendRequest(user, userToFollow);
		} else {
			throw new AccessDeniedException(currentUser.getUsername() + " cannot accept friend request of " + user.getUsername());
		}
		UserDTO userUpdated = new UserDTO(user);
		log.info(currentUser.getUsername() + " accepted friend request from " +  userToFollow.getUsername());
		return new ResponseEntity<>(userUpdated, HttpStatus.OK);
	}

	@Operation(
		summary = "Deny friend request",
		description = "Delete user from the friend requests list of a requested user. "+
		"A user can only delete their friend requested users.")
	@DeleteMapping(value = "{userId}/friendrequests/{userToDenyFollowId}")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<MessageResponse> denyFriendRequest(
			@PathVariable("userId") Integer userId,
			@PathVariable("userToDenyFollowId") Integer userToDenyFollowId) {
		User user = userService.findUserById(userId);
		User userToFollow = userService.findUserById(userToDenyFollowId);
		User currentUser = userService.findCurrentUser();
		if (currentUser.getId().equals(userId)) {
			user = userService.deleteFriendRequest(user, userToFollow);
		} else {
			throw new AccessDeniedException(currentUser.getUsername() + " cannot delete friend request of " + user.getUsername());
		}
		log.info(currentUser.getUsername() + " denied friend request from " +  userToFollow.getUsername());
		return new ResponseEntity<>(new MessageResponse("Friend request denied!"), HttpStatus.OK);
	}

	@Operation(
		summary = "Delete friend user",
		description = "Delete user from the friend list of a requested user. "+
		"A user can only delete their friend users.")
	@DeleteMapping(value = "{userId}/friends/{friendId}")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<MessageResponse> deleteFriend(
			@PathVariable("userId") Integer userId,
			@PathVariable("friendId") Integer friendId) {
		User user = userService.findUserById(userId);
		User friend = userService.findUserById(friendId);
		User currentUser = userService.findCurrentUser();
		if (currentUser.getId().equals(userId)) {
			user = userService.deleteFriend(user, friend);
		} else {
			throw new AccessDeniedException(currentUser.getUsername() + " cannot delete friends of " + user.getUsername());
		}
		log.info(currentUser.getUsername() + " unfollowed " +  friend.getUsername());
		return new ResponseEntity<>(new MessageResponse("Friend deleted!"), HttpStatus.OK);
	}

	@Operation(
		summary = "Delete a user",
		description = "Delete a user by specifying their id. This operation must "+
		"be performed by a user authenticated as a Admin.")
	@DeleteMapping(value = "{userId}")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<MessageResponse> delete(@PathVariable("userId") int id) {
		User currentUser = userService.findCurrentUser();
		if (currentUser.hasAuthority(ADMIN)) {
			RestPreconditions.checkNotNull(userService.findUserById(id), "User", "ID", id);
			if (userService.findCurrentUser().getId() != id) {

				User user = userService.findUserById(id);
				User userDeleted = userService.findUserById(0);
				Pageable pageable = AuxForPageable.obtainPage(null,null);
				Integer idForDeleted = 0;
		
					for (Match match: matchService.findMatchesOfUser(user,"all",pageable)) {
						idForDeleted = 0;
						while(idForDeleted>-7 && match.getPlayers().stream().map(e -> e.getId()).toList().contains(idForDeleted)) {
							idForDeleted--;
						}
						userDeleted = userService.findUserById(idForDeleted);

						if (match.getCreator().getId().equals(id)) {
							match.setCreator(userDeleted);
						}
						int userInWinners = indexInList(match.getWinners(),id);
						int userInLosers = indexInList(match.getLosers(),id);
						int userInMatchOrder = indexInList(match.getMatchOrder(),id);
						int userInMatchGuests = indexInList(match.getMatchGuests(),id);
						int userInPlayers = indexInList(match.getPlayers(),id);
						if (userInWinners>=0) {
							match.getWinners().set(userInWinners, userDeleted);
						}
						if (userInLosers>=0) {
							match.getLosers().set(userInLosers, userDeleted);
						}
						if (userInMatchOrder>=0) {
							match.getMatchOrder().set(userInMatchOrder, userDeleted);
						}
						if (userInMatchGuests>=0) {
							match.getMatchGuests().set(userInMatchGuests, userDeleted);
						}
						if (userInPlayers>=0) {
							match.getPlayers().set(userInPlayers, userDeleted);
						}

						if (match.getStartDate()!=null) {
							State state = stateService.getTurnOfPlayer(match,user);
							state.setPlayer(userDeleted);
							stateService.saveState(state);
							if (match.getEndDate()==null) {
								matchService.markLoserFromMatch(match, userDeleted, null);
								if (match.getMatchOrder().get(match.getTurn()).getId().equals(userDeleted.getId())) {
									matchService.updateNewTurn(match);
								} else {
									matchService.checkFinishMatch(match, match.getMatchOrder());
								}
							}
						}

						matchService.saveMatch(match);

						for (Card card: cardService.getAllCardsOfPlayer(match,user)) {
							card.setPlayer(userDeleted);
							cardService.saveCard(card);
						}
						
						for (Comment comment: commentService.getAllCommentsOfUserInMatch(match,user)) {
							comment.setUser(userDeleted);
							commentService.saveComment(comment);
						}

					}
/*
				for (Card card: cardService.getAllCardsOfPlayer(user)) {
					card.setPlayer(userDeleted);
					cardService.saveCard(card);
				}

				for (State state: stateService.getAllStatesOfPlayer(user)) {
					state.setPlayer(userDeleted);
					stateService.saveState(state);
				}

				for (Comment comment: commentService.getAllCommentsOfUser(user)) {
					comment.setUser(userDeleted);
					commentService.saveComment(comment);
				}*/

				userService.deleteUser(id);
				return new ResponseEntity<>(new MessageResponse("User deleted!"), HttpStatus.OK);
			} else
				throw new AccessDeniedException(currentUser.getUsername() + " cannot delete yourself!");
		} else {
			throw new AccessDeniedException(currentUser.getUsername() + " cannot delete users");
		}
	}

	private int indexInList(List<User> users, Integer userId) {
		return users.stream().map(u -> u.getId()).collect(Collectors.toList()).indexOf(userId);
	}

}
