package com.choongang.univ.internship.isp.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatRequest {
    private String model = "gpt-4";
    private List<ChatMessage> messages;
}
