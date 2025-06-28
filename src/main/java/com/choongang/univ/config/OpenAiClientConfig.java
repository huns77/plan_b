package com.choongang.univ.config;

public class OpenAiClientConfig {
    public String getApiKey() {
        return System.getenv("OPENAI_API_JJ_KEY");
    }
}
