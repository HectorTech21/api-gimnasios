package com.joyfe.gyms.mapper;

import com.joyfe.gyms.dto.GymClassRequest;
import com.joyfe.gyms.dto.GymClassResponse;
import com.joyfe.gyms.model.Gym;
import com.joyfe.gyms.model.GymClass;
import org.springframework.stereotype.Component;

@Component
public class GymClassMapper {

    public GymClass toEntity(Long id, GymClassRequest request) {
        return new GymClass(id, request.name(), request.spots(), request.date(), request.level(), request.gymId());
    }

    // Necesita también el gimnasio para sacar su nombre
    public GymClassResponse toResponse(GymClass gymClass, Gym gym) {
        return new GymClassResponse(gymClass.id(), gymClass.name(), gymClass.spots(), gymClass.date(),
                gymClass.level(), gym.id(), gym.name());
    }
}
