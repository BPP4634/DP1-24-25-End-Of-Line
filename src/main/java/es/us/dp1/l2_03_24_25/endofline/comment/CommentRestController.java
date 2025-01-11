package es.us.dp1.l2_03_24_25.endofline.comment;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l2_03_24_25.endofline.comment.payload.CreateComment;
import es.us.dp1.l2_03_24_25.endofline.exceptions.AccessDeniedException;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchService;
import es.us.dp1.l2_03_24_25.endofline.user.User;
import es.us.dp1.l2_03_24_25.endofline.user.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/comments")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Comments", description = "Comment management API")
public class CommentRestController {

    @Autowired
    private CommentService commentService;

    @Autowired
    private MatchService matchService;

    @Autowired
    private UserService userService;

    @Operation(
        summary = "Retrieve a list of comments by matchId",
        description = "Get a list of comments by specifying their matchId. "+
        "This operation must be performed by a match player, an admin user, "+ 
        "spectators (if the match is public) or guests (if the match is private)."
    )
    @GetMapping(value = "/matches/{matchId}")
    public ResponseEntity<List<CommentDTO>> getAllCommentsOfMatch(@PathVariable("matchId") Integer matchId) {
        Match match = matchService.findMatchById(matchId);
        User user = userService.findCurrentUser();
        matchService.checkUserCanBeInMatch(match, user);
        List<Comment> comments = commentService.getAllCommentsOfMatch(match);
        List<CommentDTO> commentDTOs = comments.stream().map(CommentDTO::new).toList();
        return new ResponseEntity<>(commentDTOs, HttpStatus.OK);
    }

    @Operation(
        summary = "Create a comment",
        description = "Add a new comment to the comments list of a match, "+
        "by specifying their matchId and userId. This operation must be performed by a match player, "+
        "an admin user, spectators (if the match is public) or guests (if the match is private)."
    )
    @PostMapping(value = "/matches/{matchId}/users/{userId}")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<CommentDTO> addComment(@RequestBody @Valid CreateComment comment,
            @PathVariable("matchId") Integer matchId,
            @PathVariable("userId") Integer userId) {
        User currentUser = userService.findCurrentUser();
        User user = userService.findUserById(userId);
        Match match = matchService.findMatchById(matchId);
        matchService.checkUserCanBeInMatch(match, currentUser);
        Comment newComment;
        if (userId.equals(currentUser.getId())) {
            newComment = commentService.addComment(comment, match, user);
        } else {
            throw new AccessDeniedException(
                    currentUser.getUsername() + " cannot post a new comment for "+user.getUsername() + ", in "
                        + match.getName() + " match");
        }

        CommentDTO commentDTO = new CommentDTO(newComment);
        return new ResponseEntity<>(commentDTO, HttpStatus.CREATED);
    }

}
