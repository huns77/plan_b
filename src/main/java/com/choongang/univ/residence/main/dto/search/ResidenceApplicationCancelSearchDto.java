package com.choongang.univ.residence.main.dto.search;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResidenceApplicationCancelSearchDto {
    String status;
    Integer year;
    String term;
    Integer roomTypeId;
    String scheduleName;
    String studentName;
    String gender;
    String phone;
    String birth;
    LocalDateTime createdAt;
    Integer index;
    Integer limit;
}
