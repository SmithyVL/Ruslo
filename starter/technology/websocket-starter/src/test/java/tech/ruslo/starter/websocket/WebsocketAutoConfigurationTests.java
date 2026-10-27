package tech.ruslo.starter.websocket;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = WebsocketAutoConfiguration.class)
class WebsocketAutoConfigurationTests {
    @Test
    void contextLoads() {
        assertThat(WebsocketAutoConfiguration.class).isNotNull();
    }
}