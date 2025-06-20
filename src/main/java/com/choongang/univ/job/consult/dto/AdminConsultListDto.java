package com.choongang.univ.job.consult.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class AdminConsultListDto {
    private int id;
    private int counselRequestId;
    private int studentId;
    private int jobCounselorId;
    private int counselTypeId;
    private String studentName;
    private String studentNo;
    private LocalDate counselDate;
    private LocalDateTime counselTime;
    private String typeName;
    private String counselState;
    private LocalDate createdAt;
}
