package es.us.dp1.l2_03_24_25.endofline.user;

import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class LimitedUserDTO {
    @Id
    Integer id;

    String username;

    public LimitedUserDTO(User u) {
        this.id = u.getId();
        this.username = u.getUsername();
    }
}
