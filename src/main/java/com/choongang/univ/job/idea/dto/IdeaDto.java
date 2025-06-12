package com.choongang.univ.job.idea.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class IdeaDto {
    private String title; // 아이디어 제목 입력값
    private String categoryCode; // 선택된 카테고리 코드 (예: DESIGN, GREEN 등)
    private String ideaPurpose; // 창업 아이디어를 시작하게 된 동기
    private String problemStatement; // 해결하고자 하는 문제 정의
    private String solution; // 제안하는 구체적 해결 방안
    private String targetCustomer; // 주 타겟 고객 (예: 대학생, 고령자 등)
    private String expectedEffect; // 이 아이디어가 가져올 기대 효과 또는 결과
    private LocalDate startDate; // 아이디어 시작일 (예: 2025-06-12T09:00:00)
    private LocalDate endDate; // 아이디어 마감일 (예: 2025-06-20T18:00:00)
    private String mainImageUrl; // 대표 이미지 URL (이미지 업로드 시 활용)
    private String description; // 아이디어 상세 설명
    private String adminApprovalStatus; // 아이디어 상태 (예: DRAFT, SUBMITTED, APPROVED 등)
    private int recruitPeopleCount;      // 팀원 모집 인원 수
    private int viewCount;               // 조회수
    private String adminRejectReason;    // 반려 사유


    private int creatorId; // 등록자 ID (세션에서 자동으로 가져올 예정)
    // ✅ creatorId(등록자)는 세션에서 자동으로 가져올 것이므로 입력값으로는 받지 않음
}
