package tech.ruslo.channel.database.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.TestPropertySource;
import tech.ruslo.channel.database.entity.Channel;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:channel-test;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE",
        "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect"
})
class ChannelRepositoryIntegrationTest {
    @Autowired
    private ChannelRepository channelRepository;

    private static final long SERVER_ID = 1L;

    @BeforeEach
    void setUp() {
        channelRepository.deleteAll();
    }

    @Nested
    class CountByServerIdAndParentIdIsNull {
        @Test
        void topLevelChannelsExist_whenCount_thenReturnsCorrectCount() {
            channelRepository.save(Channel.builder()
                    .type("TEXT")
                    .serverId(SERVER_ID)
                    .name("general")
                    .position(0L)
                    .parentId(null)
                    .build());
            channelRepository.save(Channel.builder()
                    .type("TEXT")
                    .serverId(SERVER_ID)
                    .name("random")
                    .position(1L)
                    .parentId(null)
                    .build());

            var count = channelRepository.countByServerIdAndParentIdIsNull(SERVER_ID);

            assertThat(count).isEqualTo(2L);
        }

        @Test
        void noTopLevelChannels_whenCount_thenReturnsZero() {
            var count = channelRepository.countByServerIdAndParentIdIsNull(SERVER_ID);

            assertThat(count).isZero();
        }
    }

    @Nested
    class CountByServerIdAndParentIdIsNotNull {
        @Test
        void subChannelsExist_whenCount_thenReturnsCorrectCount() {
            var parent = channelRepository.save(Channel.builder()
                    .type("TEXT")
                    .serverId(SERVER_ID)
                    .name("parent")
                    .position(0L)
                    .parentId(null)
                    .build());

            channelRepository.save(Channel.builder()
                    .type("TEXT")
                    .serverId(SERVER_ID)
                    .name("child1")
                    .position(1L)
                    .parentId(parent.getId())
                    .build());
            channelRepository.save(Channel.builder()
                    .type("TEXT")
                    .serverId(SERVER_ID)
                    .name("child2")
                    .position(2L)
                    .parentId(parent.getId())
                    .build());

            var count = channelRepository.countByServerIdAndParentIdIsNotNull(SERVER_ID);

            assertThat(count).isEqualTo(2L);
        }

        @Test
        void noSubChannels_whenCount_thenReturnsZero() {
            var count = channelRepository.countByServerIdAndParentIdIsNotNull(SERVER_ID);

            assertThat(count).isZero();
        }
    }
}