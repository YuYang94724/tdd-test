package org.example.test.adapater.stomp;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.web.socket.messaging.WebSocketStompClient;

import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StompSessionPoolManagerTest {

    @Mock
    private WebSocketStompClient stompClient;

    private String url = "ws://localhost:8080/websocket-endpoint";

    @Test
    void should_reconnect_when_session_disconnected() {
        // Arrange
        StompSession mockSession = mock(StompSession.class);
        when(stompClient.connectAsync(eq(url), any())).thenReturn(CompletableFuture.completedFuture(mockSession));

        StompSessionPoolManager manager = new StompSessionPoolManager(stompClient, url, 1);
        manager.maintainPool(); // 初始建立 1 個連線
        assertEquals(1, manager.getAvailableCount());

        // Act: 模擬斷線回報
        manager.onDisconnected(mockSession);

        // Assert
        // 驗證 provider.connect() 總共被呼叫了 2 次 (第一次 + 斷線後重連)
        verify(stompClient, times(2)).connectAsync(eq(url), any());
        assertEquals(1, manager.getAvailableCount());
    }
}