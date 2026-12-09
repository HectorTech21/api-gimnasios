package com.joyfe.gyms.service;

import com.joyfe.gyms.dto.GymClassRequest;
import com.joyfe.gyms.dto.GymClassResponse;
import com.joyfe.gyms.dto.SpotsChange;
import com.joyfe.gyms.exception.GymClassNotFoundException;
import com.joyfe.gyms.exception.GymNotFoundException;
import com.joyfe.gyms.exception.InvalidSpotsException;
import com.joyfe.gyms.mapper.GymClassMapper;
import com.joyfe.gyms.model.Gym;
import com.joyfe.gyms.model.GymClass;
import com.joyfe.gyms.model.Level;
import com.joyfe.gyms.repository.GymClassRepository;
import com.joyfe.gyms.repository.GymRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GymClassService {

    private static final int MIN_SPOTS = 1;
    private static final int MAX_SPOTS = 50;

    private final GymClassRepository gymClassRepository;
    private final GymRepository gymRepository;
    private final GymClassMapper gymClassMapper;

    public GymClassService(GymClassRepository gymClassRepository, GymRepository gymRepository,
                           GymClassMapper gymClassMapper) {
        this.gymClassRepository = gymClassRepository;
        this.gymRepository = gymRepository;
        this.gymClassMapper = gymClassMapper;
    }

    // Los dos filtros son opcionales: si llegan a null, no filtran
    public List<GymClassResponse> findAll(Level level, Long gymId) {
        return gymClassRepository.findAll().stream()
                .filter(gymClass -> level == null || gymClass.level() == level)
                .filter(gymClass -> gymId == null || gymClass.gymId().equals(gymId))
                .map(this::toResponse)
                .toList();
    }

    public GymClassResponse findById(Long id) {
        return toResponse(getGymClass(id));
    }

    public GymClassResponse create(GymClassRequest request) {
        Gym gym = getGym(request.gymId());   // 404 si el gimnasio no existe
        checkSpots(request.spots());         // 400 si las plazas no son válidas
        GymClass saved = gymClassRepository.save(gymClassMapper.toEntity(gymClassRepository.nextId(), request));
        return gymClassMapper.toResponse(saved, gym);
    }

    // Ampliación: PUT de una clase, con las mismas comprobaciones que el alta
    public GymClassResponse replace(Long id, GymClassRequest request) {
        getGymClass(id);
        Gym gym = getGym(request.gymId());
        checkSpots(request.spots());
        GymClass saved = gymClassRepository.save(gymClassMapper.toEntity(id, request));
        return gymClassMapper.toResponse(saved, gym);
    }

    // PATCH: solo cambia las plazas, con la misma regla de 1 a 50
    public GymClassResponse changeSpots(Long id, SpotsChange change) {
        GymClass gymClass = getGymClass(id);
        checkSpots(change.spots());
        GymClass updated = new GymClass(gymClass.id(), gymClass.name(), change.spots(), gymClass.date(),
                gymClass.level(), gymClass.gymId());
        return toResponse(gymClassRepository.save(updated));
    }

    public void delete(Long id) {
        if (!gymClassRepository.deleteById(id)) {
            throw new GymClassNotFoundException(id);
        }
    }

    private void checkSpots(int spots) {
        if (spots < MIN_SPOTS || spots > MAX_SPOTS) {
            throw new InvalidSpotsException(spots);
        }
    }

    private GymClassResponse toResponse(GymClass gymClass) {
        return gymClassMapper.toResponse(gymClass, getGym(gymClass.gymId()));
    }

    private GymClass getGymClass(Long id) {
        return gymClassRepository.findById(id)
                .orElseThrow(() -> new GymClassNotFoundException(id));
    }

    private Gym getGym(Long gymId) {
        // Si en el cuerpo no viene gymId, tampoco hay gimnasio
        if (gymId == null) {
            throw new GymNotFoundException(null);
        }
        return gymRepository.findById(gymId)
                .orElseThrow(() -> new GymNotFoundException(gymId));
    }
}
