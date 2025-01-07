package es.us.dp1.l2_03_24_25.endofline.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import lombok.Getter;

@ResponseStatus(value = HttpStatus.FORBIDDEN)
@Getter
public class NotTheUserException extends AccessDeniedException {

    public NotTheUserException(String matchName, String playerToAdd, String actualPlayer) {
		super(String.format("The player %s cannot add %s to the match %s, only a player can add themself", actualPlayer, playerToAdd, matchName));
	}

	public NotTheUserException(final String message) {
		super(message);
	}

}