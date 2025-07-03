package com.choongang.univ.lifeedu.funding.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeFundingRejectionReasonDto {

    private int id;
    private int fundingId;
    private int studentId;
    private String reason;
    private LocalDateTime createdAt;
}
