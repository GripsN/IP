package ru.ulstu.is.server;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import ru.ulstu.is.server.service.CarService;
import ru.ulstu.is.server.dto.CarRq;
import ru.ulstu.is.server.entity.BodyType;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
@Transactional
class CarServiceTests {
    @Autowired CarService service;
    private CarRq request() { return new CarRq("Ford", "Focus", "Х111ХХ73", 2017, BodyType.SEDAN); }
    @Test void create() { assertNotNull(service.create(request()).id()); }
    @Test void all() { service.create(request()); assertFalse(service.all().isEmpty()); }
    @Test void one() { var id = service.create(request()).id(); assertEquals(id, service.one(id).id()); }
    @Test void entity() { var id = service.create(request()).id(); assertEquals(id, service.entity(id).getId()); }
    @Test void update() { var id = service.create(request()).id(); assertNotNull(service.update(id, request())); }
    @Test void delete() { var id = service.create(request()).id(); service.delete(id); assertThrows(Exception.class, () -> service.one(id)); }
}
