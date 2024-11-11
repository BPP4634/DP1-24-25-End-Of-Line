package es.us.dp1.l2_03_24_25.endofline.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import lombok.Getter;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
@Getter
public class MatchNotFoundException extends ResourceNotFoundException {

    public MatchNotFoundException(String fieldName, Object fieldValue) {
		super(String.format("Match not found with %s: '%s'", fieldName, fieldValue));
	}

	public MatchNotFoundException(final String message) {
		super(message);
	}

}