package ru.ulstu.is.server;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import ru.ulstu.is.server.dto.UserRq;
import ru.ulstu.is.server.entity.UserRole;
import ru.ulstu.is.server.service.UserService;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class UserServiceTests {
    @Autowired UserService users;

    @Test
    void createUpdateDelete() {
        var created = users.create(new UserRq("test_user_unique_312", "test312@example.com"));
        assertNotNull(created.id());
        assertEquals(UserRole.CLIENT, created.role());
        assertEquals("test_user_unique_312", users.one(created.id()).username());
        var updated = users.update(created.id(), new UserRq("test_user_unique_313", "test313@example.com"));
        assertEquals("test_user_unique_313", updated.username());
        users.delete(created.id());
        assertTrue(users.all().stream().noneMatch(u -> u.id().equals(created.id())));
    }
}
