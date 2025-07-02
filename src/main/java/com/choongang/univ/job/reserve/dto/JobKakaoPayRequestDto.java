package com.choongang.univ.job.reserve.dto;

import lombok.Data;

@Data
public class JobKakaoPayRequestDto {
    private String orderId;
    private String userId;
    private String itemName;
    private int quantity; // 👉 시간 개수와 동일하게 계산해도 됨
    private int totalAmount; // 👉 시간 개수 * 단가
    private String date;
    private String times; // "09:00,10:00,11:00"
    private int roomId;
}
