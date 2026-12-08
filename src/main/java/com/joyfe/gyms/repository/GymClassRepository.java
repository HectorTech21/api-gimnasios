package com.joyfe.gyms.repository;

import com.joyfe.gyms.model.GymClass;

import java.util.List;

public interface GymClassRepository extends Repository<GymClass, Long> {

    Long nextId();

    List<GymClass> findByGymId(Long gymId);
}
