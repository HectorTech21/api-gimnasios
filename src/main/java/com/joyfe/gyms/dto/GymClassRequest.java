package com.joyfe.gyms.dto;

import com.joyfe.gyms.model.Level;

import java.time.LocalDate;

// El gymId va en el cuerpo: así sabemos a qué gimnasio pertenece la clase
public record GymClassRequest(String name, int spots, LocalDate date, Level level, Long gymId) {
}
