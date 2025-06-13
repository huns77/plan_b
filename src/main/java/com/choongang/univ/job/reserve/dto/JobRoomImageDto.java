package com.choongang.univ.job.reserve.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobRoomImageDto {
    private int id;
    private int roomId;
    private String imgLink;
    private LocalDateTime createdAt;
}
