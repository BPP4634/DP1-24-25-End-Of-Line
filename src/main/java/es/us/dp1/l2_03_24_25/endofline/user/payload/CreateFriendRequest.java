package es.us.dp1.l2_03_24_25.endofline.user.payload;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateFriendRequest {

    @NotBlank
    String username;
}
