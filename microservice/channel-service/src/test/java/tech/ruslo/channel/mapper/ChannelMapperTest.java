package tech.ruslo.channel.mapper;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import tech.ruslo.channel.database.entity.Channel;
import tech.ruslo.channel.dto.ChannelDto;
import tech.ruslo.channel.dto.enumerations.ChannelTypes;

import static org.assertj.core.api.Assertions.assertThat;

class ChannelMapperTest {
    @Nested
    class ConvertToEntity {
        @Test
        void valid_dto_when_converts_to_entity_then_returns_entity() {
            var dto = new ChannelDto(1L, ChannelTypes.TEXT, 5L, "general", null, 10L);

            var entity = ChannelMapper.toEntity(dto);

            assertThat(entity.getId()).isEqualTo(1L);
            assertThat(entity.getType()).isEqualTo("TEXT");
            assertThat(entity.getServerId()).isEqualTo(5L);
            assertThat(entity.getName()).isEqualTo("general");
            assertThat(entity.getPosition()).isEqualTo(10L);
            assertThat(entity.getParentId()).isNull();
        }

        @Test
        void null_position_when_converts_then_defaults_to_zero() {
            var dto = new ChannelDto(null, ChannelTypes.VOICE, 1L, "lobby", null, null);

            var entity = ChannelMapper.toEntity(dto);

            assertThat(entity.getPosition()).isEqualTo(0L);
        }

        @Test
        void voice_dto_when_converts_to_entity_then_returns_voice_type() {
            var dto = new ChannelDto(null, ChannelTypes.VOICE, 1L, "lobby", null, null);

            var entity = ChannelMapper.toEntity(dto);

            assertThat(entity.getType()).isEqualTo("VOICE");
        }

        @Test
        void category_dto_when_converts_to_entity_then_returns_category_type() {
            var dto = new ChannelDto(null, ChannelTypes.CATEGORY, 1L, "General", null, null);

            var entity = ChannelMapper.toEntity(dto);

            assertThat(entity.getType()).isEqualTo("CATEGORY");
        }
    }

    @Nested
    class ConvertToDto {
        @Test
        void valid_entity_when_converts_to_dto_then_returns_dto() {
            var entity = Channel.builder()
                    .id(1L)
                    .type("TEXT")
                    .serverId(5L)
                    .name("general")
                    .parentId(null)
                    .position(10L)
                    .build();

            var dto = ChannelMapper.toDto(entity);

            assertThat(dto.id()).isEqualTo(1L);
            assertThat(dto.type()).isEqualTo(ChannelTypes.TEXT);
            assertThat(dto.serverId()).isEqualTo(5L);
            assertThat(dto.name()).isEqualTo("general");
            assertThat(dto.position()).isEqualTo(10L);
            assertThat(dto.parentId()).isNull();
        }

        @Test
        void voice_entity_when_converts_to_dto_then_returns_voice_type() {
            var entity = Channel.builder().id(1L).type("VOICE").serverId(1L).name("lobby").build();

            var dto = ChannelMapper.toDto(entity);

            assertThat(dto.type()).isEqualTo(ChannelTypes.VOICE);
        }
    }
}
