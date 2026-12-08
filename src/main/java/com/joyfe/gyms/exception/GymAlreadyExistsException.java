package com.joyfe.gyms.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// 409: el nombre del gimnasio no se puede repetir
@ResponseStatus(HttpStatus.CONFLICT)
public class GymAlreadyExistsException extends GymException {

    public GymAlreadyExistsException(String name) {
        super("Ya existe un gimnasio con el nombre " + name);
    }
}
