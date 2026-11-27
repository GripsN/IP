package ru.ulstu.is.server.api;

import java.util.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import ru.ulstu.is.server.service.BookingService;
import ru.ulstu.is.server.dto.*;

@RestController
@RequestMapping("/api/1.0/bookings") public class BookingController {
    private final BookingService service;
    public BookingController(BookingService service) {
        this.service = service;
    }
    @GetMapping
    public List<BookingRs> all() {
        return service.all();
    }
    @GetMapping("/{id}") public BookingRs one(@PathVariable Long id) {
        return service.one(id);
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) public BookingRs create(@Valid @RequestBody BookingRq rq) {
        return service.create(rq);
    }
    @PutMapping("/{id}") public BookingRs update(@PathVariable Long id, @Valid @RequestBody BookingRq rq) {
        return service.update(id, rq);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
