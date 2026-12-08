package com.joyfe.gyms.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// 409: no se borra un gimnasio que todavía tiene clases
@ResponseStatus(HttpStatus.CONFLICT)
public class GymHasClassesException extends GymException {

    public GymHasClassesException(Long id, int classes) {
        super("El gimnasio " + id + " tiene " + classes + " clase(s) y no se puede borrar");
    }
}
