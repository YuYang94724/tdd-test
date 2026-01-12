package org.example.test.http;

import lombok.Data;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class WebClientTest {

    @Test
    void when_get_posts_then_ok() {
        WebClient webClient = getWebClient();

        // 1. 取得一條測試貼文並轉為 String
        String post = webClient.get()
                .uri("/posts/1")
                .retrieve()
                .bodyToMono(String.class)
                .block();

        assertNotNull(post);
        assertThat(post).contains("id", "title", "body");
        System.out.println("回傳結果: " + post);
    }

    @Test
    void when_get_users_then_ok() {
        WebClient webClient = getWebClient();
        List<TestUser> results = webClient.get()
                .uri("users")
                .headers(headers -> {
                    headers.add("Accept", "application/json");
                    headers.add("Content-Type", "application/json");
                    headers.add("Authorization", "Bearer ");
                })
                .retrieve()
                .onStatus(HttpStatusCode::isError, response -> {
                    // 在這裡處理錯誤，比 if-else 更符合 Reactive 風格
                    return Mono.error(new RuntimeException("API Error: " + response.statusCode()));
                })
                .bodyToFlux(TestUser.class)
                .log()
                .collectList()
                .block();

        assertNotNull(results);
        System.out.println(results);
        assertThat(results).isNotNull();
        assertThat(results.size()).isEqualTo(10);
        assertThat(results.get(0)).isInstanceOf(TestUser.class);
    }

    @Test
    void when_get() throws InterruptedException {
        WebClient webClient = getWebClient();
        // 2. 練習錯誤處理 (故意打一個不存在的路徑)
        webClient.get()
                .uri("/non-existing-path")
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, response -> {
                    System.out.println("偵測到 4xx 錯誤！");
                    return Mono.error(new RuntimeException("API 路徑不正確"));
                })
                .bodyToMono(String.class)
                .onErrorReturn("這是預設的錯誤回傳值") // 如果出錯，回傳這個
                .subscribe(System.out::println); // 另一種非阻塞的拿法

        StepVerifier.create(webClient.get()
                        .uri("/non-existing-path")
                        .retrieve()
                        .onStatus(HttpStatusCode::is4xxClientError, response -> {
                            System.out.println("偵測到 4xx 錯誤！");
                            return Mono.error(new RuntimeException("API 路徑不正確"));
                        })
                        .bodyToMono(String.class)
                )
                .expectError(RuntimeException.class)
                .verify();

        Thread.sleep(2000);
    }


    private WebClient getWebClient() {
        return WebClient.builder().baseUrl("https://jsonplaceholder.typicode.com").build();
    }

    @Data
    static class TestUser {
        private String name;
        private String username;
        private String email;
        private Address address;
        private String phone;
        private String website;
        private Company company;
    }

    @Data
    static class Company {
        private String name;
        private String catchPhrase;
        private String bs;
    }
    @Data
    static class Geo {
        private String lat;
        private String lng;
    }
    @Data
    static class Address {
        private String street;
        private String suite;
        private String city;
        private String zipcode;
        private Geo geo;
    }
}
