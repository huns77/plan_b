
package com.choongang.univ.lifeedu.edu.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeAssignmentSubmissionDto {
    private Integer id;
    private Integer enrollmentId;
    private Integer assignmentId;
    private String answer;
    private Integer receivedScore;
    private String fileAddress;
    private LocalDateTime createdAt;
}
