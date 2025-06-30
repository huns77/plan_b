package com.choongang.univ.hospital.std.service;

import com.openai.models.responses.Response;

public interface HospStdOpenAiService {
    String generateText(String prompt);
}
