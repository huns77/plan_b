package com.choongang.univ.lifeedu.edu.dto;

import java.util.Map;

import lombok.Data;

@Data
public class LeStudentGradeDto {
    private int studentId;
    private String studentName;
    private boolean isPassed;
    private int enrollmentId;

    private double attendenceScore;

    private Map<Integer, Integer> assignmentScores; // key: assignmentId, value: score
    private Map<Integer, Integer> examScores;       // key: examId, value: score

    private double totalScore;
}
