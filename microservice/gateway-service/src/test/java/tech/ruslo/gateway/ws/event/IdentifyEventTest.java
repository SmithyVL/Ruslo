package tech.ruslo.gateway.ws.event;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.web.socket.WebSocketSession;
import tech.ruslo.server.dto.ServerClient;
import tech.ruslo.server.dto.ServerDto;
import tech.ruslo.starter.security.properties.JwtProperties;
import tech.ruslo.starter.security.service.TokenService;
import tech.ruslo.starter.websocket.storage.UserWebSocketStorage;
import tech.ruslo.user.dto.UserClient;
import tech.ruslo.user.dto.UserDto;

import java.time.Duration;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.NONE;

@ExtendWith(MockitoExtension.class)
@SpringBootTest(classes = {IdentifyEventTest.IdentifyEventConfig.class}, webEnvironment = NONE)
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:testdb",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.jpa.hibernate.ddl-auto=none",
        "spring.jpa.show-sql=false"
})
class IdentifyEventTest {
    @MockitoBean
    private UserClient userClient;

    @MockitoBean
    private ServerClient serverClient;

    @MockitoBean
    private UserWebSocketStorage wsStorage;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private IdentifyEvent identifyEvent;

    private static WebSocketSession mockSession() {
        return mock(WebSocketSession.class);
    }

    @Configuration
    static class IdentifyEventConfig {
        @Bean
        JwtProperties jwtProperties() {
            return new JwtProperties("ruslo", "test-secret-key-very-strong-32-bytes!!!", Duration.ofHours(1));
        }

        @Bean
        TokenService tokenService(JwtProperties jwtProperties) {
            return new TokenService(jwtProperties);
        }

        @Bean
        IdentifyEvent identifyEvent(
                UserWebSocketStorage wsStorage,
                TokenService tokenService,
                UserClient userClient,
                ServerClient serverClient
        ) {
            return new IdentifyEvent(wsStorage, tokenService, userClient, serverClient);
        }
    }

    @Nested
    class MatchMessage {
        @Test
        void given_identify_payload_when_matches_then_returns_true() {
            assertThat(identifyEvent.match("{\"type\":\"IDENTIFY\",\"token\":\"jwt\"}")).isTrue();
        }

        @Test
        void given_invalid_json_when_matches_then_returns_false() {
            assertThat(identifyEvent.match("{invalid json}")).isFalse();
        }
    }

    @Nested
    class ProcessEvent {
        @Test
        void given_valid_identify_when_processes_then_sends_ready() {
            var session = mockSession();
            var token = tokenService.generateToken("smithy", 42L);
            var message = "{\"type\":\"IDENTIFY\",\"token\":\"" + token + "\"}";

            when(userClient.find("smithy")).thenReturn(new UserDto(42L, "smithy", "hash", null));
            when(serverClient.findUserServers(42L)).thenReturn(List.of(
                    new ServerDto(1L, "guild", 42L, 10L)
            ));

            identifyEvent.process(session, message);

            verify(wsStorage).addSession(42L, session);
        }
    }
}
