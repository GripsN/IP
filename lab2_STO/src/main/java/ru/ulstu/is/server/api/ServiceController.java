package ru.ulstu.is.server.api;

import java.util.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import ru.ulstu.is.server.service.ServiceService;
import ru.ulstu.is.server.service.BookingService;
import org.springframework.web.server.ResponseStatusException;
import ru.ulstu.is.server.dto.*;

@RestController
@RequestMapping("/api/1.0/services") public class ServiceController {
    private final ServiceService service;
    private final BookingService bookings;
    public ServiceController(ServiceService service, BookingService bookings) {
        this.service = service;
        this.bookings = bookings;
    }
    @GetMapping
    public List<ServiceRs> all() {
        return service.all();
    }
    @GetMapping("/{id}") public ServiceRs one(@PathVariable Long id) {
        return service.one(id);
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) public ServiceRs create(@Valid @RequestBody ServiceRq rq) {
        return service.create(rq);
    }
    @PutMapping("/{id}") public ServiceRs update(@PathVariable Long id, @Valid @RequestBody ServiceRq rq) {
        return service.update(id, rq);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) {
        if (bookings.usesService(id)) throw new ResponseStatusException(HttpStatus.CONFLICT, "Услуга используется в записи");
        service.delete(id);
    }
}
