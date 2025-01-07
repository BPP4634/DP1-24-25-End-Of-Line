package es.us.dp1.l2_03_24_25.endofline.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import lombok.Getter;

@ResponseStatus(value = HttpStatus.FORBIDDEN)
@Getter
public class LessThanZeroMatch  extends AccessDeniedException{

    public LessThanZeroMatch() {
		super("The user is not in a match");
	}

	public LessThanZeroMatch(String message) {
		super(message);
	}
    
}