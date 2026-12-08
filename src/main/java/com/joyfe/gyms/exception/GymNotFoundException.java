package com.joyfe.gyms.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// @ResponseStatus: Spring responde con un 404 cuando sale esta excepción
@ResponseStatus(HttpStatus.NOT_FOUND)
public class GymNotFoundException extends GymException {

    public GymNotFoundException(Long id) {
        super("No existe ningún gimnasio con id " + id);
    }
}
