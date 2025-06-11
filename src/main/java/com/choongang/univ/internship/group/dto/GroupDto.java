package com.choongang.univ.internship.group.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;


import lombok.Data;

@Data
public class GroupDto {
    private int id;
    private int practice_category_id;
    private int studentId;
    private String plan;
    private String title;
    private String groupName;
    private int maxMember;
    private LocalDate practiceStart;
    private LocalDate practiceEnd;
    private String location;
    private String content;
    private int readCount;
    private LocalDateTime created_at;



}
