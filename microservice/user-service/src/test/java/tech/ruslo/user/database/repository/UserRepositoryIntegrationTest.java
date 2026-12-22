package tech.ruslo.user.database.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.TestPropertySource;
import tech.ruslo.user.database.entity.User;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:user-test;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE",
        "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect"
})
class UserRepositoryIntegrationTest {
    @Autowired
    private UserRepository userRepository;

    private User savedUser;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
        savedUser = userRepository.save(User.builder()
                .username("testuser")
                .password("hashedpassword")
                .build());
    }

    @Nested
    class FindByUsername {
        @Test
        void existingUsername_whenFindByUsername_thenReturnsUser() {
            var found = userRepository.findByUsername("testuser");

            assertThat(found).isPresent();
            assertThat(found.get().getUsername()).isEqualTo("testuser");
            assertThat(found.get().getId()).isEqualTo(savedUser.getId());
        }

        @Test
        void nonExistingUsername_whenFindByUsername_thenReturnsEmpty() {
            var found = userRepository.findByUsername("nonexistent");

            assertThat(found).isEmpty();
        }
    }

    @Nested
    class ExistsByUsername {
        @Test
        void existingUsername_whenExistsByUsername_thenReturnsTrue() {
            assertThat(userRepository.existsByUsername("testuser")).isTrue();
        }

        @Test
        void nonExistingUsername_whenExistsByUsername_thenReturnsFalse() {
            assertThat(userRepository.existsByUsername("nonexistent")).isFalse();
        }
    }

    @Nested
    class Save {
        @Test
        void newUser_whenSave_thenAssignsIdAndPersists() {
            var newUser = User.builder()
                    .username("newuser")
                    .password("newpassword")
                    .build();

            var saved = userRepository.save(newUser);

            assertThat(saved.getId()).isNotNull();
            assertThat(userRepository.findById(saved.getId())).isPresent();
        }

        @Test
        void duplicateUsername_whenSave_thenThrowsException() {
            var duplicate = User.builder()
                    .username("testuser")
                    .password("differentpassword")
                    .build();

            assertThatThrownBy(() -> userRepository.saveAndFlush(duplicate))
                    .isInstanceOf(DataIntegrityViolationException.class);
        }
    }
}