package com.choongang.univ.internship.seminar.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipSeminarDetailDto {
    private int id;
    private int agencyId;
    private int categoryId;
    private int seminarRoomId;
    private int viewCount;
    private String title;

    private String description;
    private LocalDateTime recruitStartDate;
    private LocalDateTime recruitEndDate;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String image;
    private int capacity;
    private String status;
    private String managerName;
    private String managerPhone;
    private String managerEmail;
    private LocalDateTime updatedAt;
    private LocalDateTime createdAt;

    // 세미나실에 대한 정보
    private String roomName;
    // 기관정보
    private String exRelationName;
    private String logoImage;
    private String ceoName;
    private String phone;
    private String email;
    // 카테고리 이름
    private String categoryName;
    // 신청 수
    private Integer applicationCount;
}
