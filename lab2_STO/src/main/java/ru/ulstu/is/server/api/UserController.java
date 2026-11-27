package ru.ulstu.is.server.api;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.ulstu.is.server.dto.UserRq;
import ru.ulstu.is.server.dto.UserRs;
import ru.ulstu.is.server.service.UserService;

@RestController
@RequestMapping("/api/1.0/users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<UserRs> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public UserRs one(@PathVariable Long id) {
        return service.one(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserRs create(@Valid @RequestBody UserRq request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public UserRs update(@PathVariable Long id, @Valid @RequestBody UserRq request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
