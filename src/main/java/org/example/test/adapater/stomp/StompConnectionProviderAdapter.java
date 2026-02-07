package org.example.test.adapater.stomp;

import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.stomp.StompHeaders;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.WebSocketStompClient;

import java.util.concurrent.CompletableFuture;

@Component
@Slf4j
public class StompConnectionProviderAdapter implements StompConnectionProvider {
    private final WebSocketStompClient stompClient;
    private final String url;
    private final SessionStatusListener statusListener; // 新增

    public StompConnectionProviderAdapter(WebSocketStompClient stompClient, String url, SessionStatusListener statusListener) {
        this.stompClient = stompClient;
        this.url = url;
        this.statusListener = statusListener;
    }

    @Override
    public CompletableFuture<StompSession> connect() {
        CompletableFuture<StompSession> future = new CompletableFuture<>();

        // 使用我們剛改好的 Handler
        StompSessionHandlerAdapter handler = new StompSessionHandlerAdapter(statusListener) {
            @Override
            public void afterConnected(StompSession session, StompHeaders connectedHeaders) {
                future.complete(session);
            }
        };

        stompClient.connectAsync(url, handler);
        return future;
    }
}