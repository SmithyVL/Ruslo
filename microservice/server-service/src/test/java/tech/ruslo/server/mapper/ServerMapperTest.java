package tech.ruslo.server.mapper;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ServerMapperTest {
    @Nested
    class ConvertToEntity {
        @Test
        void valid_dto_when_converts_to_entity_then_returns_entity() {
            var dto = new tech.ruslo.server.dto.ServerDto(1L, "guild", 42L, 10L);

            var entity = ServerMapper.toEntity(dto);

            assertThat(entity.getId()).isEqualTo(1L);
            assertThat(entity.getOwnerId()).isEqualTo(42L);
            assertThat(entity.getName()).isEqualTo("guild");
            assertThat(entity.getDefaultRoleId()).isEqualTo(10L);
        }

        @Test
        void zero_default_role_id_when_converts_to_entity_then_returns_null() {
            var dto = new tech.ruslo.server.dto.ServerDto(null, "new guild", 1L, 0L);

            var entity = ServerMapper.toEntity(dto);

            assertThat(entity.getDefaultRoleId()).isNull();
        }
    }

    @Nested
    class ConvertToDto {
        @Test
        void valid_entity_when_converts_to_dto_then_returns_dto() {
            var entity = tech.ruslo.server.database.entity.Server.builder()
                    .id(1L)
                    .name("guild")
                    .ownerId(42L)
                    .defaultRoleId(10L)
                    .build();

            var dto = ServerMapper.toDto(entity);

            assertThat(dto.id()).isEqualTo(1L);
            assertThat(dto.name()).isEqualTo("guild");
            assertThat(dto.ownerId()).isEqualTo(42L);
            assertThat(dto.defaultRoleId()).isEqualTo(10L);
        }

        @Test
        void null_default_role_id_when_converts_to_dto_then_returns_zero() {
            var entity = tech.ruslo.server.database.entity.Server.builder()
                    .id(1L)
                    .name("guild")
                    .ownerId(42L)
                    .defaultRoleId(null)
                    .build();

            var dto = ServerMapper.toDto(entity);

            assertThat(dto.defaultRoleId()).isEqualTo(0L);
        }
    }
}
