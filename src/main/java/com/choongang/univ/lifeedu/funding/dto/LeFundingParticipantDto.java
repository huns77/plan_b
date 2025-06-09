package com.choongang.univ.lifeedu.funding.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeFundingParticipantDto {
    private int id;
    private int fundingId;
    private int studentId;
    private LocalDateTime participatedAt;
}
