package ru.ulstu.is.server.service;

import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import ru.ulstu.is.server.repository.BookingRepository;
import ru.ulstu.is.server.entity.BookingEntity;
import ru.ulstu.is.server.dto.*;

@Service

public class BookingService {
    private final BookingRepository repository;
    private final ServiceService services;
    private final CarService cars;
    public BookingService(BookingRepository repository, ServiceService services, CarService cars) {
        this.repository = repository;
        this.services = services;
        this.cars = cars;
        if (repository.findAll().isEmpty()) {
            create(new BookingRq("Иван Иванов", "+79991234567", 1L, 1L, "2026-11-05T10:00", "Новая"));
            create(new BookingRq("Пётр Петров", "+79997654321", 2L, 2L, "2026-11-06T12:30", "Подтверждена"));
            create(new BookingRq("Алексей Сидоров", "+79995554433", 3L, 3L, "2026-11-07T15:00", "В работе"));
        }
    }
    public List<BookingRs> all() {
        return repository.findAll().stream().map(BookingRs::from).toList();
    }
    private BookingEntity entity(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Запись не найдена"));
    }
    public BookingRs one(Long id) {
        return BookingRs.from(entity(id));
    }
    private void fill(BookingEntity e, BookingRq rq) {
        var car = cars.entity(rq.carId());
        var service = services.entity(rq.serviceId());
        e.setCustomerName(rq.customerName());
        e.setPhone(rq.phone());
        e.setCar(car);
        e.setService(service);
        e.setDate(rq.date());
        e.setStatus(rq.status() == null || rq.status().isBlank() ? "Новая": rq.status());
    }
    public BookingRs create(BookingRq rq) {
        BookingEntity e = new BookingEntity();
        fill(e, rq);
        return BookingRs.from(repository.save(e));
    }
    public BookingRs update(Long id, BookingRq rq) {
        BookingEntity e = entity(id);
        fill(e, rq);
        return BookingRs.from(repository.save(e));
    }
    public void delete(Long id) {
        repository.delete(entity(id));
    }
    public boolean usesCar(Long id) {
        return repository.findAll().stream().anyMatch(b -> b.getCar().getId().equals(id));
    }
    public boolean usesService(Long id) {
        return repository.findAll().stream().anyMatch(b -> b.getService().getId().equals(id));
    }
}
