package org.example.test.config;

import jakarta.annotation.Resource;
import org.example.test.request.BindRequest;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.HashMap;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(classes = GraylogRequestConfig.class)
@ActiveProfiles("test") // 確保讀取到正確的 yml
class GraylogRequestConfigTest {

    @Resource
    private HashMap<String, BindRequest> bqRequestMap;


    @Test
    void should_bind_graylog_properties() {
        assertEquals(2, bqRequestMap.size());

        assertThat(bqRequestMap.get("trade")).isNotNull();
        assertThat(bqRequestMap)
                .isNotNull()
                .hasSize(2)
                .containsKeys("trade", "report");
    }

//    private WebClient webClient() {
//
//        ExchangeFunction exchangeFunction = webClient -> {
//            WebClient.builder().baseUrl("/").build().get().exchangeToMono(response -> response.bodyToMono(String.class));
//            String block = WebClient.builder().baseUrl("/").build().get().retrieve().bodyToMono(String.class).block();
//            return Mono.just(block);
//        };
//        return WebClient.builder().baseUrl("http://target").build()
//                .get()
//                .exchangeToMono(response -> {
//                    // 這裡回傳的是 Mono<ClientResponse>
//                    return Mono.just(response);
//                });
//    }
}