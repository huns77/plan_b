package com.choongang.univ.barrierfree.register.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class BfRegisterHelperMatchingDto {
    private int id;
    private int dsRequestId;
    private int helperId;
    private int semesterId;
    private String matchingStatus;
    private String statusDetail;
    private LocalDateTime createdAt;
    private List<BfRegisterMatchingInfoDto> matchingInfo;
}
