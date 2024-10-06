package es.us.dp1.l2_03_24_25.endofline.auth.payload.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MessageResponse {

	private String message;

	public MessageResponse(String message) {
		this.message = message;
	}

}
