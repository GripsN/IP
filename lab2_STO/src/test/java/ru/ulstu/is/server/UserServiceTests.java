package ru.ulstu.is.server;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import ru.ulstu.is.server.dto.UserRq;
import ru.ulstu.is.server.entity.UserRole;
import ru.ulstu.is.server.repository.UserRepository;
import ru.ulstu.is.server.service.UserService;

class UserServiceTests {
    @Test
    void createUpdateDelete() {
        UserService users = new UserService(new UserRepository());
        var created = users.create(new UserRq("ivan", "ivan@example.com"));
        assertNotNull(created.id());
        assertEquals(UserRole.CLIENT, created.role());
        assertEquals("ivan", users.one(created.id()).username());
        var updated = users.update(created.id(), new UserRq("ivan2", "ivan2@example.com"));
        assertEquals("ivan2", updated.username());
        users.delete(created.id());
        assertTrue(users.all().isEmpty());
    }
}
