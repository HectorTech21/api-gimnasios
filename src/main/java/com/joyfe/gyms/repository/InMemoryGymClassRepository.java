package com.joyfe.gyms.repository;

import com.joyfe.gyms.model.GymClass;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryGymClassRepository implements GymClassRepository {

    private final Map<Long, GymClass> classes = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public GymClass save(GymClass gymClass) {
        classes.put(gymClass.id(), gymClass);
        return gymClass;
    }

    @Override
    public Optional<GymClass> findById(Long id) {
        return Optional.ofNullable(classes.get(id));
    }

    @Override
    public List<GymClass> findAll() {
        return classes.values().stream()
                .sorted(Comparator.comparing(GymClass::id))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return classes.remove(id) != null;
    }

    @Override
    public int count() {
        return classes.size();
    }

    @Override
    public List<GymClass> findByGymId(Long gymId) {
        return findAll().stream()
                .filter(gymClass -> gymClass.gymId().equals(gymId))
                .toList();
    }
}
