package com.choongang.univ.internship.isp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ispChatMessage {
    private String role;
    private String content;
}
