package com.joyfe.gyms.dto;

import com.joyfe.gyms.model.Level;

import java.util.Map;

// Resumen de un gimnasio calculado con Streams
public record GymStatsResponse(Long gymId, String gymName, int totalClasses,
                               Map<Level, Long> classesByLevel, int totalSpots) {
}
