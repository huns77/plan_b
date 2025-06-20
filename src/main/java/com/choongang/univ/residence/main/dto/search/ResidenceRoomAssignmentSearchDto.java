package com.choongang.univ.residence.main.dto.search;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResidenceRoomAssignmentSearchDto {
    private Integer id;

    private String studentName;
    private String studentGender;
    private String studentBirth;
    private String studentPhone;

    private Integer scheduleId;
    private Integer scheduleYear;
    private String scheduleTerm;
    private String scheduleName;

    private Integer buildingId;
    private String buildingName;

    private Integer roomId;
    private String roomNumber;

    private Integer roomTypeId;
    private String roomTypeName;

    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private LocalDateTime createdAt;

    private Integer index;
    private Integer limit;
}