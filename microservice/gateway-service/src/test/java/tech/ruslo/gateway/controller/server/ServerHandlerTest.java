package tech.ruslo.gateway.controller.server;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.test.context.TestConstructor;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import tech.ruslo.server.dto.ServerClient;
import tech.ruslo.server.dto.ServerDto;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.context.TestConstructor.AutowireMode.ALL;

@SpringJUnitConfig(ServerHandlerTest.Config.class)
@TestConstructor(autowireMode = ALL)
class ServerHandlerTest {
    @MockitoBean
    private ServerClient serverClient;

    @Autowired
    private ServerHandler handler;

    @Configuration
    static class Config {
        @Bean
        static ServerHandler serverHandler(ServerClient serverClient) {
            return new ServerHandler(serverClient);
        }
    }

    @Nested
    class SaveServer {
        @Test
        void given_valid_server_when_saves_then_delegates_to_client() {
            var dto = new ServerDto(null, "guild", 42L, 0L);
            when(serverClient.save(dto))
                    .thenReturn(new ServerDto(1L, "guild", 42L, 10L));

            var saved = handler.saveServer(dto);

            assertThat(saved.id()).isEqualTo(1L);
            assertThat(saved.defaultRoleId()).isEqualTo(10L);
            verify(serverClient).save(dto);
        }
    }

    @Nested
    class FindUserServers {
        @Test
        void given_user_id_when_finds_then_delegates_to_client() {
            var servers = List.of(new ServerDto(1L, "guild", 42L, 10L));
            when(serverClient.findUserServers(anyLong())).thenReturn(servers);

            var result = handler.findUserServers(42L);

            assertThat(result).hasSize(1);
            assertThat(result.get(0).id()).isEqualTo(1L);
            verify(serverClient).findUserServers(42L);
        }
    }
}