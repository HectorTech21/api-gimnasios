package com.joyfe.gyms.repository;

import java.util.List;
import java.util.Optional;

// Operaciones comunes a todos los repositorios. findById devuelve un Optional que puede estar vacío.
public interface Repository<T, ID> {

    T save(T item);

    Optional<T> findById(ID id);

    List<T> findAll();

    boolean deleteById(ID id);

    int count();
}
