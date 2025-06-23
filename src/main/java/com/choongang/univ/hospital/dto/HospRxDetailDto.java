package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class HospRxDetailDto {
    private int id;
    private int dxId;
    private String comment;
    private int expiry;
    private boolean isPrint;
    private LocalDateTime createdAt;

    private List<HospRxMeDetailDto> hospRxMeDetailDtoList;
}
