package ru.ulstu.is.server.api;

import java.util.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.server.ResponseStatusException;
import ru.ulstu.is.server.service.*;
import ru.ulstu.is.server.dto.*;

@RestController
@RequestMapping("/api/1.0/cars") public class CarController {
    private final CarService service;
    private final BookingService bookings;
    public CarController(CarService service, BookingService bookings) {
        this.service = service;
        this.bookings = bookings;
    }
    @GetMapping
    public List<CarRs> all() {
        return service.all();
    }
    @GetMapping("/{id}") public CarRs one(@PathVariable Long id) {
        return service.one(id);
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) public CarRs create(@Valid @RequestBody CarRq rq) {
        return service.create(rq);
    }
    @PutMapping("/{id}") public CarRs update(@PathVariable Long id, @Valid @RequestBody CarRq rq) {
        return service.update(id, rq);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) {
        if (bookings.usesCar(id)) throw new ResponseStatusException(HttpStatus.CONFLICT, "Автомобиль используется в записи");
        service.delete(id);
    }
}
