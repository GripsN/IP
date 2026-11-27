package ru.ulstu.is.server.dto;

import ru.ulstu.is.server.entity.BodyType;
import ru.ulstu.is.server.entity.CarEntity;

public record CarRs(Long id, String brand, String model, String plateNumber, Integer year, BodyType bodyType) {
    public static CarRs from(CarEntity entity) {
        return new CarRs(entity.getId(), entity.getBrand(), entity.getModel(),
                entity.getPlateNumber(), entity.getYear(), entity.getBodyType());
    }
}
