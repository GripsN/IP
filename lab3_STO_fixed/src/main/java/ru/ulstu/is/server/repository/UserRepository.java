package ru.ulstu.is.server.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.ulstu.is.server.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    boolean existsByUsernameIgnoreCase(String username);
    boolean existsByEmailIgnoreCase(String email);
}
