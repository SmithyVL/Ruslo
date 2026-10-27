package tech.ruslo.channel.mapper;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import tech.ruslo.channel.database.entity.Message;
import tech.ruslo.channel.dto.message.MessageDto;
import tech.ruslo.channel.dto.message.enumerations.MessageTypes;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

class MessageMapperTest {
    @Nested
    class ConvertToEntity {
        @Test
        void valid_dto_when_converts_to_entity_then_returns_entity() {
            var now = Instant.now();
            var dto = new MessageDto(1L, 5L, 10L, MessageTypes.DEFAULT, "hello", now, null);

            var entity = MessageMapper.toEntity(dto);

            assertThat(entity.getId()).isEqualTo(1L);
            assertThat(entity.getChannelId()).isEqualTo(5L);
            assertThat(entity.getAuthorId()).isEqualTo(10L);
            assertThat(entity.getType()).isEqualTo("DEFAULT");
            assertThat(entity.getContent()).isEqualTo("hello");
            assertThat(entity.getCreatedDate()).isEqualTo(now);
        }
    }

    @Nested
    class ConvertToDto {
        @Test
        void valid_entity_when_converts_to_dto_then_returns_dto() {
            var now = Instant.now();
            var entity = Message.builder()
                    .id(1L)
                    .channelId(5L)
                    .authorId(10L)
                    .type("DEFAULT")
                    .content("hello")
                    .createdDate(now)
                    .build();

            var dto = MessageMapper.toDto(entity);

            assertThat(dto.id()).isEqualTo(1L);
            assertThat(dto.channelId()).isEqualTo(5L);
            assertThat(dto.authorId()).isEqualTo(10L);
            assertThat(dto.type()).isEqualTo(MessageTypes.DEFAULT);
            assertThat(dto.content()).isEqualTo("hello");
            assertThat(dto.createdDate()).isEqualTo(now);
        }
    }
}
