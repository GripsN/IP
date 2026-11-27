//Spring самостоятельно внедряет зависимости через конструктор.
//Аннотация Transactional обеспечивает выполнение операций в рамках транзакции.
package ru.ulstu.is.server.service;

import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import ru.ulstu.is.server.repository.BookingRepository;
import ru.ulstu.is.server.entity.BookingEntity;
import ru.ulstu.is.server.dto.*;

@Service
@Transactional(readOnly = true)

public class BookingService {
    private final BookingRepository repository;
    private final ServiceService services;
    private final CarService cars;
    public BookingService(BookingRepository repository, ServiceService services, CarService cars) {
        this.repository = repository;
        this.services = services;
        this.cars = cars;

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
    @Transactional
    public BookingRs create(BookingRq rq) {
        BookingEntity e = new BookingEntity();
        fill(e, rq);
        return BookingRs.from(repository.save(e));
    }
    @Transactional
    public BookingRs update(Long id, BookingRq rq) {
        BookingEntity e = entity(id);
        fill(e, rq);
        return BookingRs.from(repository.save(e));
    }
    @Transactional
    public void delete(Long id) {
        repository.delete(entity(id));
    }
    public boolean usesCar(Long id) {
        return repository.existsByCarId(id);
    }
    public boolean usesService(Long id) {
        return repository.existsByServiceId(id);
    }
}
