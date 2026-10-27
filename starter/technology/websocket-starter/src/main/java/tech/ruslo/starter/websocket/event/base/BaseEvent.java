package tech.ruslo.starter.websocket.event.base;

import org.springframework.web.socket.WebSocketSession;

public interface BaseEvent {
    boolean match(String message);

    void process(WebSocketSession session, String message);
}