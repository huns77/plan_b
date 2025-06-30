package com.choongang.univ.residence.main.dto.student;

import lombok.Data;

@Data
public class StudentInfoDto {
    private Integer id;
    private String studentNo;
    private String name;
    private String gender;
    private String address;
    private Double gpa; // student_enroll_semester에서 가져올 GPA
}