package com.choongang.univ.internship.isp.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class IspApprovalStateDto {
    private int id;
    private int recruitId;
    private int adminId;
    private int professorId;
    private LocalDateTime createdAt;
}
