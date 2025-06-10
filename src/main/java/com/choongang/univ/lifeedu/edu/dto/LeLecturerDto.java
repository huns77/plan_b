package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeLecturerDto {
    private Integer id;
    private Integer relationId;
    private String name;
    private String gender;
    private LocalDateTime createdAt;    
}
