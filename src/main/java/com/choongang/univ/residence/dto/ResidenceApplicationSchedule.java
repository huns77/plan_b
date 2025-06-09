package com.choongang.univ.residence.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceApplicationSchedule {
    private Integer id;
    private Integer year;
    private String term;
    private String name;
    private LocalDateTime stayStartdate;
    private LocalDateTime stayEnddate;
    private LocalDateTime applicationStartdate;
    private LocalDateTime applicationEnddate;
    private LocalDateTime cancelStayStartdate;
    private LocalDateTime cancelStayEnddate;
    private LocalDateTime applicationResultStartdate;
    private LocalDateTime applicationResultEnddate;
    private LocalDateTime assignmentResultStartdate;
    private LocalDateTime assignmentResultEnddate;
    private LocalDateTime createdAt;
}