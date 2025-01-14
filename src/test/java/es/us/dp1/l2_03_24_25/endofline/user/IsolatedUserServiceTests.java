package es.us.dp1.l2_03_24_25.endofline.user;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.util.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;

import es.us.dp1.l2_03_24_25.endofline.card.Card;
import es.us.dp1.l2_03_24_25.endofline.card.CardService;
import es.us.dp1.l2_03_24_25.endofline.card.RawCard;
import es.us.dp1.l2_03_24_25.endofline.exceptions.BadRequestException;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.user.payload.CreateFriendRequest;
import es.us.dp1.l2_03_24_25.endofline.user.payload.EditUserRequest;

@ExtendWith(MockitoExtension.class)
public class IsolatedUserServiceTests {

    UserService us;

    @Mock
    CardService cs;

    @Mock
    UserRepository ur;

    @Mock
    PasswordEncoder passwordEncoder;

    private User u1, u2, u3, u4;
    private Match m1, m2;
    private Card c1, c2, c3;
    private RawCard r1, r2, r3;
    private Pageable pageable;
    private CreateFriendRequest cfr;
    private EditUserRequest eur;

    @BeforeEach
    public void setup() {

        us = new UserService(ur, cs, passwordEncoder);

        u1 = new User();
        u1.setUsername("username");
        u1.setPassword("password");
        u1.setId(50);
        u1.setFriendRequests(new HashSet<>());

        u2 = new User();
        u2.setId(51);
        u2.setOnline(true);
        u2.setFriends(new HashSet<>(Set.of(u1)));

        u3 = new User();
        u3.setId(52);
        u3.setOnline(false);
        u3.setFriendRequests(new HashSet<>(Set.of(u2)));
        u3.setFriends(new HashSet<>(Set.of(u1)));

        u4 = new User();
        u4.setId(53);
        u4.setFriendRequests(new HashSet<>(Set.of(u2)));
        u4.setFriends(new HashSet<>());

        u1.setFriends(new HashSet<>(Set.of(u2, u3)));

        u2.setFriendRequests(new HashSet<>(Set.of(u4)));

        m1 = new Match();
        m1.setRound(0);
        m2 = new Match();
        m2.setRound(5);

        r1 = new RawCard();
        r1.setValue(1);
        r2 = new RawCard();
        r2.setValue(2);
        r3 = new RawCard();
        r3.setValue(3);

        c1 = new Card();
        c1.setRawCard(r1);
        c2 = new Card();
        c2.setRawCard(r2);
        c3 = new Card();
        c3.setRawCard(r3);

        cfr = new CreateFriendRequest();
        cfr.setUsername("player20");

        eur = new EditUserRequest();
        eur.setUsername("new username");
        eur.setPassword("mew password");

        pageable = PageRequest.of(0, 10);

    }

    @Test
    public void shouldOrderPlayersForRoundNumberGreaterThanOne() {
        when(cs.getLastCardPlaced(m2, u1, true)).thenReturn(c1);
        when(cs.getLastCardPlaced(m2, u2, true)).thenReturn(c2);
        when(cs.getLastCardPlaced(m2, u3, true)).thenReturn(c3);
        List<User> orderedPlayers = us.orderPlayers(m2, List.of(u1, u2, u3));
        assertEquals(orderedPlayers, List.of(u3, u2, u1));
    }

    @Test
    public void shouldOrderPlayersForInitialRound() {
        when(cs.initialHandCard(m1)).thenReturn(new ArrayList<>(List.of(c1, c2, c3)));
        List<User> orderedPlayers = us.orderPlayers(m1, List.of(u1, u2, u3));
        assertEquals(orderedPlayers, List.of(u3, u2, u1));
    }

    @Test
    public void shouldFindAllFriends() {
        when(ur.findAllFriends(u1.getId(), pageable)).thenReturn(new PageImpl<>(List.of(u2, u3)));
        Page<User> friends = us.getAllFriendsOfMinePageable(u1, pageable);
        assertEquals(2, friends.getSize());
    }

    @Test
    public void shouldFindAllFriendsOnline() {
        when(ur.findAllFriendsOnline(u1.getId(), pageable)).thenReturn(new PageImpl<>(List.of(u2)));
        Page<User> friendsOnline = us.getAllFriendsOnlineOfMine(u1, pageable);
        assertEquals(1, friendsOnline.getSize());
    }

    @Test
    public void shouldFindAllFriendRequests() {
        when(ur.findAllFriendRequests(u3.getId(), pageable)).thenReturn(new PageImpl<>(List.of(u2)));
        Page<User> friendRequests = us.findAllFriendRequests(u3, pageable);
        assertEquals(1, friendRequests.getSize());
    }

    @Test
    public void shouldAddFriendRequest() {
        int original = u2.getFriendRequests().size();
        when(ur.findByUsername(cfr.getUsername())).thenReturn(Optional.of(u2));
        us.addFriendRequest(u3, cfr);
        assertTrue(original < u2.getFriendRequests().size());
    }

    @Test
    public void shouldNotAddFriendRequest() {
        when(ur.findByUsername(cfr.getUsername())).thenReturn(Optional.of(u1));
        BadRequestException exception = assertThrows(BadRequestException.class,
                () -> us.addFriendRequest(u3, cfr));
        assertEquals("Friendship already exists between " + u3.getUsername()
                + " and " + cfr.getUsername(), exception.getMessage());
    }

    @Test
    public void shouldNotSendFriendRequestToSelf() {
        when(ur.findByUsername(cfr.getUsername())).thenReturn(Optional.of(u1));
        BadRequestException exception = assertThrows(BadRequestException.class,
                () -> us.addFriendRequest(u1, cfr));
        assertEquals(u1.getUsername() + " cannot be friends with yourself", exception.getMessage());
    }

    @Test
    public void shouldUdpdateUser() {
        when(ur.findById(u1.getId())).thenReturn(Optional.of(u1));
        when(ur.existsByUsername(anyString())).thenReturn(false);
        when(passwordEncoder.encode(any())).thenReturn(eur.getPassword());

        assertEquals(eur.getUsername(), us.updateUser(eur, u1.getId()).getUsername());
        assertEquals(eur.getPassword(), us.updateUser(eur, u1.getId()).getPassword());
    }

    @Test
    public void shouldNotUpdateUserWithAnExistingUsername() {
        when(ur.findById(u1.getId())).thenReturn(Optional.of(u1));
        when(ur.existsByUsername(anyString())).thenReturn(true);

        BadRequestException exception = assertThrows(BadRequestException.class,
                () -> us.updateUser(eur, u1.getId()));
        assertEquals("You choose the username " + eur.getUsername()
                + ", already in use", exception.getMessage());
    }

    @Test
    public void shouldAcceptFriendRequest() {
        int friendsOfU3 = u3.getFriends().size();
        int friendRequestsOfU3 = u3.getFriendRequests().size();
        int friendsOfU2 = u2.getFriends().size();
        us.acceptFriendRequest(u3, u2);
        assertTrue(friendsOfU3 < u3.getFriends().size());
        assertTrue(friendRequestsOfU3 > u3.getFriendRequests().size());
        assertTrue(friendsOfU2 < u2.getFriends().size());
    }

    @Test
    public void shouldNotAcceptFriendRequest() {
        BadRequestException exception = assertThrows(BadRequestException.class,
                () -> us.acceptFriendRequest(u3, u1));
        assertEquals("A Friend request from " + u1.getUsername()
                + " is required for " + u3.getUsername() + " to accept it", exception.getMessage());
    }

    @Test
    public void shouldDeleteFriendRequestByEachSideIfTwoUsersBecomeFriends() {
        int friendRequestsOfU2 = u2.getFriendRequests().size();
        int friendRequestsOfU4 = u4.getFriendRequests().size();
        us.acceptFriendRequest(u2, u4);
        assertTrue(friendRequestsOfU2 > u2.getFriendRequests().size());
        assertTrue(friendRequestsOfU4 > u4.getFriendRequests().size());
    }

    @Test
    public void shouldDeleteFriendRequest() {
        int original = u3.getFriendRequests().size();
        us.deleteFriendRequest(u3, u2);
        assertTrue(original > u3.getFriendRequests().size());
    }

    @Test
    public void shouldNotDeleteFriendRequest() {
        BadRequestException exception = assertThrows(BadRequestException.class,
                () -> us.deleteFriendRequest(u1, u4));
        assertEquals("A friend request from " + u4.getUsername()
                + " is required for " + u1.getUsername() + " to delete it", exception.getMessage());
    }

    @Test
    public void shouldDeleteFriend() {
        int friendsOfU1 = u1.getFriends().size();
        int friendsOfU2 = u2.getFriends().size();
        us.deleteFriend(u1, u2);
        assertTrue(friendsOfU1 > u1.getFriends().size());
        assertTrue(friendsOfU2 > u2.getFriends().size());
    }

    @Test
    public void shouldNotDeleteFriend() {
        BadRequestException exception = assertThrows(BadRequestException.class,
                () -> us.deleteFriend(u1, u4));
        assertEquals("Friendship with " + u4.getUsername()
                + " is required for " + u1.getUsername() + " to delete it", exception.getMessage());
    }

    @Test
    public void shouldChangeUserToOnline() {
        Boolean online = u3.getOnline();
        us.changeUserToOnline(u3);
        assertNotEquals(online, u3.getOnline());
    }

    @Test
    public void shouldChangeUserToOffline() {
        Boolean online = u2.getOnline();
        us.changeUserToOffline(u2);
        assertNotEquals(online, u2.getOnline());
    }

}
