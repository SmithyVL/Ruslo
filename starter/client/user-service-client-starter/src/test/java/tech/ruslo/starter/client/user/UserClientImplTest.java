package tech.ruslo.starter.client.user;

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
import tech.ruslo.test.util.WireMockUtils;
import tech.ruslo.user.dto.UserClient;
import tech.ruslo.user.dto.UserDto;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.context.TestConstructor.AutowireMode.ALL;

@SpringBootTest(classes = UserClientImplTest.UserRestClientTestConfig.class)
@EnableWireMock
@TestConstructor(autowireMode = ALL)
@RequiredArgsConstructor
class UserClientImplTest {
    private static final String USERS_PATH = "/users";

    private final UserClient userClient;

    @Configuration
    static class UserRestClientTestConfig {
        @Value("${wiremock.server.baseUrl}")
        private String wireMockUrl;

        @Bean
        RestClient userRestClient() {
            return RestClient.create(wireMockUrl);
        }

        @Bean
        UserClient userClient(RestClient userRestClient) {
            return new UserClientImpl(userRestClient);
        }
    }

    @Nested
    class save {
        @Test
        void valid_user_when_posts_then_sends_to_users_path() {
            stubFor(WireMockUtils.success(post(urlPathEqualTo(USERS_PATH)),
                    "{\"id\":7,\"username\":\"smithy\",\"password\":\"hash\"}"));

            var saved = userClient.save(new UserDto(null, "smithy", "hash", null));

            assertThat(saved.id()).isEqualTo(7L);
            assertThat(saved.username()).isEqualTo("smithy");
            verify(postRequestedFor(urlPathEqualTo(USERS_PATH)));
        }
    }

    @Nested
    class find {
        @Test
        void valid_username_when_gets_then_returns_user() {
            stubFor(WireMockUtils.success(get(urlPathEqualTo(USERS_PATH)),
                    "{\"id\":1,\"username\":\"smithy\",\"password\":\"hash\"}"));

            var found = userClient.find("smithy");

            assertThat(found.username()).isEqualTo("smithy");
            verify(getRequestedFor(urlPathEqualTo(USERS_PATH))
                    .withQueryParam("username", com.github.tomakehurst.wiremock.client.WireMock.equalTo("smithy")));
        }
    }
}
