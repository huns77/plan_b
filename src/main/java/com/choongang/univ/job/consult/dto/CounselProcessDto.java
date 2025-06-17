package com.choongang.univ.job.consult.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CounselProcessDto {
    private int id;
    private int counselRequestId;
    private String isApproved;
    private String counselorComment;
    private LocalDateTime createdAt;
}
