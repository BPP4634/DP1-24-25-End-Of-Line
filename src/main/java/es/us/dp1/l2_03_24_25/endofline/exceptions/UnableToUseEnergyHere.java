package es.us.dp1.l2_03_24_25.endofline.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import lombok.Getter;

@ResponseStatus(value = HttpStatus.FORBIDDEN)
@Getter
public class UnableToUseEnergyHere extends AccessDeniedException{

    public UnableToUseEnergyHere(String actualPlayer) {
		super(String.format("The player %s cannot use that energy here", actualPlayer));
	}

    public UnableToUseEnergyHere() {
		super(("The player cannot use that energy here"));
	}


}