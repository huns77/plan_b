package com.choongang.univ.lifeedu.funding.dto;

import lombok.Data;

@Data
public class LeFundingAlarmLogDto {
    private int id;
    private int sendId;
    private int studentId;
    private boolean isRead;
}
