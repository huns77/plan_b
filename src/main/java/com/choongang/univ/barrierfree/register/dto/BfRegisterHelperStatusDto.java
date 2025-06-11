package com.choongang.univ.barrierfree.register.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BfRegisterHelperStatusDto {
    private int id;
    private int matchingId;
    private int weekNum;
    private LocalDate startDate;
    private LocalDate endDate;
    private String present;
    private String statusDetail;
    private LocalDateTime createdAt;

}
