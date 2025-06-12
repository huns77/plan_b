package com.choongang.univ.internship.seminar.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipSeminarRoomDto {
    private int id;
    private int staffId;         
    private String roomName;
    private String address;
    private int capacity;
    private String roomImg;
    private LocalDateTime createdAt;
}
