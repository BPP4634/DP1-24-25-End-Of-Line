package es.us.dp1.l2_03_24_25.endofline.exceptions;

import java.util.Collection;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ResponseStatus;

import lombok.extern.slf4j.Slf4j;

@ResponseStatus(value = HttpStatus.BAD_REQUEST)
@Slf4j
public class BadRequestException extends RuntimeException {
    public BadRequestException(Collection<ObjectError> errors) {       
        super(errors.stream()
                    .map(ObjectError::getDefaultMessage)
                    .collect(Collectors.joining(",")));
    }

    public BadRequestException(String message) {
        super(message);
        log.error(message);
    }
}
