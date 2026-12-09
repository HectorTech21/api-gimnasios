package com.joyfe.gyms.service;

import com.joyfe.gyms.dto.CapacityChange;
import com.joyfe.gyms.dto.GymClassResponse;
import com.joyfe.gyms.dto.GymRequest;
import com.joyfe.gyms.dto.GymResponse;
import com.joyfe.gyms.dto.GymStatsResponse;
import com.joyfe.gyms.dto.Open24hChange;
import com.joyfe.gyms.exception.GymAlreadyExistsException;
import com.joyfe.gyms.exception.GymHasClassesException;
import com.joyfe.gyms.exception.GymNotFoundException;
import com.joyfe.gyms.exception.InvalidCapacityException;
import com.joyfe.gyms.mapper.GymClassMapper;
import com.joyfe.gyms.mapper.GymMapper;
import com.joyfe.gyms.model.Gym;
import com.joyfe.gyms.model.GymClass;
import com.joyfe.gyms.model.Level;
import com.joyfe.gyms.repository.GymClassRepository;
import com.joyfe.gyms.repository.GymRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

// Las reglas de los gimnasios. Recibe y devuelve DTOs; por dentro trabaja con Gym.
// No sabe nada de HTTP: ni ResponseEntity, ni códigos de estado, ni URIs.
@Service
public class GymService {

    private final GymRepository gymRepository;
    private final GymClassRepository gymClassRepository;
    private final GymMapper gymMapper;
    private final GymClassMapper gymClassMapper;

    public GymService(GymRepository gymRepository, GymClassRepository gymClassRepository,
                      GymMapper gymMapper, GymClassMapper gymClassMapper) {
        this.gymRepository = gymRepository;
        this.gymClassRepository = gymClassRepository;
        this.gymMapper = gymMapper;
        this.gymClassMapper = gymClassMapper;
    }

    public List<GymResponse> findAll() {
        return gymRepository.findAll().stream()
                .map(gymMapper::toResponse)
                .toList();
    }

    public GymResponse findById(Long id) {
        return gymMapper.toResponse(getGym(id));
    }

    public List<GymClassResponse> classesOf(Long id) {
        Gym gym = getGym(id);   // si no existe, 404
        return gymClassRepository.findByGymId(id).stream()
                .map(gymClass -> gymClassMapper.toResponse(gymClass, gym))
                .toList();
    }

    public GymResponse create(GymRequest request) {
        checkNameIsFree(request.name(), null);
        Gym saved = gymRepository.save(gymMapper.toEntity(gymRepository.nextId(), request));
        return gymMapper.toResponse(saved);
    }

    // PUT: reemplaza todos los datos, manteniendo el id de la ruta
    public GymResponse replace(Long id, GymRequest request) {
        getGym(id);   // comprueba que existe
        checkNameIsFree(request.name(), id);
        Gym saved = gymRepository.save(gymMapper.toEntity(id, request));
        return gymMapper.toResponse(saved);
    }

    // PATCH: solo cambia el aforo, el resto de datos se mantiene
    public GymResponse changeCapacity(Long id, CapacityChange change) {
        Gym gym = getGym(id);
        if (change.capacity() <= 0) {
            throw new InvalidCapacityException(change.capacity());
        }
        Gym updated = new Gym(gym.id(), gym.name(), change.capacity(), gym.type(), gym.open24h());
        return gymMapper.toResponse(gymRepository.save(updated));
    }

    // PATCH: solo cambia si abre 24 horas
    public GymResponse changeOpen24h(Long id, Open24hChange change) {
        Gym gym = getGym(id);
        Gym updated = new Gym(gym.id(), gym.name(), gym.capacity(), gym.type(), change.open24h());
        return gymMapper.toResponse(gymRepository.save(updated));
    }

    public void delete(Long id) {
        getGym(id);
        int classes = gymClassRepository.findByGymId(id).size();
        if (classes > 0) {
            throw new GymHasClassesException(id, classes);
        }
        gymRepository.deleteById(id);
    }

    // Ampliación: resumen del gimnasio calculado con Streams
    public GymStatsResponse stats(Long id) {
        Gym gym = getGym(id);
        List<GymClass> classes = gymClassRepository.findByGymId(id);

        // TreeMap para que los niveles salgan siempre en el mismo orden
        Map<Level, Long> classesByLevel = classes.stream()
                .collect(Collectors.groupingBy(GymClass::level, TreeMap::new, Collectors.counting()));

        int totalSpots = classes.stream()
                .mapToInt(GymClass::spots)
                .sum();

        return gymMapper.toStats(gym, classes.size(), classesByLevel, totalSpots);
    }

    // El nombre no se puede repetir. Al modificar, el propio gimnasio (id) no cuenta.
    private void checkNameIsFree(String name, Long id) {
        boolean taken = gymRepository.findAll().stream()
                .anyMatch(gym -> gym.name().equalsIgnoreCase(name) && !gym.id().equals(id));
        if (taken) {
            throw new GymAlreadyExistsException(name);
        }
    }

    private Gym getGym(Long id) {
        return gymRepository.findById(id)
                .orElseThrow(() -> new GymNotFoundException(id));
    }
}
