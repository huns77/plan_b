package com.choongang.univ.job.consult.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class JobCounselorDto {
    private int id;
    private int administrationId;
    private List<Integer> availableTimeIds;
    private String shortIntro;
    private String profileImage;
    private String careerDetail;
    private String education;
    private String counselLocation;
    private String interview;
    private LocalDateTime createdAt;
}
