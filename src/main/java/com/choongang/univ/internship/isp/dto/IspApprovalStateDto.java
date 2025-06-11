package com.choongang.univ.internship.isp.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class IspApprovalStateDto {
    private int id;
    private int internshipId;
    private int adminId;
    private String state;
    private String description;
    private String updateComment;
    private LocalDateTime createdAt;
}
