package com.joyfe.gyms.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class GymClassNotFoundException extends GymException {

    public GymClassNotFoundException(Long id) {
        super("No existe ninguna clase con id " + id);
    }
}
