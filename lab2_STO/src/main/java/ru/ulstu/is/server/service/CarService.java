package ru.ulstu.is.server.service;

import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import ru.ulstu.is.server.repository.CarRepository;
import ru.ulstu.is.server.entity.CarEntity;
import ru.ulstu.is.server.entity.BodyType;
import ru.ulstu.is.server.dto.*;

@Service

public class CarService {
    private final CarRepository repository;
    public CarService(CarRepository repository) {
        this.repository = repository;
        if (repository.findAll().isEmpty()) {
            create(new CarRq("Toyota", "Camry", "А123ВС73", 2018, BodyType.SEDAN));
            create(new CarRq("Kia", "Rio", "В456ОР73", 2020, BodyType.SEDAN));
            create(new CarRq("Hyundai", "Solaris", "Е789КТ73", 2019, BodyType.SEDAN));
        }
    }
    public List<CarRs> all() {
        return repository.findAll().stream().map(CarRs::from).toList();
    }
    public CarEntity entity(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Автомобиль не найден"));
    }
    public CarRs one(Long id) {
        return CarRs.from(entity(id));
    }
    private void fill(CarEntity e, CarRq rq) {
        e.setBrand(rq.brand());
        e.setModel(rq.model());
        e.setPlateNumber(rq.plateNumber());
        e.setYear(rq.year());
        e.setBodyType(rq.bodyType());
    }
    public CarRs create(CarRq rq) {
        CarEntity e = new CarEntity();
        fill(e, rq);
        return CarRs.from(repository.save(e));
    }
    public CarRs update(Long id, CarRq rq) {
        CarEntity e = entity(id);
        fill(e, rq);
        return CarRs.from(repository.save(e));
    }
    public void delete(Long id) {
        repository.delete(entity(id));
    }
}
