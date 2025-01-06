package es.us.dp1.l2_03_24_25.endofline.comment;

import es.us.dp1.l2_03_24_25.endofline.match.LimitedMatchDTO;
import es.us.dp1.l2_03_24_25.endofline.match.MatchDTO;
import es.us.dp1.l2_03_24_25.endofline.user.LimitedUserDTO;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CommentDTO {

    @Id
    Integer id;

    @NotBlank
    @Size(max = 30)
    String text;

    @NotNull
    LimitedUserDTO user;

    @NotNull
    LimitedMatchDTO match;

    public CommentDTO(Comment c) {
        this.id = c.getId();
        this.text = c.getText();
        this.user = new LimitedUserDTO(c.getUser());
        this.match = new LimitedMatchDTO(c.getMatch());
    }

}
