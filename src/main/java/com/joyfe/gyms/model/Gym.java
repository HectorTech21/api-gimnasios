package com.joyfe.gyms.model;

// Recurso principal. Record: inmutable, con constructor, accesores, equals y toString generados.
public record Gym(Long id, String name, int capacity, GymType type, boolean open24h) {
}
