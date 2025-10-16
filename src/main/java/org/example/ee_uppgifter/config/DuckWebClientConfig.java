package org.example.ee_uppgifter.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class DuckWebClientConfig {

    @Bean
    public WebClient duckWebClientv2(WebClient.Builder builder) {
        return builder
                .baseUrl("https://random-d.uk/api/v2/random")
                .build();
    }
}
