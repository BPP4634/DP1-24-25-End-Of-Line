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

import jakarta.validation.Valid;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.card.CardService;
import es.us.dp1.l2_03_24_25.endofline.exceptions.ResourceNotFoundException;
import es.us.dp1.l2_03_24_25.endofline.match.Match;

@Service
public class UserService {

	private UserRepository userRepository;

	private CardService cardService;

	@Autowired
	public UserService(UserRepository userRepository, CardService cardService) {
		this.userRepository = userRepository;
		this.cardService = cardService;

	}

	@Transactional
	public User saveUser(User user) throws DataAccessException {
		userRepository.save(user);
		return user;
	}

	@Transactional(readOnly = true)
	public User findUserByUsername(String username) {
		return userRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
	}

	@Transactional(readOnly = true)
	public User findUserById(Integer id) {
		return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
	}

	@Transactional(readOnly = true)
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
	public List<User> findAllUsersExceptTheCurrentOne(User currentUser) {
		List<User> res = userRepository.findAllUsers();
		res.remove(currentUser);
		res.removeAll(currentUser.getFriends());
		return res;
	}

	public Iterable<User> findAllByAuthority(String auth) {
		return userRepository.findAllByAuthority(auth);
	}

	@Transactional
	public User updateUser(@Valid User user, Integer idToUpdate) {
		User toUpdate = findUserById(idToUpdate);
		BeanUtils.copyProperties(user, toUpdate, "id");
		userRepository.save(toUpdate);

		return toUpdate;
	}

	@Transactional
	public User addFriendRequest(User currentUser, User requestedUser) {
		requestedUser.getFriendRequests().add(currentUser);
		return requestedUser;
	}

	@Transactional
	public User acceptFriendRequest(User currentUser, User requestedUser) {
		currentUser.getFriends().add(requestedUser);
		requestedUser.getFriends().add(currentUser);
		currentUser.getFriendRequests().remove(requestedUser);
		return currentUser;
	}

	@Transactional
	public User deleteFriendRequest(User currentUser, User requestedUser) {
		currentUser.getFriendRequests().remove(requestedUser);
		return currentUser;
	}

	@Transactional
	public User deleteFriend(User currentUser, User requestedUser) {
		currentUser.getFriends().remove(requestedUser);
		requestedUser.getFriends().remove(currentUser);
		return currentUser;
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
	public void deleteUser(Integer id) {
		User toDelete = findUserById(id);
		// deleteRelations(id, toDelete.getAuthority().getAuthority());
		// this.userRepository.deletePlayerRelation(id);
		this.userRepository.delete(toDelete);
	}

	@Transactional
	public List<User> orderPlayers(Match match, List<User> players) {
		Comparator<User> cmp = Comparator.comparingInt(p -> p.getId());
		if (match.getRound() > 1) {
			cmp = Comparator.comparingInt(p -> cardService.getLastCardPlaced(match, p)
					.getRawCard().getValue());
		} else {
			List<Card> initialHandCards = cardService.initialHandCard(match);
			cmp = Comparator.comparingInt(p -> initialHandCards.get(players.indexOf(p)).getRawCard().getValue());
			// cmp = Comparator.comparingInt(p -> p.getId());
		}
		return players.stream().sorted(cmp.reversed()).collect(Collectors.toList());
	}
}
