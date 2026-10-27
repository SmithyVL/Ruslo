package tech.ruslo.server.dto;

public record ServerDto(Long id, String name, long ownerId, long defaultRoleId) {
}