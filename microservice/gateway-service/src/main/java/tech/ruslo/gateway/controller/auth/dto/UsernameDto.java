package tech.ruslo.gateway.controller.auth.dto;

import jakarta.validation.constraints.NotBlank;

public record UsernameDto(@NotBlank String username) {
}