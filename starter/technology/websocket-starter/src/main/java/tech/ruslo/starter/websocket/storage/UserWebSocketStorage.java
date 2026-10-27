package tech.ruslo.starter.websocket.storage;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import tech.ruslo.starter.websocket.event.WsSendMessage;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class UserWebSocketStorage {
    private static final JsonMapper OBJECT_MAPPER = new JsonMapper();
    private final Map<WebSocketSession, Long> sessions = new ConcurrentHashMap<>();

    public void addSession(Long userId, WebSocketSession session) {
        sessions.put(session, userId);
    }

    public void removeSession(WebSocketSession session) {
        sessions.remove(session);
    }

    public void sendMessage(String type, Object data) {
        for (var session : sessions.keySet()) {
            try {
                sendMessage(session, new WsSendMessage(type, data));
            } catch (Exception e) {
                removeSession(session);
            }
        }
    }

    public void sendMessage(WebSocketSession session, Object message) {
        try {
            session.sendMessage(new TextMessage(OBJECT_MAPPER.writeValueAsString(message)));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}