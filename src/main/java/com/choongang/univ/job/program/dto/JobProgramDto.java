package com.choongang.univ.job.program.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class JobProgramDto {
    private int programId;
    private int categoryId;
    private String categoryName;

    private JobProgramCategoryDto category; // 카테고리 전체 정보 한번에 접근용(name, explain)

    private String programTitle;
    private LocalDate applyStartDate;
    private LocalDate applyEndDate;
    private LocalDate runStartDate;
    private LocalDate runEndDate;
    private String applyStatus;
    private String runStatus;
    private LocalTime beginsAt;
    private LocalTime endsAt;
    private String runLocation;
    private String isDepartmentUnlimited;
    private String isGradeUnlimited;

    private int applicantCount; // 신청 인원
    private int recruitLimitCount; // 정원

    private String isHighlight; // 중요글
    private int programViewCount;
    private String thumbnailPath;
    private String detailText;
    private String contactName;
    private String contactEmail;
    private String contactPhone;
    private LocalDateTime createdAt;

    private List<Integer> departmentIds;
    private List<Integer> gradeCodes;
    private List<JobProgramDailyLecturePlanDto> lecturePlans;

    private Integer dailyLectureId;

    private boolean isScrapped; // 스크랩

    // 프로그램 등록 완료용
    private List<String> departmentNames;
    private List<String> gradeLevelNames;

}
