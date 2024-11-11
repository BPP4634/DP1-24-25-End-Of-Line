package es.us.dp1.l2_03_24_25.endofline.user;

import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDTO {

    @Id
    Integer id;

    String username;

    public UserDTO(){

    }

    public UserDTO(User u){
        this.id = u.getId();
        this.username = u.getUsername();
    }
}
