package com.choongang.univ.barrierfree.consult.dto;

import java.sql.Date;

import lombok.Data;

@Data
public class EducationDto {
    private int id;
    private int counselorId;
    private String schoolName;
    private String major;
    private String degree;
    private Date endDate;
}
