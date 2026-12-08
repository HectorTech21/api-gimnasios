package com.joyfe.gyms.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// 400: las plazas de una clase tienen que estar entre 1 y 50
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidSpotsException extends GymException {

    public InvalidSpotsException(int spots) {
        super("Las plazas tienen que estar entre 1 y 50 y se han indicado " + spots);
    }
}
