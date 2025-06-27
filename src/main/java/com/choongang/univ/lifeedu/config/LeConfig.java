package com.choongang.univ.lifeedu.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class LeConfig {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
