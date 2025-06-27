package com.choongang.univ.job.program.dto;

import java.time.LocalDate;

import lombok.Data;

// 조회용이라 테이블 생성은 안함

@Data
public class JobProgramApplicationDto {
    private int applyId;
    private int programId;
    private String programTitle;
    private LocalDate runStartDate;
    private LocalDate runEndDate;

    private String thumbnailPath;
    private int currentApplicantCount;
    private int recruitLimitCount;

    private String runLocation;

    private String isRunning;
    private String isEnded;
    private String isCompleted;  // 'Y' or 'N'
    private String isReviewed;   // 'Y' or 'N'


    // 후기 모달창 데이터 바인딩용
    // 카테고리명
    private String categoryName;

    // 작성자 정보
    private String studentName;      // 작성자 이름
    private String studentNo;        // 학번
    private String departmentName;   // 학과명
    
    private String createdAtStr;     // 후기 등록일 (포맷된 문자열로 저장)

    private Integer rating;
    private String reviewContent;

    private String instructorSatisfaction;
    private String contentSatisfaction;
    private String deliverySatisfaction;


}
