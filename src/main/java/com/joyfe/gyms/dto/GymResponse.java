package com.joyfe.gyms.dto;

import com.joyfe.gyms.model.GymType;

public record GymResponse(Long id, String name, int capacity, GymType type, boolean open24h) {
}
