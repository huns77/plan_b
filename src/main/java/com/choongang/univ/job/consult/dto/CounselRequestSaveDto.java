package com.choongang.univ.job.consult.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CounselRequestSaveDto {
    private int id;
    private int studnetId;
    private int jobCounselorId;
    private LocalDate counselDate;
    private LocalDateTime counselTime;
    private String interestJob;
    private String jobreadyState;
    private String counselState;
    private LocalDateTime createdAt;
}
