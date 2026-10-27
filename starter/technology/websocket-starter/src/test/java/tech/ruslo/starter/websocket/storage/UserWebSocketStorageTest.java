package tech.ruslo.starter.websocket.storage;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.web.socket.WebSocketSession;

import static org.mockito.Mockito.*;

class UserWebSocketStorageTest {
    private final UserWebSocketStorage storage = new UserWebSocketStorage();

    @Nested
    class SendMessage {
        @Test
        void valid_message_when_sends_then_sends_to_all_sessions() throws Exception {
            var session1 = mock(WebSocketSession.class);
            var session2 = mock(WebSocketSession.class);
            doNothing().when(session1).sendMessage(org.mockito.ArgumentMatchers.any());
            doNothing().when(session2).sendMessage(org.mockito.ArgumentMatchers.any());
            storage.addSession(1L, session1);
            storage.addSession(2L, session2);

            storage.sendMessage("IDENTIFY", new Object());

            verify(session1).sendMessage(org.mockito.ArgumentMatchers.any());
            verify(session2).sendMessage(org.mockito.ArgumentMatchers.any());
        }
    }
}
