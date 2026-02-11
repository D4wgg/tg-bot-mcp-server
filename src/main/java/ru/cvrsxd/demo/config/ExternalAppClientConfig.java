package ru.cvrsxd.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ExternalAppClientConfig {

    @Bean
    public RestClient externalAppRestClient() {
        return RestClient.builder().build();
    }
}
