package com.choongang.univ.residence.main.dto.student;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResidenceApplicationHistoryDto {
    private Integer applicationId;
    private Integer studentId;
    private Integer roomRecruitId;
    private String address;
    private String requirement;
    private String applicationStatus; // '서류미확인', '서류확인', '서류부적합', '취소'
    private String applicationPassed; // '신청', '합격', '불합격', '취소'
    private Double gpa;
    private Integer gpaScore;
    private LocalDateTime applicationCreatedAt;

    // Room Recruit & Schedule Details
    private Integer fee;
    private String scheduleName;
    private Integer scheduleYear;
    private String scheduleTerm;
    private LocalDateTime applicationStartDate;
    private LocalDateTime applicationEndDate;
    private LocalDateTime stayStartDate;
    private LocalDateTime stayEndDate;
    private LocalDateTime applicationResultStartDate;
    private LocalDateTime applicationResultEndDate;
    private LocalDateTime assignmentResultStartDate;
    private LocalDateTime assignmentResultEndDate;

    // Room Type Details
    private Integer roomTypeId;
    private Integer capacity;
    private String gender;
    private String roomSize;
    private String roomContent;

    // Assignment Details
    private Integer assignmentId;
    private Integer roomId;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private Integer roomNumber;
    private Integer roomFloor;
    private String buildingName;

    // Payment Details
    private Integer paymentHistoryId;
    private String paid; // 'Y', 'N'
    private LocalDateTime paidAt;
    private Integer amount;

    // Cancellation Request Details - 새로 추가
    private String cancelRequestStatus; // residence_application_cancel.status ('대기', '승인')
    private String cancelRequestReason; // residence_application_cancel.reason
    private LocalDateTime cancelRequestCreatedAt; // residence_application_cancel.created_at
}