package com.joyfe.gyms.repository;

import com.joyfe.gyms.model.Gym;

// El repositorio sabe cómo se guardan los gimnasios, así que también genera los id
public interface GymRepository extends Repository<Gym, Long> {

    Long nextId();
}
