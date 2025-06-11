package com.choongang.univ.barrierfree.consult.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CounselorDto {
    private int id;
    private int counselorTypeId;
    private int exRelationId;
    private String name;
    private String gender;
    private String phone;
    private String intro;
    private String profileLink;
    private String place;
    private String status;
    private LocalDateTime createdAt;
}
