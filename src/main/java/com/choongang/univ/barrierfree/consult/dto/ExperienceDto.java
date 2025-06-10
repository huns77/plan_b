package com.choongang.univ.barrierfree.consult.dto;

import java.sql.Date;

import lombok.Data;

@Data
public class ExperienceDto {
    private int id;
    private int counselorId;
    private String companyName;
    private String content;
    private Date startDate;
    private Date endDate;
}
