package tech.ruslo.starter.websocket.handler;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import tech.ruslo.starter.websocket.event.base.BaseEvent;
import tech.ruslo.starter.websocket.storage.UserWebSocketStorage;

import java.util.Set;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class WebSocketHandlerTest {
    private final UserWebSocketStorage wsStorage = mock(UserWebSocketStorage.class);
    private final BaseEvent mockEvent = mock(BaseEvent.class);

    private final WebSocketHandler handler = new WebSocketHandler(wsStorage, Set.of(mockEvent));

    @Nested
    class HandleTextMessage {
        @Test
        void matching_event_when_handles_message_then_delegates() {
            var session = mock(WebSocketSession.class);
            var message = new TextMessage("{\"type\":\"IDENTIFY\"}");
            when(mockEvent.match("{\"type\":\"IDENTIFY\"}")).thenReturn(true);

            handler.handleTextMessage(session, message);

            verify(mockEvent).process(session, "{\"type\":\"IDENTIFY\"}");
        }

        @Test
        void non_matching_event_when_handles_message_then_skips() {
            var session = mock(WebSocketSession.class);
            var message = new TextMessage("{\"type\":\"OTHER\"}");
            when(mockEvent.match("{\"type\":\"OTHER\"}")).thenReturn(false);

            handler.handleTextMessage(session, message);

            verify(mockEvent, never()).process(any(), any());
        }
    }

    @Nested
    class AfterConnectionClosed {
        @Test
        void closed_connection_when_after_connection_closed_then_removes_session() {
            var session = mock(WebSocketSession.class);
            var status = new org.springframework.web.socket.CloseStatus(1000);

            handler.afterConnectionClosed(session, status);

            verify(wsStorage).removeSession(session);
        }
    }
}
