package ru.ulstu.is.server.dto;

import jakarta.validation.constraints.*;

public record ServiceRq(@NotBlank String name, String description, @NotNull @Min(0) Integer price, @NotNull @Min(1) Integer durationMinutes) {
}
