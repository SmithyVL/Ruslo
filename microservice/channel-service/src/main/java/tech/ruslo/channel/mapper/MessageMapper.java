package tech.ruslo.channel.mapper;

import tech.ruslo.channel.database.entity.Message;
import tech.ruslo.channel.dto.message.MessageDto;

import static tech.ruslo.channel.dto.message.enumerations.MessageTypes.valueOf;

public final class MessageMapper {
    private MessageMapper() {
    }

    public static Message toEntity(MessageDto dto) {
        return Message.builder()
                .id(dto.id())
                .channelId(dto.channelId())
                .authorId(dto.authorId())
                .type(dto.type().name())
                .content(dto.content())
                .createdDate(dto.createdDate())
                .updatedDate(dto.updatedDate())
                .build();
    }

    public static MessageDto toDto(Message entity) {
        return new MessageDto(
                entity.getId(),
                entity.getChannelId(),
                entity.getAuthorId(),
                valueOf(entity.getType()),
                entity.getContent(),
                entity.getCreatedDate(),
                entity.getUpdatedDate()
        );
    }
}