package ru.ulstu.is.server.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRq(@NotBlank String username, @NotBlank @Email String email) {
}
