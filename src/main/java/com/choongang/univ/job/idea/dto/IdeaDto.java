package com.choongang.univ.job.idea.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class IdeaDto {
    private int ideaId;                // 아이디어 고유 ID (PK)
    private int studentId;            // 작성자: 학생 ID (세션에서 불러올 예정)

    private String title;             // 아이디어 제목
    private String categoryCode;      // 카테고리 코드 (예: DESIGN, TECH 등)
    
    private String ideaPurpose;       // 창업 아이디어를 시작하게 된 동기
    private String problemStatement;  // 해결하고자 하는 문제
    private String solution;          // 제안하는 해결 방안
    private String targetCustomer;    // 주요 타겟 고객층
    private String expectedEffect;    // 이 아이디어의 기대 효과
    private String description;       // 상세 설명

    private int recruitPeopleCount;   // 모집 인원 수

    private LocalDate startDate;      // 시작일
    private LocalDate endDate;        // 마감일

    private String adminApprovalStatus;  // 관리자 승인 상태 (기본: '승인')
    private String adminRejectReason;    // 반려 사유 (승인되지 못한 경우 입력)

    private String mainImageUrl;      // 대표 이미지 URL
    private int viewCount;            // 조회수
    private int likeCount; // 좋아요

    private LocalDateTime createdAt;  // 등록일시
    private LocalDateTime updatedAt;  // 수정일시

    private Integer dDay;

    private String studentName;     // 학생 이름 (조인해서 가져올 값)
    private String studentMajor;    // 전공 이름 (조인해서 가져올 값)
    private String studentNo; // 학번 (조인해서 가져올 값) 
    
}
    // ✅ creatorId(등록자)는 세션에서 자동으로 가져올 것이므로 입력값으로는 받지 않음
    // ✅ thumbnailImageId(대표 이미지 ID)는 추후 이미지 업로드 기능을 추가할 때 사용
    // ✅ viewCount(조회수)는 아이디어 상세 조회 시 자동으로 증가시키는 로직을 추가할 예정
// ✅ createdAt(등록일)과 updatedAt(수정일)은 데이터베이스에서 자동으로 처리되도록 설정할 예정
// ✅ status(상태)는 아이디어 승인/반려 기능을 추가할 때 사용
// ✅ LocalDate와 LocalDateTime을 사용하여 날짜 및 시간 정보를 처리
// ✅ Lombok의 @Data 어노테이션을 사용하여 getter, setter, toString 등의 메서드를 자동 생성
// ✅ 이 DTO는 아이디어 등록, 조회, 수정 등에 사용되며, MyBatis와 연동하여 데이터베이스와 상호작용할 예정
// ✅ 추후에 아이디어 수정 기능을 추가할 때는 ideaId를 통해 특정 아이디어를 조회하고 수정할 수 있도록 구현 예정


