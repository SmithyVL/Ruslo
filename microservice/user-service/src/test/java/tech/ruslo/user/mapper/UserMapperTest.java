package tech.ruslo.user.mapper;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UserMapperTest {
    @Nested
    class ConvertToEntity {
        @Test
        void valid_dto_when_converts_to_entity_then_returns_entity() {
            var dto = new tech.ruslo.user.dto.UserDto(1L, "smithy", "hashed", null);

            var entity = UserMapper.toEntity(dto);

            assertThat(entity.getId()).isEqualTo(1L);
            assertThat(entity.getUsername()).isEqualTo("smithy");
            assertThat(entity.getPassword()).isEqualTo("hashed");
        }
    }

    @Nested
    class ConvertToDto {
        @Test
        void valid_entity_when_converts_to_dto_then_returns_dto() {
            var entity = tech.ruslo.user.database.entity.User.builder()
                    .id(1L)
                    .username("smithy")
                    .password("hashed")
                    .build();

            var dto = UserMapper.toDto(entity);

            assertThat(dto.id()).isEqualTo(1L);
            assertThat(dto.username()).isEqualTo("smithy");
            assertThat(dto.passwordHash()).isEqualTo("hashed");
        }
    }
}
