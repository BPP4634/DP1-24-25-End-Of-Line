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

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.card.CardService;
import es.us.dp1.l2_03_24_25.endofline.exceptions.BadRequestException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.user.payload.CreateFriendRequest;
import es.us.dp1.l2_03_24_25.endofline.user.payload.EditUserRequest;

@Service
public class UserService {

	private UserRepository userRepository;

	private CardService cardService;

	private PasswordEncoder passwordEncoder;

	@Autowired
	public UserService(UserRepository userRepository, CardService cardService, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.cardService = cardService;
		this.passwordEncoder = passwordEncoder;

	}

	@Transactional
	public User saveUser(User user) throws DataAccessException {
		userRepository.save(user);
		return user;
	}

	@Transactional(readOnly = true, rollbackFor = ResourceNotFoundException.class)
	public User findUserByUsername(String username) {
		return userRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
	}

	@Transactional(readOnly = true, rollbackFor = ResourceNotFoundException.class)
	public User findUserById(Integer id) {
		return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
	}

	@Transactional(readOnly = true, rollbackFor = ResourceNotFoundException.class)
	public User findCurrentUser() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth == null)
			throw new ResourceNotFoundException("Nobody authenticated!");
		else
			return userRepository.findByUsername(auth.getName())
					.orElseThrow(() -> new ResourceNotFoundException("User", "Username", auth.getName()));
	}

	public Boolean existsUser(String username) {
		return userRepository.existsByUsername(username);
	}

	@Transactional(readOnly = true)
	public Iterable<User> findAll() {
		return userRepository.findAll();
	}

	@Transactional(readOnly = true)
	public Page<User> findAllByPage(Pageable pageable) {
		return userRepository.findAllByIdGreaterThan(0, pageable);
	}

	@Transactional(readOnly = true)
	public Iterable<User> findAllByAuthority(String auth) {
		return userRepository.findAllByAuthority(auth);
	}

	@Transactional
	public User updateUser(EditUserRequest user, Integer idToUpdate) {
		User toUpdate = findUserById(idToUpdate);
		Boolean usernameExists = userRepository.existsByUsername(user.getUsername());
		if (toUpdate.getUsername().equals(user.getUsername()) || !usernameExists) {
			toUpdate.setUsername(user.getUsername());
			toUpdate.setPassword(passwordEncoder.encode(user.getPassword()));
			userRepository.save(toUpdate);
		} else {
			throw new BadRequestException("You choose the username " + user.getUsername() + ", already in use");
		}
		return toUpdate;
	}

	@Transactional
	public void deleteUser(Integer id) {
		User toDelete = findUserById(id);
		// deleteRelations(id, toDelete.getAuthority().getAuthority());
		// this.userRepository.deletePlayerRelation(id);

		List<User> users = (List<User>) findAll();
		users.stream().filter(u -> u.getFriendRequests().contains(toDelete))
				.forEach(u -> u.getFriendRequests().remove(toDelete));
		users.stream().filter(u -> u.getFriends().contains(toDelete)).forEach(u -> u.getFriends().remove(toDelete));

		this.userRepository.delete(toDelete);
	}

	@Transactional
	public List<User> orderPlayers(Match match, List<User> players) {
		Comparator<User> cmp;
		if (match.getRound() > 1) {
			cmp = Comparator.comparingInt(p -> cardService.getLastCardPlaced(match, p, true)
					.getRawCard().getValue());
		} else {
			List<Card> initialHandCards = cardService.initialHandCard(match);
			cmp = Comparator.comparingInt(p -> initialHandCards.get(players.indexOf(p)).getRawCard().getValue());
		}
		return new ArrayList<>(players.stream().sorted(cmp.reversed()).collect(Collectors.toList()));
	}

	@Transactional(readOnly = true)
	public Page<User> getAllFriendsOfMinePageable(User user, Pageable pageable) {
		return userRepository.findAllFriends(user.getId(), pageable);
	}

	@Transactional(readOnly = true)
	public Page<User> getAllFriendsOnlineOfMine(User user, Pageable pageable) {
		return userRepository.findAllFriendsOnline(user.getId(), pageable);
	}

	@Transactional(readOnly = true)
	public Page<User> findAllFriendRequests(User user, Pageable pageable) {
		return userRepository.findAllFriendRequests(user.getId(), pageable);
	}

	@Transactional(rollbackFor = BadRequestException.class)
	public User addFriendRequest(User user, CreateFriendRequest userToFollow) {
		String usernameUserToFollow = userToFollow.getUsername().trim();
		User requestedUser = findUserByUsername(usernameUserToFollow);
		if (user.getId() != requestedUser.getId()) {
			Set<User> friends = requestedUser.getFriends();
			if (!friends.contains(user)) {
				requestedUser.getFriendRequests().add(user);
				userRepository.save(requestedUser);
			} else {
				throw new BadRequestException("Friendship already exists between " + user.getUsername()
						+ " and " + userToFollow.getUsername());
			}
		} else {
			throw new BadRequestException(user.getUsername() + " cannot be friends with yourself");
		}
		return user;
	}

	@Transactional(rollbackFor = BadRequestException.class)
	public User acceptFriendRequest(User user, User requestedUser) {
		if (user.getFriendRequests().contains(requestedUser)) {
			user.getFriends().add(requestedUser);
			requestedUser.getFriends().add(user);
			user.getFriendRequests().remove(requestedUser);
			if (requestedUser.getFriendRequests().contains(user)) {
				requestedUser.getFriendRequests().remove(user);
			}
			userRepository.save(user);
			userRepository.save(requestedUser);
		} else {
			throw new BadRequestException("A Friend request from " + requestedUser.getUsername()
					+ " is required for " + user.getUsername() + " to accept it");
		}
		return user;
	}

	@Transactional(rollbackFor = BadRequestException.class)
	public User deleteFriendRequest(User user, User requestedUser) {
		if (user.getFriendRequests().contains(requestedUser)) {
			user.getFriendRequests().remove(requestedUser);
			userRepository.save(user);
		} else {
			throw new BadRequestException("A friend request from " + requestedUser.getUsername()
					+ " is required for " + user.getUsername() + " to delete it");
		}
		return user;
	}

	@Transactional(rollbackFor = BadRequestException.class)
	public User deleteFriend(User user, User friend) {
		if (user.getFriends().contains(friend)) {
			user.getFriends().remove(friend);
			friend.getFriends().remove(user);
			userRepository.save(user);
			userRepository.save(friend);
		} else {
			throw new BadRequestException("Friendship with " + friend.getUsername()
					+ " is required for " + user.getUsername() + " to delete it");
		}

		return user;
	}

	@Transactional
	public void changeUserToOnline(User user) {
		user.setOnline(true);
		userRepository.save(user);
	}

	@Transactional
	public void changeUserToOffline(User user) {
		user.setOnline(false);
		userRepository.save(user);
	}

	@Transactional
	public User userSpectateMatch(User user, Integer matchId) throws DataAccessException {
		if (user.getMatchesSpectated() == null) {
			user.setMatchesSpectated(new HashSet<>());
		}
		user.getMatchesSpectated().add(matchId);
		userRepository.save(user);
		return user;
	}
}
