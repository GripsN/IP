package ru.ulstu.is.server.service;

import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import ru.ulstu.is.server.repository.ServiceRepository;
import ru.ulstu.is.server.entity.ServiceEntity;
import ru.ulstu.is.server.dto.*;

@Service
@Transactional(readOnly = true)

public class ServiceService {
    private final ServiceRepository repository;
    public ServiceService(ServiceRepository repository) {
        this.repository = repository;

    }
    public List<ServiceRs> all() {
        return repository.findAll().stream().map(ServiceRs::from).toList();
    }
    public ServiceEntity entity(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Услуга не найдена"));
    }
    public ServiceRs one(Long id) {
        return ServiceRs.from(entity(id));
    }
    private void fill(ServiceEntity e, ServiceRq rq) {
        e.setName(rq.name());
        e.setDescription(rq.description());
        e.setPrice(rq.price());
        e.setDurationMinutes(rq.durationMinutes());
    }
    @Transactional
    public ServiceRs create(ServiceRq rq) {
        ServiceEntity e = new ServiceEntity();
        fill(e, rq);
        return ServiceRs.from(repository.save(e));
    }
    @Transactional
    public ServiceRs update(Long id, ServiceRq rq) {
        ServiceEntity e = entity(id);
        fill(e, rq);
        return ServiceRs.from(repository.save(e));
    }
    @Transactional
    public void delete(Long id) {
        if (repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Не найдено")).getBookings().size() > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Нельзя удалить: имеются записи на ремонт");
        }
        repository.delete(entity(id));
    }
}
