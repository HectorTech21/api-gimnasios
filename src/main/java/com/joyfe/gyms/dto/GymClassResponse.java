package com.joyfe.gyms.dto;

import com.joyfe.gyms.model.Level;

import java.time.LocalDate;

// Añade gymName, que no está en el modelo GymClass: para eso sirve el DTO
public record GymClassResponse(Long id, String name, int spots, LocalDate date, Level level,
                               Long gymId, String gymName) {
}
