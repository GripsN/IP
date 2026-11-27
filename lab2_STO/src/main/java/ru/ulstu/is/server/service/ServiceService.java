package ru.ulstu.is.server.service;

import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import ru.ulstu.is.server.repository.ServiceRepository;
import ru.ulstu.is.server.entity.ServiceEntity;
import ru.ulstu.is.server.dto.*;

@Service

public class ServiceService {
    private final ServiceRepository repository;
    public ServiceService(ServiceRepository repository) {
        this.repository = repository;
        if (repository.findAll().isEmpty()) {
            create(new ServiceRq("Диагностика автомобиля", "Компьютерная диагностика систем", 1500, 40));
            create(new ServiceRq("Замена масла", "Замена моторного масла и фильтра", 1200, 30));
            create(new ServiceRq("Шиномонтаж", "Снятие и установка комплекта колёс", 2200, 60));
            create(new ServiceRq("Ремонт тормозов", "Проверка и обслуживание тормозной системы", 3000, 90));
        }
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
    public ServiceRs create(ServiceRq rq) {
        ServiceEntity e = new ServiceEntity();
        fill(e, rq);
        return ServiceRs.from(repository.save(e));
    }
    public ServiceRs update(Long id, ServiceRq rq) {
        ServiceEntity e = entity(id);
        fill(e, rq);
        return ServiceRs.from(repository.save(e));
    }
    public void delete(Long id) {
        repository.delete(entity(id));
    }
}
