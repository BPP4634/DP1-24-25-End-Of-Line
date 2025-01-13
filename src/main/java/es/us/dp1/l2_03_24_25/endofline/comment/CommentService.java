package es.us.dp1.l2_03_24_25.endofline.comment;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l2_03_24_25.endofline.comment.payload.CreateComment;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@Service
public class CommentService {

    CommentRepository commentRepository;

    @Autowired
    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    @Transactional(readOnly = true)
    public List<Comment> getAllCommentsOfMatch(Match match) {
        return commentRepository.findByMatchId(match.getId());
    }

    @Transactional(readOnly = true)
    public List<Comment> getAllCommentsOfUser(User user) {
        return commentRepository.findByUserId(user.getId());
    }

    @Transactional(readOnly = true)
    public List<Comment> getAllCommentsOfUserInMatch(Match match, User user) {
        return commentRepository.findByMatchIdAndUserId(match.getId(), user.getId());
    }

    @Transactional
    public void saveComment(Comment comment) {
        commentRepository.save(comment);
    }

    @Transactional
    public Comment addComment(CreateComment comment, Match match, User user) {
        Comment newComment = new Comment();
        newComment.setText(comment.getText());
        newComment.setMatch(match);
        newComment.setUser(user);
        newComment = commentRepository.save(newComment);
        return newComment;
    }
}
