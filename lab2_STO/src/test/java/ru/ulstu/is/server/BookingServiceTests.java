package ru.ulstu.is.server;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import ru.ulstu.is.server.service.*;
import ru.ulstu.is.server.repository.*;
import ru.ulstu.is.server.dto.BookingRq;

class BookingServiceTests {
    @Test void createUpdateDelete() {
        var services = new ServiceService(new ServiceRepository());
        var cars = new CarService(new CarRepository());
        var bookings = new BookingService(new BookingRepository(), services, cars);
        var added = bookings.create(new BookingRq("Тестовый клиент", "+79990000000", 1L, 1L, "2026-11-15T12:00", "Новая"));
        assertEquals(1L, added.serviceId());
        assertEquals(1L, added.carId());
        assertEquals("Новая", bookings.one(added.id()).status());
        var changed = bookings.update(added.id(), new BookingRq("Тестовый клиент", "+79990000000", 2L, 1L, "2026-11-15T12:00", "Завершена"));
        assertEquals("Завершена", changed.status());
        assertEquals(2L, changed.carId());
        bookings.delete(added.id());
        assertTrue(bookings.all().stream().noneMatch(b -> b.id().equals(added.id())));
    }
}
