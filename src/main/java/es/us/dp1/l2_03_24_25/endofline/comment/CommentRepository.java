package es.us.dp1.l2_03_24_25.endofline.comment;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface CommentRepository extends CrudRepository<Comment, Integer> {

    List<Comment> findByMatchId(Integer matchId);

    List<Comment> findByUserId(Integer userId);

    List<Comment> findByMatchIdAndUserId(Integer id, Integer id2);

}
