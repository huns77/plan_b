package com.choongang.univ.internship.seminar.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipSeminarRoomDto {
    private int id;
    private int adminId;         
    private String roomName;
    private String address;
    private String description;
    private int capacity;
    private String roomImg;
    private LocalDateTime createdAt;
}
