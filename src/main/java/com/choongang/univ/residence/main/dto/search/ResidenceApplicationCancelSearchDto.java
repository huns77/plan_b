package com.choongang.univ.residence.main.dto.search;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResidenceApplicationCancelSearchDto {
    private String status;
    private Integer year;
    private String term;
    private Integer scheduleId;
    private Integer roomTypeId;
    private String studentName;
    private String gender;
    private String phone;
    private String birth;
    private LocalDateTime createdAt;
    private Integer index;
    private Integer limit;
}
