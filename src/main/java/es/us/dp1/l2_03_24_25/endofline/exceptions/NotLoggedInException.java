package es.us.dp1.l2_03_24_25.endofline.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import lombok.Getter;

@ResponseStatus(value = HttpStatus.FORBIDDEN)
@Getter
public class NotLoggedInException extends AccessDeniedException {

    
	public NotLoggedInException() {
		super("You have to log in first!");
	}

	public NotLoggedInException(String message) {
		super(message);
	}
    
}
