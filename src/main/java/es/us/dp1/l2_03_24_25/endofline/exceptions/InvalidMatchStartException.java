package es.us.dp1.l2_03_24_25.endofline.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import lombok.Getter;

@ResponseStatus(value = HttpStatus.FORBIDDEN)
@Getter
public class InvalidMatchStartException  extends AccessDeniedException{

    public InvalidMatchStartException() {
		super("Two players are required to start match");
	}

	public InvalidMatchStartException(String message) {
		super(message);
	}
    
}
