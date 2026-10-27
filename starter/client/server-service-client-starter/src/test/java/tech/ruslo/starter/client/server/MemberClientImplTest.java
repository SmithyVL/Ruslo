package tech.ruslo.starter.client.server;

import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.test.context.TestConstructor;
import org.springframework.web.client.RestClient;
import org.wiremock.spring.EnableWireMock;
import tech.ruslo.server.dto.member.MemberClient;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.springframework.http.HttpStatus.OK;
import static org.springframework.test.context.TestConstructor.AutowireMode.ALL;

@SpringBootTest(classes = MemberClientImplTest.MemberRestClientTestConfig.class)
@EnableWireMock
@TestConstructor(autowireMode = ALL)
@RequiredArgsConstructor
class MemberClientImplTest {
    private static final String MEMBERS_PATH = "/servers/3/members/7";

    private final MemberClient memberClient;

    @Test
    void valid_path_when_deletes_then_sends_to_members_path() {
        stubFor(delete(urlPathEqualTo(MEMBERS_PATH))
                .willReturn(aResponse().withStatus(OK.value())));

        memberClient.delete(7L, 3L);

        verify(deleteRequestedFor(urlPathEqualTo(MEMBERS_PATH)));
    }

    @Configuration
    static class MemberRestClientTestConfig {
        @Value("${wiremock.server.baseUrl}")
        private String wireMockUrl;

        @Bean
        RestClient serverRestClient() {
            return RestClient.create(wireMockUrl);
        }

        @Bean
        MemberClient memberClient(RestClient serverRestClient) {
            return new MemberClientImpl(serverRestClient);
        }
    }
}