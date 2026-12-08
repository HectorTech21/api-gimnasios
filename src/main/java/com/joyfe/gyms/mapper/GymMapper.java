package com.joyfe.gyms.mapper;

import com.joyfe.gyms.dto.GymRequest;
import com.joyfe.gyms.dto.GymResponse;
import com.joyfe.gyms.dto.GymStatsResponse;
import com.joyfe.gyms.model.Gym;
import com.joyfe.gyms.model.Level;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class GymMapper {

    // El id no viene en la petición: lo recibe aparte
    public Gym toEntity(Long id, GymRequest request) {
        return new Gym(id, request.name(), request.capacity(), request.type(), request.open24h());
    }

    public GymResponse toResponse(Gym gym) {
        return new GymResponse(gym.id(), gym.name(), gym.capacity(), gym.type(), gym.open24h());
    }

    public GymStatsResponse toStats(Gym gym, int totalClasses, Map<Level, Long> classesByLevel, int totalSpots) {
        return new GymStatsResponse(gym.id(), gym.name(), totalClasses, classesByLevel, totalSpots);
    }
}
