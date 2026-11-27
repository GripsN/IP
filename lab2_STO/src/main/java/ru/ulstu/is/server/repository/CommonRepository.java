package ru.ulstu.is.server.repository;

import java.util.*;
import ru.ulstu.is.server.entity.BaseEntity;

public interface CommonRepository<E extends BaseEntity> {
    List<E> findAll();
    Optional<E> findById(Long id);
    E save(E entity);
    void delete(E entity);
    void deleteAll();
}
