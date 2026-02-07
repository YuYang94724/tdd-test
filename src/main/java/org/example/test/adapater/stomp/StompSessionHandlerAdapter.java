package org.example.test.adapater.stomp;

import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaders;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.messaging.simp.stomp.StompSessionHandler;

import java.lang.reflect.Type;


@Slf4j
public class StompSessionHandlerAdapter implements StompSessionHandler {
    private final SessionStatusListener statusListener;

    public StompSessionHandlerAdapter(SessionStatusListener statusListener) {
        this.statusListener = statusListener;
    }

    @Override
    public void handleTransportError(StompSession session, Throwable exception) {
        log.error("STOMP Transport Error: {}", exception.getMessage());
        // 重要：連線中斷時通知 Manager
        statusListener.onDisconnected(session);
    }

    @Override
    public void afterConnected(StompSession session, StompHeaders connectedHeaders) {
        session.subscribe("/topic/all", this); // 訂閱一個測試用的主題
    }

    @Override
    public void handleException(StompSession session, StompCommand command, StompHeaders headers, byte[] payload, Throwable exception) {
        log.error("STOMP Exception: {}", exception.getMessage());
        // 視情況決定是否要斷開，通常 Exception 可能導致 Session 不可用
        statusListener.onDisconnected(session);
    }

    @Override
    public Type getPayloadType(StompHeaders headers) {
        return null;
    }

    @Override
    public void handleFrame(StompHeaders headers, Object payload) {

    }
}
