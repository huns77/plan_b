package com.choongang.univ.residence.convenience.dto;

import java.sql.Date;
import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;
@Data
public class ResidenceConvenienceReviewDto {
    private int id;
    private int convenienceId;
    private int studentId;
    private int rate;
    private String content;
    private Date createdAt;
}


