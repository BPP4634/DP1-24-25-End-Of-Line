package es.us.dp1.l2_03_24_25.endofline.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import lombok.Getter;

@ResponseStatus(value = HttpStatus.FORBIDDEN)
@Getter
public class NotTheCreatorException extends AccessDeniedException{

    public NotTheCreatorException(String matchName, String playerToRemove, String actualPlayer) {
		super(String.format("The player %s is not the creator of %s, so they can't remove the player %s", actualPlayer, matchName, playerToRemove));
	}

    public NotTheCreatorException(String matchName, String actualPlayer) {
		super(String.format("The player %s is not the creator of %s, so they can't start the match", actualPlayer, matchName));
	}

	public NotTheCreatorException(String message) {
		super(message);
	}

}