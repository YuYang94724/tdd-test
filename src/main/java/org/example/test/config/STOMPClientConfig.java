package org.example.test.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.converter.StringMessageConverter;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.messaging.WebSocketStompClient;

@Configuration
public class STOMPClientConfig {

    @Bean
    public String url(@Value("${websocket.url}") String url) {
        return url;
    }

    @Bean
    public int poolSize(@Value("${websocket.pool-size:2}") int poolSize) {
        return poolSize;
    }


    @Bean
    public WebSocketStompClient stompClient(){
// 1. 選擇底層連線方式
        // 如果 Server 沒有使用 .withSockJS()，直接用 StandardWebSocketClient
        StandardWebSocketClient webSocketClient = new StandardWebSocketClient();

//        // 2. 如果 Server 有使用 SockJS，則需要包裝成 SockJsClient
//        List<Transport> transports = new ArrayList<>();
//        transports.add(new WebSocketTransport(webSocketClient));
//        // 你可以加入 RestTemplate 作為 HTTP Fallback (當 WebSocket 被防火牆擋住時)
//        SockJsClient sockJsClient = new SockJsClient(transports);

        // 3. 建立 STOMP 客戶端
        WebSocketStompClient stompClient = new WebSocketStompClient(webSocketClient);

        // 4. 配置訊息轉換器 (例如將 JSON 轉為 Object)
//        stompClient.setMessageConverter(new MappingJackson2MessageConverter());
        stompClient.setMessageConverter(new StringMessageConverter());
        // 5. 配置心跳 (Heartbeat) - 重要！這能幫你更早偵測到斷線
        // 參數：{發送心跳間隔, 接收心跳間隔}，單位毫秒
        ThreadPoolTaskScheduler threadPoolTaskScheduler = new ThreadPoolTaskScheduler();
        threadPoolTaskScheduler.initialize();
        stompClient.setTaskScheduler(threadPoolTaskScheduler);
        stompClient.setDefaultHeartbeat(new long[]{10000, 10000});

        return stompClient;
    }
}
