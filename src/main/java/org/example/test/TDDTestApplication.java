package org.example.test;

import lombok.extern.slf4j.Slf4j;
import org.example.test.request.BQEnvironment;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@Slf4j
public class TDDTestApplication {

    public static void main(String[] args) {
        SpringApplication.run(TDDTestApplication.class);
    }
}
