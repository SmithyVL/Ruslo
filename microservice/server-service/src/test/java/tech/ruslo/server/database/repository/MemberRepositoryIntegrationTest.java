package tech.ruslo.server.database.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.TestPropertySource;
import tech.ruslo.server.database.entity.Member;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:server-test;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE",
        "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect"
})
class MemberRepositoryIntegrationTest {
    @Autowired
    private MemberRepository memberRepository;

    private static final long USER_ID = 42L;
    private static final long SERVER_ID_1 = 1L;
    private static final long SERVER_ID_2 = 2L;

    @BeforeEach
    void setUp() {
        memberRepository.deleteAll();
    }

    @Nested
    class FindAllByUserId {
        @Test
        void userInMultipleServers_whenFindAll_thenReturnsAllMemberships() {
            memberRepository.save(Member.builder()
                    .serverId(SERVER_ID_1)
                    .userId(USER_ID)
                    .build());
            memberRepository.save(Member.builder()
                    .serverId(SERVER_ID_2)
                    .userId(USER_ID)
                    .build());

            var members = memberRepository.findAllByUserId(USER_ID);

            assertThat(members).hasSize(2);
            assertThat(members).extracting(Member::getServerId)
                    .containsExactlyInAnyOrder(SERVER_ID_1, SERVER_ID_2);
        }

        @Test
        void userNotInAnyServer_whenFindAll_thenReturnsEmpty() {
            var members = memberRepository.findAllByUserId(USER_ID);

            assertThat(members).isEmpty();
        }
    }

    @Nested
    class DeleteByUserIdAndServerId {
        @Test
        void membershipExists_whenDelete_thenRemovesMembership() {
            var member = memberRepository.save(Member.builder()
                    .serverId(SERVER_ID_1)
                    .userId(USER_ID)
                    .build());

            memberRepository.deleteByUserIdAndServerId(USER_ID, SERVER_ID_1);

            assertThat(memberRepository.findById(member.getId())).isEmpty();
        }

        @Test
        void membershipNotExists_whenDelete_thenDoesNothing() {
            memberRepository.deleteByUserIdAndServerId(USER_ID, SERVER_ID_1);

            assertThat(memberRepository.findAllByUserId(USER_ID)).isEmpty();
        }

        @Test
        void multipleMemberships_whenDeleteOne_thenKeepsOthers() {
            memberRepository.save(Member.builder()
                    .serverId(SERVER_ID_1)
                    .userId(USER_ID)
                    .build());
            memberRepository.save(Member.builder()
                    .serverId(SERVER_ID_2)
                    .userId(USER_ID)
                    .build());

            memberRepository.deleteByUserIdAndServerId(USER_ID, SERVER_ID_1);

            var remaining = memberRepository.findAllByUserId(USER_ID);
            assertThat(remaining).hasSize(1);
            assertThat(remaining.get(0).getServerId()).isEqualTo(SERVER_ID_2);
        }
    }
}