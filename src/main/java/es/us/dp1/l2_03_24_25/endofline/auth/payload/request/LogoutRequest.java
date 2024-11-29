package es.us.dp1.l2_03_24_25.endofline.auth.payload.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class LogoutRequest {
    
    String username;

    public LogoutRequest(String username) {
        this.username=username;
    }
}
