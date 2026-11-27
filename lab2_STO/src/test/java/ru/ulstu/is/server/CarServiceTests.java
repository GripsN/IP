package ru.ulstu.is.server;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import ru.ulstu.is.server.service.CarService;
import ru.ulstu.is.server.repository.CarRepository;
import ru.ulstu.is.server.dto.CarRq;
import ru.ulstu.is.server.entity.BodyType;

class CarServiceTests {
    @Test void createUpdateDelete() {
        var cars = new CarService(new CarRepository());
        var added = cars.create(new CarRq("Ford", "Focus", "Х111ХХ73", 2017, BodyType.SEDAN));
        assertNotNull(added.id());
        assertEquals("Ford", cars.one(added.id()).brand());
        var changed = cars.update(added.id(), new CarRq("Ford", "Mondeo", "Х111ХХ73", 2018, BodyType.SEDAN));
        assertEquals("Mondeo", changed.model());
        cars.delete(added.id());
        assertTrue(cars.all().stream().noneMatch(c -> c.id().equals(added.id())));
    }
}
