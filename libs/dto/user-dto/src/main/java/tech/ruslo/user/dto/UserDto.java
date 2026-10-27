package tech.ruslo.user.dto;

import java.time.Instant;

public record UserDto(Long id, String username, String passwordHash, Instant createdDate) {
}