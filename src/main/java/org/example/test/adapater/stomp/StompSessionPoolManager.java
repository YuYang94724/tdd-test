package org.example.test.adapater.stomp;

import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.WebSocketStompClient;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

@Component
@Slf4j
public class StompSessionPoolManager implements SessionStatusListener {
    private final WebSocketStompClient stompClient;
    private final String url;

    private final int poolSize;
    private final ConcurrentLinkedQueue<StompSession> pool = new ConcurrentLinkedQueue<>();
    private final AtomicInteger currentTotalCount = new AtomicInteger(0);

    public StompSessionPoolManager(WebSocketStompClient stompClient, String url, int poolSize) {
        this.stompClient = stompClient;
        this.url = url;
        this.poolSize = poolSize; // 你可以從配置檔讀取這個值
        maintainPool(); // 啟動時先補齊池子
    }

    @Override
    public void onDisconnected(StompSession session) {
        // 1. 從池中移除
        if (pool.remove(session)) {
            // 2. 只有原本在池子裡的才扣除計數（避免重複扣除）
            currentTotalCount.decrementAndGet();
            // 3. 觸發補齊邏輯
            maintainPool();
        }
    }

    public void maintainPool() {
        while (true) {
            int current = currentTotalCount.get();
            if (current >= poolSize) break;

            if (currentTotalCount.compareAndSet(current, current + 1)) {

                stompClient.connectAsync(url, new StompSessionHandlerAdapter(this))
                        .whenComplete((session, ex) -> {
                    if (ex != null) {
                        currentTotalCount.decrementAndGet();
                        // 可選：延遲重試
                    } else {
                        pool.offer(session);
                    }
                    maintainPool();
                });
            }
        }
    }

    public int getAvailableCount() { return pool.size(); }
}
