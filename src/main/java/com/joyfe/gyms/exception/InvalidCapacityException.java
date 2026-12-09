package com.joyfe.gyms.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// 400: el aforo de un gimnasio tiene que ser mayor que 0
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidCapacityException extends GymException {

    public InvalidCapacityException(int capacity) {
        super("El aforo tiene que ser mayor que 0 y se ha indicado " + capacity);
    }
}
