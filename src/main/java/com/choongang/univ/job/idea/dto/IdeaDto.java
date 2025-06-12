package com.choongang.univ.job.idea.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class IdeaDto {
    private int ideaId;                     // 아이디어 PK
    private int studentId;                  // 작성자(학생) ID

    private String title;                   // 아이디어 제목
    private String problemStatement;        // 창업 동기 (문제 정의)
    private String solution;                // 해결 방안
    private String targetUser;              // 주요 고객
    private String expectedEffect;          // 기대 효과
    private int goalParticipants;           // 목표 인원 수

    private LocalDate startDate;            // 시작일
    private LocalDate endDate;              // 마감일

    private String status;                  // 상태 (대기/승인/반려)
    private int thumbnailImageId;           // 대표 이미지 ID

    private int viewCount;                  // 조회수
    private LocalDateTime createdAt;        // 등록일
    private LocalDateTime updatedAt;        // 수정일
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


