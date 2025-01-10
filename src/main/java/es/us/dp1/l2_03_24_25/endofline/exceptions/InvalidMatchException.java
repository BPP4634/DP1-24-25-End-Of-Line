package es.us.dp1.l2_03_24_25.endofline.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import lombok.Getter;

@ResponseStatus(value = HttpStatus.FORBIDDEN)
@Getter
public class InvalidMatchException  extends AccessDeniedException{

    public InvalidMatchException() {
		super("Two players are required to start match");
	}

	public InvalidMatchException(String message) {
		super(message);
	}
    
}
