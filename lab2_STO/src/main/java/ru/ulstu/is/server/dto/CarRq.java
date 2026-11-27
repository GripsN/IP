package ru.ulstu.is.server.dto;

import jakarta.validation.constraints.*;
import ru.ulstu.is.server.entity.BodyType;

public record CarRq(
        @NotBlank String brand,
        @NotBlank String model,
        @NotBlank String plateNumber,
        @NotNull @Min(1900) @Max(2100) Integer year,
        @NotNull BodyType bodyType
) {
}
