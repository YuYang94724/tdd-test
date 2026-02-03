package org.example.test.infra.config;

import org.example.test.infra.filter.InitFilter;
import org.example.test.infra.filter.LoggingFilter;
import org.example.test.infra.filter.LogicExceptionHandlerFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class FilterRegistrationConfig {

    @Bean
    public FilterRegistrationBean<InitFilter> initFilter() {
        FilterRegistrationBean<InitFilter> reg = new FilterRegistrationBean<>(new InitFilter());
        reg.setOrder(1);
        reg.addUrlPatterns("/*");
        return reg;
    }

    @Bean
    public FilterRegistrationBean<LoggingFilter> loggingFilter() {
        List<String> excludePaths = List.of("/health", "/metrics");
        FilterRegistrationBean<LoggingFilter> reg = new FilterRegistrationBean<>(new LoggingFilter(excludePaths));
        reg.setOrder(2);
        reg.addUrlPatterns("/*");
        return reg;
    }

    @Bean
    public FilterRegistrationBean<LogicExceptionHandlerFilter> exceptionFilter() {
        FilterRegistrationBean<LogicExceptionHandlerFilter> reg = new FilterRegistrationBean<>(new LogicExceptionHandlerFilter());
        reg.setOrder(3);
        reg.addUrlPatterns("/*");
        return reg;
    }
}
