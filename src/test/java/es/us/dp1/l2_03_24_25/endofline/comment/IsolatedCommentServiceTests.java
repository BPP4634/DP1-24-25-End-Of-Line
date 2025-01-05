package es.us.dp1.l2_03_24_25.endofline.comment;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import es.us.dp1.l2_03_24_25.endofline.comment.payload.CreateComment;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@ExtendWith(MockitoExtension.class)
public class IsolatedCommentServiceTests {

    CommentService cs;

    @Mock
    CommentRepository cr;

    private Match m1;
    private User u1;
    private Comment c1, c2, c3;
    private CreateComment cc1;

    @BeforeEach
    public void setUp() {

        cs = new CommentService(cr);

        m1 = new Match();
        m1.setId(30);

        u1 = new User();

        c1 = new Comment();
        c2 = new Comment();
        c3 = new Comment();

        cc1 = new CreateComment();
        cc1.setText("hola");
    }

    @Test
    public void shouldGetAllMessagesOfMatch() {
        when(cr.findByMatchId(m1.getId())).thenReturn(new ArrayList<>(List.of(c1, c2, c3)));
        List<Comment> comments = cs.getAllMessagesOfMatch(m1);
        assertTrue(comments.containsAll(List.of(c1, c2, c3)));
    }

    @Test
    public void shouldAddComment() {
        Comment comment = cs.addComment(cc1, m1, u1);
        verify(cr).save(any());
    }
}
