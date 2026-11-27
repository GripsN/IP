package ru.ulstu.is.server.repository;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import ru.ulstu.is.server.entity.BaseEntity;

public abstract class MapRepository<E extends BaseEntity> implements CommonRepository<E> {
    private final ConcurrentNavigableMap<Long, E> data = new ConcurrentSkipListMap<>();
    private final AtomicLong ids = new AtomicLong();
    public List<E> findAll() {
        return new ArrayList<>(data.values());
    }
    public Optional<E> findById(Long id) {
        return Optional.ofNullable(data.get(id));
    }
    public E save(E entity) {
        if (entity.getId() == null) entity.setId(ids.incrementAndGet());
        data.put(entity.getId(), entity);
        return entity;
    }
    public void delete(E entity) {
        data.remove(entity.getId());
    }
    public void deleteAll() {
        data.clear();
        ids.set(0);
    }
}
