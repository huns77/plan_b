package com.choongang.univ.barrierfree.register.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class BfRegisterDisabilityStudentDto {
    private int id;
    private int findStdId;
    private String parPhone;
    private String fileLink;
    private LocalDateTime createdAt;
    private List<BfRegisterDisabilityInfoDto> disabilities;
}
