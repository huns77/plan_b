package com.choongang.univ.barrierfree.register.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BfRegisterDisabilityStudentDto {
    public int id;
    public int findStdId;
    public String parPhone;
    public String fileLink;
    public LocalDateTime createdAt;
}
