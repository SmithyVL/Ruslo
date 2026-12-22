package tech.ruslo.channel.database.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.TestPropertySource;
import tech.ruslo.channel.database.entity.Message;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:channel-test;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE",
        "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect"
})
class MessageRepositoryIntegrationTest {
    @Autowired
    private MessageRepository messageRepository;

    private static final long CHANNEL_ID = 1L;

    @BeforeEach
    void setUp() {
        messageRepository.deleteAll();
    }

    @Nested
    class FindPageMessages {
        @Test
        void messagesExist_whenFindPage_thenReturnsCorrectRange() {
            saveMessage(CHANNEL_ID, 0L);
            saveMessage(CHANNEL_ID, 1L);
            saveMessage(CHANNEL_ID, 2L);
            saveMessage(CHANNEL_ID, 3L);
            saveMessage(CHANNEL_ID, 4L);

            var messages = messageRepository.findPageMessages(CHANNEL_ID, 1, 3);

            assertThat(messages).hasSize(3);
            assertThat(messages).extracting(Message::getPosition)
                    .containsExactly(3L, 2L, 1L);
        }

        @Test
        void noMessagesInRange_whenFindPage_thenReturnsEmpty() {
            saveMessage(CHANNEL_ID, 0L);
            saveMessage(CHANNEL_ID, 10L);

            var messages = messageRepository.findPageMessages(CHANNEL_ID, 2, 5);

            assertThat(messages).isEmpty();
        }

        @Test
        void messagesFromDifferentChannels_whenFindPage_thenReturnsOnlyTargetChannel() {
            saveMessage(CHANNEL_ID, 0L);
            saveMessage(CHANNEL_ID, 1L);
            saveMessage(999L, 0L);

            var messages = messageRepository.findPageMessages(CHANNEL_ID, 0, 1);

            assertThat(messages).hasSize(2);
            assertThat(messages).extracting(Message::getChannelId)
                    .containsOnly(CHANNEL_ID);
        }
    }

    @Nested
    class CountByChannelId {
        @Test
        void messagesExist_whenCount_thenReturnsCorrectCount() {
            saveMessage(CHANNEL_ID, 0L);
            saveMessage(CHANNEL_ID, 1L);
            saveMessage(CHANNEL_ID, 2L);

            var count = messageRepository.countByChannelId(CHANNEL_ID);

            assertThat(count).isEqualTo(3L);
        }

        @Test
        void noMessages_whenCount_thenReturnsZero() {
            var count = messageRepository.countByChannelId(CHANNEL_ID);

            assertThat(count).isZero();
        }
    }

    private void saveMessage(long channelId, long position) {
        messageRepository.save(Message.builder()
                .channelId(channelId)
                .authorId(1L)
                .type("DEFAULT")
                .content("Test message at position " + position)
                .position(position)
                .build());
    }
}