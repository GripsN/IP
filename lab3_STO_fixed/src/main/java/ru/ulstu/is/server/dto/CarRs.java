package ru.ulstu.is.server.dto;

import ru.ulstu.is.server.entity.CarEntity;
import ru.ulstu.is.server.entity.BodyType;

public record CarRs(Long id, String brand, String model, String plateNumber, Integer year, BodyType bodyType) {
    public static CarRs from(CarEntity e) {
        return new CarRs(e.getId(), e.getBrand(), e.getModel(), e.getPlateNumber(), e.getYear(), e.getBodyType());
    }
}
