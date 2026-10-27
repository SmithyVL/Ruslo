package tech.ruslo.starter.client.channel;

import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.test.context.TestConstructor;
import org.springframework.web.client.RestClient;
import org.wiremock.spring.EnableWireMock;
import tech.ruslo.channel.dto.ChannelClient;
import tech.ruslo.channel.dto.ChannelDto;
import tech.ruslo.channel.dto.enumerations.ChannelTypes;
import tech.ruslo.test.util.WireMockUtils;

import java.util.List;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.http.HttpStatus.OK;
import static org.springframework.test.context.TestConstructor.AutowireMode.ALL;

@SpringBootTest(classes = ChannelClientImplTest.ChannelRestClientTestConfig.class)
@EnableWireMock
@TestConstructor(autowireMode = ALL)
@RequiredArgsConstructor
class ChannelClientImplTest {
    private static final String CHANNELS_PATH = "/channels";

    private final ChannelClient channelClient;

    @Configuration
    static class ChannelRestClientTestConfig {
        @Value("${wiremock.server.baseUrl}")
        private String wireMockUrl;

        @Bean
        RestClient channelRestClient() {
            return RestClient.create(wireMockUrl);
        }

        @Bean
        ChannelClient channelClient(RestClient channelRestClient) {
            return new ChannelClientImpl(channelRestClient);
        }
    }

    @Nested
    class save {
        @Test
        void valid_channel_when_posts_then_sends_to_channels_path() {
            stubFor(WireMockUtils.success(post(urlPathEqualTo(CHANNELS_PATH)),
                    "{\"id\":3,\"type\":\"TEXT\",\"serverId\":1,\"name\":\"general\",\"position\":2}"));

            var saved = channelClient.save(new ChannelDto(null, ChannelTypes.TEXT, 1L, "general", null, null));

            assertThat(saved.id()).isEqualTo(3L);
            assertThat(saved.name()).isEqualTo("general");
            verify(postRequestedFor(urlPathEqualTo(CHANNELS_PATH)));
        }

        @Test
        void valid_batch_when_posts_then_sends_to_batch_path() {
            stubFor(WireMockUtils.success(post(urlPathEqualTo(CHANNELS_PATH + "/batch")),
                    "[{\"id\":1,\"type\":\"TEXT\",\"serverId\":1,\"name\":\"a\",\"position\":0}," +
                            "{\"id\":2,\"type\":\"VOICE\",\"serverId\":1,\"name\":\"b\",\"position\":1}]"));

            var saved = channelClient.save(List.of(
                    new ChannelDto(null, ChannelTypes.TEXT, 1L, "a", null, null),
                    new ChannelDto(null, ChannelTypes.VOICE, 1L, "b", null, null)
            ));

            assertThat(saved).extracting(ChannelDto::id).containsExactly(1L, 2L);
            verify(postRequestedFor(urlPathEqualTo(CHANNELS_PATH + "/batch")));
        }
    }

    @Nested
    class delete {
        @Test
        void valid_path_when_deletes_then_sends_to_channels_path() {
            stubFor(delete(urlPathEqualTo(CHANNELS_PATH + "/5"))
                    .willReturn(aResponse().withStatus(OK.value())));

            channelClient.delete(5L);

            verify(deleteRequestedFor(urlPathEqualTo(CHANNELS_PATH + "/5")));
        }
    }
}
