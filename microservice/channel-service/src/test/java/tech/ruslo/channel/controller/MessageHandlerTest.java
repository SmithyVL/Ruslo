package tech.ruslo.channel.controller;

import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.test.context.TestConstructor;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import tech.ruslo.channel.database.entity.Message;
import tech.ruslo.channel.database.repository.MessageRepository;
import tech.ruslo.channel.dto.message.MessageDto;
import tech.ruslo.channel.dto.message.MessagesFindParams;
import tech.ruslo.channel.dto.message.enumerations.MessageTypes;
import tech.ruslo.channel.service.message.MessageServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.context.TestConstructor.AutowireMode.ALL;

@SpringJUnitConfig(classes = {MessageHandler.class, MessageServiceImpl.class})
@RequiredArgsConstructor
@TestConstructor(autowireMode = ALL)
class MessageHandlerTest {
    private static final Long MESSAGE_ID = 1L;
    private static final long CHANNEL_ID = 4L;
    private static final long AUTHOR_ID = 9L;
    private static final String CONTENT = "hello";
    private static final long POSITION = 3L;
    private static final long SECOND_MESSAGE_ID = 2L;
    private static final String SECOND_CONTENT = "two";
    private static final String FIRST_CONTENT = "one";
    private static final long DELETED_MESSAGE_ID = 8L;
    private static final long PAGE_LIMIT = 10L;
    private static final long ANCHOR_MESSAGE_ID = 2L;

    private final MessageHandler messageHandler;

    @MockitoBean
    private final MessageRepository messageRepository;

    @Nested
    class SaveMessage {
        @Test
        void valid_message_when_saves_then_maps_to_dto() {
            when(messageRepository.countByChannelId(CHANNEL_ID)).thenReturn(POSITION);
            var saved = Message.builder()
                    .id(MESSAGE_ID)
                    .channelId(CHANNEL_ID)
                    .authorId(AUTHOR_ID)
                    .type("DEFAULT")
                    .content(CONTENT)
                    .position(POSITION)
                    .build();
            when(messageRepository.save(any(Message.class))).thenReturn(saved);

            var result = messageHandler.save(new MessageDto(
                    null, CHANNEL_ID, AUTHOR_ID, MessageTypes.DEFAULT, CONTENT, null, null));

            assertThat(result.id()).isEqualTo(MESSAGE_ID);
            assertThat(result.channelId()).isEqualTo(CHANNEL_ID);
            assertThat(result.type()).isEqualTo(MessageTypes.DEFAULT);
        }
    }

    @Nested
    class FindMessages {
        @Test
        void valid_params_when_finds_then_returns_mapped_page() {
            var anchorMsg = Message.builder()
                    .id(ANCHOR_MESSAGE_ID)
                    .channelId(CHANNEL_ID)
                    .authorId(AUTHOR_ID)
                    .type("DEFAULT")
                    .content("anchor")
                    .position(5L)
                    .build();
            when(messageRepository.findById(ANCHOR_MESSAGE_ID)).thenReturn(Optional.of(anchorMsg));

            var page = List.of(
                    Message.builder().id(SECOND_MESSAGE_ID).channelId(CHANNEL_ID).authorId(AUTHOR_ID).type("DEFAULT").content(SECOND_CONTENT).build(),
                    Message.builder().id(MESSAGE_ID).channelId(CHANNEL_ID).authorId(AUTHOR_ID).type("DEFAULT").content(FIRST_CONTENT).build()
            );
            when(messageRepository.findPageMessages(anyLong(), anyLong(), anyLong())).thenReturn(page);

            var params = new MessagesFindParams(CHANNEL_ID, ANCHOR_MESSAGE_ID, null, null, (int) PAGE_LIMIT);
            var result = messageHandler.find(params);

            assertThat(result).extracting(MessageDto::id).containsExactly(SECOND_MESSAGE_ID, MESSAGE_ID);
            assertThat(result).extracting(MessageDto::content).containsExactly(SECOND_CONTENT, FIRST_CONTENT);
        }
    }

    @Nested
    class DeleteMessage {
        @Test
        void valid_id_when_deletes_then_removes_message() {
            messageHandler.delete(DELETED_MESSAGE_ID);

            verify(messageRepository).deleteById(DELETED_MESSAGE_ID);
        }
    }
}
