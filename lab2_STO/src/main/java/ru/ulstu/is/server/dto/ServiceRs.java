package ru.ulstu.is.server.dto;

import ru.ulstu.is.server.entity.ServiceEntity;

public record ServiceRs(Long id, String name, String description, Integer price, Integer durationMinutes) {
    public static ServiceRs from(ServiceEntity e) {
        return new ServiceRs(e.getId(), e.getName(), e.getDescription(), e.getPrice(), e.getDurationMinutes());
    }
}
