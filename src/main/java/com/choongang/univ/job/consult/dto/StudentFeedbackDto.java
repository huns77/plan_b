package com.choongang.univ.job.consult.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class StudentFeedbackDto {
    private int id;
    private int counselRequestId;
    private String counselEvaluation;
    private String recommendCounselor;
    private String mostImpressivePart;
    private String comment;
    private LocalDateTime createdAt;
}
