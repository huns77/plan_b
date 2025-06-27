package com.choongang.univ.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAIConfig {
    @Bean
    public OpenAiClientConfig openAiClientConfig() {
        return new OpenAiClientConfig();
    }
}
