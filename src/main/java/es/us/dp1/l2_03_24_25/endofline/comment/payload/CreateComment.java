package es.us.dp1.l2_03_24_25.endofline.comment.payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateComment {

    @NotBlank
    @Size(max = 30)
    String text;
}
