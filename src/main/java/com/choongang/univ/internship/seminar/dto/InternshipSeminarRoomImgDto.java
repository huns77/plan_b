package com.choongang.univ.internship.seminar.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipSeminarRoomImgDto {
    private Integer id;
    private int seminarRoomId;
    private String imageUrl;
    private LocalDateTime createdAt;
}
