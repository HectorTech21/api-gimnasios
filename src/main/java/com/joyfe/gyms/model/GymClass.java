package com.joyfe.gyms.model;

import java.time.LocalDate;

// Recurso secundario: cada clase pertenece a un gimnasio, por eso guarda su gymId
public record GymClass(Long id, String name, int spots, LocalDate date, Level level, Long gymId) {
}
