package com.joyfe.gyms.repository;

import com.joyfe.gyms.model.Gym;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

// Un único objeto al que llegan peticiones de muchos hilos a la vez:
// ConcurrentHashMap y AtomicLong son seguros con varios hilos; "count() + 1" no.
@Repository
public class InMemoryGymRepository implements GymRepository {

    private final Map<Long, Gym> gyms = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();   // incrementa y lee en un solo paso
    }

    @Override
    public Gym save(Gym gym) {
        gyms.put(gym.id(), gym);
        return gym;
    }

    @Override
    public Optional<Gym> findById(Long id) {
        return Optional.ofNullable(gyms.get(id));
    }

    // ConcurrentHashMap no guarda el orden: ordenamos por id para dar siempre el mismo
    @Override
    public List<Gym> findAll() {
        return gyms.values().stream()
                .sorted(Comparator.comparing(Gym::id))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return gyms.remove(id) != null;
    }

    @Override
    public int count() {
        return gyms.size();
    }
}
