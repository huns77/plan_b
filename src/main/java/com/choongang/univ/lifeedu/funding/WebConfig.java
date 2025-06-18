package com.choongang.univ.lifeedu.funding;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 파일 시스템 경로
        Path fundingDir = Paths.get("/Users/leehyunjin/uploadFiles/funding");
        String fundingPath = fundingDir.toFile().getAbsolutePath();

        registry.addResourceHandler("/uploads/funding/**")
                .addResourceLocations("file:/Users/leehyunjin/uploadFiles/funding/");
    }
}
