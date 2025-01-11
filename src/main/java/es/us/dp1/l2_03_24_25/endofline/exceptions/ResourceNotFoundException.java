package es.us.dp1.l2_03_24_25.endofline.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
@Getter
@Slf4j
public class ResourceNotFoundException extends RuntimeException {

	private static final long serialVersionUID = -3906338266891937036L;

	public ResourceNotFoundException(String resourceName, String fieldName, Object fieldValue) {
		super(String.format("%s not found with %s: '%s'", resourceName, fieldName, fieldValue));
		log.error(String.format("%s not found with %s: '%s'", resourceName, fieldName, fieldValue));
	}

	public ResourceNotFoundException(final String message) {
		super(message);
		log.error(message);
	}

}
