package ru.ulstu.is.server.dto;

import jakarta.validation.constraints.*;

public record BookingRq(@NotBlank String customerName, @NotBlank String phone, @NotNull @Min(1) Long carId, @NotNull @Min(1) Long serviceId, @NotBlank String date, String status) {
}
