package tech.ruslo.server.mapper;

import tech.ruslo.server.database.entity.Server;
import tech.ruslo.server.dto.ServerDto;

public final class ServerMapper {
    private static final long UNSET_ROLE_ID = 0L;

    private ServerMapper() {
    }

    public static Server toEntity(ServerDto dto) {
        return Server.builder()
                .id(dto.id())
                .ownerId(dto.ownerId())
                .name(dto.name())
                .defaultRoleId(dto.defaultRoleId() == UNSET_ROLE_ID ? null : dto.defaultRoleId())
                .build();
    }

    public static ServerDto toDto(Server entity) {
        return new ServerDto(
                entity.getId(),
                entity.getName(),
                entity.getOwnerId(),
                entity.getDefaultRoleId() == null ? UNSET_ROLE_ID : entity.getDefaultRoleId()
        );
    }
}