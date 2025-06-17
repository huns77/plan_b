package com.choongang.univ.job.consult.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CounselRequestSaveDto {
    private int id;
    private int studentId;
    private int jobCounselorId;
    private int counselTypeId;
    private LocalDate counselDate;
    private LocalDateTime counselTime;
    private String interestJob;
    private String jobReadyState;
    private String counselExpectation;
    private String counselState;
    private String studentName;
    private String studentNo;
    private String typeName;
    private LocalDateTime createdAt;
}
