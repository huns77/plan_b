package com.choongang.univ.job.consult.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobCounselorDto {
    private int id;
    private int exRelationId;
    private String name;
    private String career;
    private String license;
    private LocalDateTime createdAt;
}
