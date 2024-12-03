package es.us.dp1.l2_03_24_25.endofline.user;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class IsolatedUserServiceTests {

    UserService us;

    @Mock
    UserRepository ur;

    private User u1, u2, u3, u4;

    @BeforeEach
    public void setup() {

        us = new UserService(ur, null, null);

        u1 = new User();

        u2 = new User();
        u2.setOnline(true);
        u2.setFriends(new HashSet<>(Set.of(u1)));

        u3 = new User();
        u3.setOnline(false);
        u3.setFriendRequests(new HashSet<>(Set.of(u2)));
        u3.setFriends(new HashSet<>(Set.of(u1)));

        u4 = new User();
        u4.setFriendRequests(new HashSet<>(Set.of(u2)));
        u4.setFriends(new HashSet<>());

        u1.setFriends(new HashSet<>(Set.of(u2, u3)));

        u2.setFriendRequests(new HashSet<>(Set.of(u4)));

    }

    @Test
    public void shouldFindAllNoFollowingUsers() {
        when(us.findAllNoFollowingUsers(u2)).thenReturn(new ArrayList<>(List.of(u3)));
        List<User> noFriends = us.findAllNoFollowingUsers(u2);
        assertFalse(noFriends.contains(u1));
        assertTrue(noFriends.contains(u3));
    }

    @Test
    public void shouldFindAllFriends() {
        List<User> friends = us.findAllFriends(u1);
        assertEquals(2, friends.size());
    }

    @Test
    public void shouldFindAllFriendsOnline() {
        List<User> friendsOnline = us.findAllFriendsOnline(u1);
        assertEquals(1, friendsOnline.size());
    }

    @Test
    public void shouldFindAllFriendRequests() {
        List<User> friendRequests = us.findAllFriendRequests(u3);
        assertEquals(1, friendRequests.size());
    }

    @Test
    public void shouldAddFriendRequest() {
        int original = u2.getFriendRequests().size();
        us.addFriendRequest(u3, u2);
        assertTrue(original < u2.getFriendRequests().size());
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
    public void shouldDeleteFriend() {
        int friendsOfU1 = u1.getFriends().size();
        int friendsOfU2 = u2.getFriends().size();
        us.deleteFriend(u1, u2);
        assertTrue(friendsOfU1 > u1.getFriends().size());
        assertTrue(friendsOfU2 > u2.getFriends().size());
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
