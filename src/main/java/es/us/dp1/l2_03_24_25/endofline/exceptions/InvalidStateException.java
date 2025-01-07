package es.us.dp1.l2_03_24_25.endofline.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import lombok.Getter;

@ResponseStatus(value = HttpStatus.FORBIDDEN)
@Getter
public class InvalidStateException extends AccessDeniedException{

    public InvalidStateException() {
		super("Invalid state");
	}

	public InvalidStateException(String message) {
		super(message);
	}
    
}