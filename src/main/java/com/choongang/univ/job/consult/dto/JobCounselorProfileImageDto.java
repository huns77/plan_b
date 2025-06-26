package com.choongang.univ.job.consult.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobCounselorProfileImageDto {
    private int id;
    private int jobCounselorId;
    private String profileImageLink;
    private LocalDateTime createdAt;
}
