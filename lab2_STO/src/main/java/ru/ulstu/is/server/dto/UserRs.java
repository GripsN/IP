package ru.ulstu.is.server.dto;

import ru.ulstu.is.server.entity.UserEntity;
import ru.ulstu.is.server.entity.UserRole;

public record UserRs(Long id, String username, String email, UserRole role) {
    public static UserRs from(UserEntity entity) {
        return new UserRs(entity.getId(), entity.getUsername(), entity.getEmail(), entity.getRole());
    }
}
