package org.example.test.adapater.stomp;

import org.springframework.messaging.simp.stomp.StompSession;

import java.util.concurrent.CompletableFuture;

public interface StompConnectionProvider {
    // 這裡回傳 CompletableFuture，讓 Manager 可以用非阻塞的方式處理結果
    CompletableFuture<StompSession> connect();
}
