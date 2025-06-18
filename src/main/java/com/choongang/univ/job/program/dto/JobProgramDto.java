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
    private int applicantCount;
    private int recruitLimitCount;
    private String isHighlight;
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

    private List<MultipartFile> detailImageFiles; // 상세 이미지 파일 업로드용(파일 잠시 담아두는 용도)
    private List<JobProgramDetailImageDto> detailImageList; // 상세 이미지 실제 DB 저장용
}
