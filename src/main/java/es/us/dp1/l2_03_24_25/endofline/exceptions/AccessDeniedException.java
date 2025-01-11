package es.us.dp1.l2_03_24_25.endofline.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

@ResponseStatus(value = HttpStatus.FORBIDDEN)
@Getter
@Slf4j
public class AccessDeniedException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1461835347378078101L;

	public AccessDeniedException() {
		super("Access denied!");
		log.error("Access denied!");
	}

	public AccessDeniedException(String message) {
		super(message);
		log.error(message);
	}

}
