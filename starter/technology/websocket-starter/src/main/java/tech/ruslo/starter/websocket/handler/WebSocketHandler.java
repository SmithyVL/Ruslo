package tech.ruslo.starter.websocket.handler;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import tech.ruslo.starter.websocket.event.base.BaseEvent;
import tech.ruslo.starter.websocket.storage.UserWebSocketStorage;

import java.util.Set;

@Component
public class WebSocketHandler extends TextWebSocketHandler {
    private final UserWebSocketStorage wsStorage;
    private final Set<BaseEvent> events;

    public WebSocketHandler(
            UserWebSocketStorage wsStorage,
            Set<BaseEvent> events
    ) {
        this.wsStorage = wsStorage;
        this.events = events;
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) {
        var payload = message.getPayload();
        events.stream()
                .filter(event -> event.match(payload))
                .forEach(event -> event.process(session, payload));
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, org.springframework.web.socket.CloseStatus status) {
        wsStorage.removeSession(session);
    }
}