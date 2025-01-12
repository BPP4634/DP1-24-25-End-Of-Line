package es.us.dp1.l2_03_24_25.endofline.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import es.us.dp1.l2_03_24_25.endofline.match.MatchStatus;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

@ResponseStatus(value = HttpStatus.FORBIDDEN)
@Getter
@Slf4j
public class CannotAddToMatchException extends AccessDeniedException{

    public CannotAddToMatchException(String matchName, String playerToAdd, MatchStatus matchStatus) {
        super(String.format("The player %s cannot be added to the match %s", playerToAdd, matchName));
        if (matchStatus.equals(MatchStatus.COMPLETO)) {
            log.error(String.format("The player %s cannot be added to the match %s because it reached the maximum of players", playerToAdd, matchName));
        } else {
            log.error(String.format("The player %s cannot be added to the match %s because it has already started", playerToAdd, matchName));
        }
	}

	public CannotAddToMatchException(String message) {
		super(message);
		log.error(message);
	}

    
}
