package com.choongang.univ.lifeedu.funding.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeFundingAlarmSendDto {
    private int id;
    private int fundingId;
    private String type;           // FUNDING_OPENED, etc
    private String content;
    private LocalDateTime sentAt;
}
