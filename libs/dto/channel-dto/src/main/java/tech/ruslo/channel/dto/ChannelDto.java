package tech.ruslo.channel.dto;

import tech.ruslo.channel.dto.enumerations.ChannelTypes;

public record ChannelDto(
        Long id,
        ChannelTypes type,
        long serverId,
        String name,
        Long parentId,
        Long position
) {
}