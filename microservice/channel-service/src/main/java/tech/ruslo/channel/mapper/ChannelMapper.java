package tech.ruslo.channel.mapper;

import lombok.RequiredArgsConstructor;
import tech.ruslo.channel.database.entity.Channel;
import tech.ruslo.channel.dto.ChannelDto;

import static lombok.AccessLevel.PRIVATE;
import static tech.ruslo.channel.dto.enumerations.ChannelTypes.valueOf;

@RequiredArgsConstructor(access = PRIVATE)
public final class ChannelMapper {
    private static final long DEFAULT_POSITION = 0;

    public static Channel toEntity(ChannelDto dto) {
        return Channel.builder()
                .id(dto.id())
                .type(dto.type().name())
                .serverId(dto.serverId())
                .name(dto.name())
                .position(dto.position() != null ? dto.position() : DEFAULT_POSITION)
                .parentId(dto.parentId())
                .build();
    }

    public static ChannelDto toDto(Channel entity) {
        return new ChannelDto(
                entity.getId(),
                valueOf(entity.getType()),
                entity.getServerId(),
                entity.getName(),
                entity.getParentId(),
                entity.getPosition()
        );
    }
}