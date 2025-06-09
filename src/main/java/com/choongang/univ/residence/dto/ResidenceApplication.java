package com.choongang.univ.residence.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceApplication {
    private Integer id;
    private Integer studentId;
    private Integer applicationRoomId;
    private String address;
    private String requirement;
    private String applicationStatus;
    private String applicationPassed;
    private Double gpa;
    private Integer gpaScore;
    private Double distance;
    private Integer distanceScore;
    private LocalDateTime createdAt;
}