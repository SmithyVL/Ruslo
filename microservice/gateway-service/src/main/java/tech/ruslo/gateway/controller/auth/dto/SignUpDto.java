package tech.ruslo.gateway.controller.auth.dto;

import jakarta.validation.constraints.NotBlank;

public record SignUpDto(
        @NotBlank String username,
        @NotBlank String password
) {
}