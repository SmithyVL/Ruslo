package tech.ruslo.channel.controller;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.TestConstructor;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import tech.ruslo.channel.database.entity.Channel;
import tech.ruslo.channel.database.repository.ChannelRepository;
import tech.ruslo.channel.dto.ChannelDto;
import tech.ruslo.channel.service.channel.ChannelService;
import tech.ruslo.channel.service.channel.ChannelServiceImpl;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.context.TestConstructor.AutowireMode.ALL;
import static tech.ruslo.channel.dto.enumerations.ChannelTypes.TEXT;
import static tech.ruslo.channel.dto.enumerations.ChannelTypes.VOICE;

@SpringJUnitConfig(ChannelHandlerTest.Config.class)
@TestConstructor(autowireMode = ALL)
class ChannelHandlerTest {
    private static final long CHANNEL_ID = 1;
    private static final ChannelRepository CHANNEL_REPOSITORY = mock(ChannelRepository.class);

    @Autowired
    private ChannelHandler channelHandler;

    @org.springframework.context.annotation.Configuration
    static class Config {
        @org.springframework.context.annotation.Bean
        static ChannelRepository channelRepository() {
            return CHANNEL_REPOSITORY;
        }

        @org.springframework.context.annotation.Bean
        static ChannelService channelService(ChannelRepository repository) {
            return new ChannelServiceImpl(repository);
        }

        @org.springframework.context.annotation.Bean
        static ChannelHandler channelHandler(ChannelService service) {
            return new ChannelHandler(service);
        }
    }

    @Nested
    class SaveChannel {
        @Test
        void givenChannel_whenSave_returnChannel() {
            var saved = Channel.builder().id(CHANNEL_ID).type(TEXT.name()).build();
            when(CHANNEL_REPOSITORY.save(any(Channel.class))).thenReturn(saved);

            var result = channelHandler.save(new ChannelDto(null, TEXT, 1L, "general", null, null));

            assertThat(result.id()).isEqualTo(CHANNEL_ID);
        }

        @Test
        void givenChannels_whenSaveAll_returnChannels() {
            var saved = List.of(
                    Channel.builder().id(1L).type("TEXT").serverId(1L).name("a").position(0L).build(),
                    Channel.builder().id(2L).type("VOICE").serverId(1L).name("b").position(1L).build()
            );
            when(CHANNEL_REPOSITORY.saveAll(any())).thenReturn(saved);

            var result = channelHandler.save(List.of(
                    new ChannelDto(null, TEXT, 1L, "a", null, null),
                    new ChannelDto(null, VOICE, 1L, "b", null, null)
            ));

            assertThat(result).extracting(ChannelDto::id).containsExactly(1L, 2L);
            assertThat(result).extracting(ChannelDto::type).containsExactly(TEXT, VOICE);
        }
    }

    @Nested
    class DeleteChannel {
        @Test
        void givenChannelId_whenDelete_returnChannel() {
            channelHandler.delete(CHANNEL_ID);

            verify(CHANNEL_REPOSITORY).deleteById(CHANNEL_ID);
        }
    }
}