package com.choongang.univ.lifeedu.edu.dto;

import java.util.List;

import lombok.Data;

@Data
public class LeGradeTableMetaDto {
    private List<LeAssignmentDto> assignmentList;
    private List<LeExamDto> examList;
    private List<LeStudentGradeDto> studentGrades;
}
