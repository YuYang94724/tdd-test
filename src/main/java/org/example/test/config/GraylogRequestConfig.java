package org.example.test.config;

import org.example.test.request.BindRequest;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;

@Configuration
@ConfigurationPropertiesScan
public class GraylogRequestConfig {

    @Bean
    @ConfigurationProperties(prefix = "graylog.fut.bq")
    public HashMap<String, BindRequest> bqRequestMap(){
        return new HashMap<>();
    }

}
