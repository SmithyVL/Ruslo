package tech.ruslo.user.controller;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.test.context.TestConstructor;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import tech.ruslo.core.exceptions.DuplicateException;
import tech.ruslo.core.exceptions.NotFoundException;
import tech.ruslo.user.database.entity.User;
import tech.ruslo.user.database.repository.UserRepository;
import tech.ruslo.user.dto.UserDto;
import tech.ruslo.user.service.UserService;
import tech.ruslo.user.service.UserServiceImpl;

import java.time.Instant;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@SpringJUnitConfig(UserHandlerTest.Config.class)
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
class UserHandlerTest {
    private static final UserRepository REPOSITORY = mock(UserRepository.class);

    @Autowired
    private UserHandler handler;

    @Configuration
    static class Config {
        @Bean
        static UserRepository repository() {
            return REPOSITORY;
        }

        @Bean
        static UserService userService(UserRepository repository) {
            return new UserServiceImpl(repository);
        }

        @Bean
        static UserHandler handler(UserService userService) {
            return new UserHandler(userService);
        }
    }

    @Nested
    class SaveUser {
        @Test
        void valid_user_when_saves_then_returns_dto_with_id() {
            var saved = User.builder()
                    .id(7L)
                    .username("smithy")
                    .password("hash")
                    .createdDate(Instant.parse("2026-01-01T00:00:00Z"))
                    .build();
            when(REPOSITORY.save(any(User.class))).thenReturn(saved);
            when(REPOSITORY.existsByUsername(any())).thenReturn(false);

            var result = handler.save(new UserDto(null, "smithy", "hash", null));

            assertThat(result.id()).isEqualTo(7L);
            assertThat(result.username()).isEqualTo("smithy");
            assertThat(result.createdDate()).isEqualTo(saved.getCreatedDate());
            verify(REPOSITORY).save(any(User.class));
        }

        @Test
        void duplicate_username_when_saves_then_propagates_duplicate() {
            when(REPOSITORY.existsByUsername(any())).thenReturn(true);

            assertThatThrownBy(() -> handler.save(new UserDto(null, "smithy", "hash", null)))
                    .isInstanceOf(DuplicateException.class);
        }
    }

    @Nested
    class FindUser {
        @Test
        void valid_username_when_finds_then_returns_dto() {
            var found = User.builder().id(1L).username("smithy").password("hash").build();
            when(REPOSITORY.findByUsername("smithy")).thenReturn(Optional.of(found));

            var result = handler.find("smithy");

            assertThat(result.id()).isEqualTo(1L);
            assertThat(result.username()).isEqualTo("smithy");
        }

        @Test
        void valid_id_when_finds_then_returns_dto() {
            var found = User.builder().id(2L).username("other").password("hash").build();
            when(REPOSITORY.findById(2L)).thenReturn(Optional.of(found));

            var result = handler.find(2L);

            assertThat(result.id()).isEqualTo(2L);
        }

        @Test
        void missing_user_when_finds_then_propagates_not_found() {
            when(REPOSITORY.findById(999L)).thenReturn(Optional.empty());

            assertThatThrownBy(() -> handler.find(999L))
                    .isInstanceOf(NotFoundException.class);
        }
    }
}
