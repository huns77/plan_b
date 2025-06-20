package com.choongang.univ.hospital.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HospDxImgDto {
    private int id;
    private int dx_id;
    private String path;
    private String name;
    private LocalDateTime createdAt;
}
