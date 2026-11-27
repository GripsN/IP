package ru.ulstu.is.server;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import ru.ulstu.is.server.service.ServiceService;
import ru.ulstu.is.server.repository.ServiceRepository;
import ru.ulstu.is.server.dto.ServiceRq;

class ServiceServiceTests {
    @Test void createUpdateDelete() {
        var service = new ServiceService(new ServiceRepository());
        var added = service.create(new ServiceRq("Тестовая услуга", "Тест", 100, 20));
        assertNotNull(added.id());
        assertEquals("Тестовая услуга", service.one(added.id()).name());
        var changed = service.update(added.id(), new ServiceRq("Новая услуга", "Тест", 200, 30));
        assertEquals(200, changed.price());
        service.delete(added.id());
        assertTrue(service.all().stream().noneMatch(s -> s.id().equals(added.id())));
    }
}
