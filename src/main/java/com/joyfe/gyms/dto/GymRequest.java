package com.joyfe.gyms.dto;

import com.joyfe.gyms.model.GymType;

// Alta o modificación de gimnasio: el id no viene en la petición, lo asigna el servidor.
public record GymRequest(String name, int capacity, GymType type, boolean open24h) {
}
