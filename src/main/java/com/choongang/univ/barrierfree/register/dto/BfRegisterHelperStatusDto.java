package com.choongang.univ.barrierfree.register.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BfRegisterHelperStatusDto {
    public int id;
    public int matchingId;
    public int weekNum;
    public LocalDate startDate;
    public LocalDate endDate;
    public String present;
    public String statusDetail;
    public LocalDateTime createdAt;

}
