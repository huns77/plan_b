package com.choongang.univ.internship.isp.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatRequest {
    private String model = "gpt-3.5-turbo";
    private List<ChatMessage> messages;
}
