package com.choongang.univ.internship.isp.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class IspStudentApplicationDto {
    private int id;
    private int studentId;
    private String title;
    private String information;
    private String motivation;
    private String personality;
    private LocalDateTime createdAt;
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

}
