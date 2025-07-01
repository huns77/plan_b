package com.choongang.univ.residence.main.dto.student;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResidenceApplicationHistoryDto {
    // residence_application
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

    // residence_room_recruit
    private Integer fee;

    // residence_application_schedule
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


    // residence_room_type
    private Integer roomTypeId;
    private Integer capacity;
    private String gender;
    private String roomSize;
    private String roomContent;

    // residence_room_assignment (조인될 경우만)
    private Integer assignmentId;
    private Integer roomId;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private String buildingName; // residence_building에서 가져올 수 있음
    private Integer roomNumber; // residence_room에서 가져올 수 있음
    private Integer roomFloor; // residence_room에서 가져올 수 있음

    // residence_payment_history (조인될 경우만)
    private Integer paymentHistoryId;
    private String paid; // 'Y', 'N'
    private LocalDateTime paidAt;
    private Integer amount;
}