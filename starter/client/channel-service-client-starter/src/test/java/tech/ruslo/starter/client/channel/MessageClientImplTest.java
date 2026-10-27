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
import tech.ruslo.channel.dto.message.MessageClient;
import tech.ruslo.channel.dto.message.MessageDto;
import tech.ruslo.channel.dto.message.MessagesFindParams;
import tech.ruslo.channel.dto.message.enumerations.MessageTypes;
import tech.ruslo.test.util.WireMockUtils;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.http.HttpStatus.OK;
import static org.springframework.test.context.TestConstructor.AutowireMode.ALL;

@SpringBootTest(classes = MessageClientImplTest.MessageRestClientTestConfig.class)
@EnableWireMock
@TestConstructor(autowireMode = ALL)
@RequiredArgsConstructor
class MessageClientImplTest {
    private static final String MESSAGES_PATH = "/messages";
    private static final Long MESSAGE_ID = 1L;
    private static final long CHANNEL_ID = 4L;
    private static final long AUTHOR_ID = 9L;
    private static final String DEFAULT_TYPE = "DEFAULT";
    private static final String CONTENT = "hello";
    private static final String SECOND_CONTENT = "two";
    private static final String FIRST_CONTENT = "one";
    private static final long SECOND_MESSAGE_ID = 2L;
    private static final long BEFORE_MESSAGE_ID = 7L;
    private static final long DELETED_MESSAGE_ID = 8L;
    private static final int PAGE_LIMIT = 10;

    private final MessageClient messageClient;

    @Configuration
    static class MessageRestClientTestConfig {
        @Value("${wiremock.server.baseUrl}")
        private String wireMockUrl;

        @Bean
        RestClient channelRestClient() {
            return RestClient.create(wireMockUrl);
        }

        @Bean
        MessageClient messageClient(RestClient channelRestClient) {
            return new MessageClientImpl(channelRestClient);
        }
    }

    @Nested
    class save {
        @Test
        void valid_message_when_posts_then_sends_to_messages_path() {
            stubFor(WireMockUtils.success(post(urlPathEqualTo(MESSAGES_PATH)),
                    "{\"id\":" + MESSAGE_ID + ",\"channelId\":" + CHANNEL_ID + ",\"authorId\":" + AUTHOR_ID +
                            ",\"type\":\"" + DEFAULT_TYPE + "\",\"content\":\"" + CONTENT + "\"}"));

            var saved = messageClient.save(new MessageDto(
                    null, CHANNEL_ID, AUTHOR_ID, MessageTypes.DEFAULT, CONTENT, null, null));

            assertThat(saved.id()).isEqualTo(MESSAGE_ID);
            assertThat(saved.content()).isEqualTo(CONTENT);
            verify(postRequestedFor(urlPathEqualTo(MESSAGES_PATH)));
        }
    }

    @Nested
    class find {
        @Test
        void valid_params_when_gets_then_returns_messages() {
            stubFor(WireMockUtils.success(get(urlPathEqualTo(MESSAGES_PATH)),
                    "[{\"id\":" + SECOND_MESSAGE_ID + ",\"channelId\":" + CHANNEL_ID
                            + ",\"authorId\":" + AUTHOR_ID
                            + ",\"type\":\"" + DEFAULT_TYPE + "\",\"content\":\"" + SECOND_CONTENT + "\"},"
                            + "{\"id\":" + MESSAGE_ID + ",\"channelId\":" + CHANNEL_ID
                            + ",\"authorId\":" + AUTHOR_ID
                            + ",\"type\":\"" + DEFAULT_TYPE + "\",\"content\":\"" + FIRST_CONTENT + "\"}]"));

            var params = new MessagesFindParams(CHANNEL_ID, null, BEFORE_MESSAGE_ID, null, PAGE_LIMIT);
            var found = messageClient.find(params);

            assertThat(found).extracting(MessageDto::id).containsExactly(SECOND_MESSAGE_ID, MESSAGE_ID);
            verify(getRequestedFor(urlPathEqualTo(MESSAGES_PATH))
                    .withQueryParam("channelId", equalTo(String.valueOf(CHANNEL_ID)))
                    .withQueryParam("before", equalTo(String.valueOf(BEFORE_MESSAGE_ID)))
                    .withQueryParam("limit", equalTo(String.valueOf(PAGE_LIMIT))));
        }
    }

    @Nested
    class delete {
        @Test
        void valid_path_when_deletes_then_sends_to_messages_path() {
            stubFor(delete(urlPathEqualTo(MESSAGES_PATH + "/" + DELETED_MESSAGE_ID))
                    .willReturn(aResponse().withStatus(OK.value())));

            messageClient.delete(DELETED_MESSAGE_ID);

            verify(deleteRequestedFor(urlPathEqualTo(MESSAGES_PATH + "/" + DELETED_MESSAGE_ID)));
        }
    }
}
