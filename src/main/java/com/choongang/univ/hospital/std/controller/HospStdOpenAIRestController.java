package com.choongang.univ.hospital.std.controller;

import com.choongang.univ.hospital.std.service.HospStdOpenAiService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("api/hosp/std/openai")
public class HospStdOpenAIRestController {

    private final HospStdOpenAiService hospStdOpenAiService;

    @PostMapping("message")
    public Map<String, String> message(@RequestBody Map<String, String> body) {
        String prompt = body.get("prompt");
        log.info("Received prompt: {}", prompt);
        String answer = hospStdOpenAiService.generateText(prompt);
        log.info("AI answer: {}", answer);
        return Map.of("answer", answer);
    }
}