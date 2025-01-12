package es.us.dp1.l2_03_24_25.endofline.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import lombok.Getter;

@ResponseStatus(value = HttpStatus.FORBIDDEN)
@Getter
public class NotEnoughEnergy extends AccessDeniedException{

    public NotEnoughEnergy(String actualPlayer, String match) {
		super(String.format("The player %s has already used all their energy points in the match %s", actualPlayer, match));
	}

	public NotEnoughEnergy(String message) {
		super(message);
	}

    public NotEnoughEnergy() {
		super(("The player has already used all their energy points"));
	}


}