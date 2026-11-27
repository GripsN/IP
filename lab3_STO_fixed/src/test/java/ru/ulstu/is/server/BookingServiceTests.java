package ru.ulstu.is.server;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import ru.ulstu.is.server.service.*;
import ru.ulstu.is.server.dto.*;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
@Transactional
class BookingServiceTests {
    @Autowired BookingService bookings;
    @Autowired CarService cars;
    @Autowired ServiceService services;
    private BookingRq request() {
        var car = cars.create(new CarRq("Audi", "A4", "Т111ТТ73", 2017, ru.ulstu.is.server.entity.BodyType.SEDAN));
        var service = services.create(new ServiceRq("Осмотр", "Тест", 1000, 20));
        return new BookingRq("Тест", "+79990000000", car.id(), service.id(), "2026-11-15T12:00", "Новая");
    }
    @Test void create() { assertNotNull(bookings.create(request()).id()); }
    @Test void all() { bookings.create(request()); assertFalse(bookings.all().isEmpty()); }
    @Test void one() { var id = bookings.create(request()).id(); assertEquals(id, bookings.one(id).id()); }
    @Test void update() { var rq = request(); var id = bookings.create(rq).id(); assertEquals(id, bookings.update(id, rq).id()); }
    @Test void delete() { var id = bookings.create(request()).id(); bookings.delete(id); assertThrows(Exception.class, () -> bookings.one(id)); }
    @Test void usesCar() { var rq = request(); bookings.create(rq); assertTrue(bookings.usesCar(rq.carId())); }
    @Test void usesService() { var rq = request(); bookings.create(rq); assertTrue(bookings.usesService(rq.serviceId())); }
}
