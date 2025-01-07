package es.us.dp1.l2_03_24_25.endofline.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import lombok.Getter;

@ResponseStatus(value = HttpStatus.FORBIDDEN)
@Getter
public class MoreThanOneMatchException extends AccessDeniedException{

    public MoreThanOneMatchException() {
		super("The user is already in a match");
	}

	public MoreThanOneMatchException(String message) {
		super(message);
	}
    
}
