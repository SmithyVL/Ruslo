package tech.ruslo.starter.client.server;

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
import tech.ruslo.server.dto.ServerClient;
import tech.ruslo.server.dto.ServerDto;
import tech.ruslo.test.util.WireMockUtils;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.context.TestConstructor.AutowireMode.ALL;

@SpringBootTest(classes = ServerClientImplTest.ServerRestClientTestConfig.class)
@EnableWireMock
@TestConstructor(autowireMode = ALL)
@RequiredArgsConstructor
class ServerClientImplTest {
    private static final String SERVERS_PATH = "/servers";

    private final ServerClient serverClient;

    @Configuration
    static class ServerRestClientTestConfig {
        @Value("${wiremock.server.baseUrl}")
        private String wireMockUrl;

        @Bean
        RestClient serverRestClient() {
            return RestClient.create(wireMockUrl);
        }

        @Bean
        ServerClient serverClient(RestClient serverRestClient) {
            return new ServerClientImpl(serverRestClient);
        }
    }

    @Nested
    class save {
        @Test
        void valid_server_when_posts_then_sends_to_servers_path() {
            stubFor(WireMockUtils.success(post(urlPathEqualTo(SERVERS_PATH)),
                    "{\"id\":1,\"name\":\"guild\",\"ownerId\":42,\"defaultRoleId\":10}"));

            var saved = serverClient.save(new ServerDto(null, "guild", 42L, 0L));

            assertThat(saved.id()).isEqualTo(1L);
            assertThat(saved.defaultRoleId()).isEqualTo(10L);
            verify(postRequestedFor(urlPathEqualTo(SERVERS_PATH)));
        }
    }

    @Nested
    class findUserServers {
        @Test
        void valid_user_id_when_gets_then_returns_servers() {
            stubFor(WireMockUtils.success(get(urlPathEqualTo(SERVERS_PATH)),
                    "[{\"id\":1,\"name\":\"a\",\"ownerId\":42,\"defaultRoleId\":10}," +
                            "{\"id\":2,\"name\":\"b\",\"ownerId\":42,\"defaultRoleId\":11}]"));

            var found = serverClient.findUserServers(42L);

            assertThat(found).extracting(ServerDto::id).containsExactly(1L, 2L);
            verify(getRequestedFor(urlPathEqualTo(SERVERS_PATH))
                    .withQueryParam("userId", com.github.tomakehurst.wiremock.client.WireMock.equalTo("42")));
        }
    }
}
