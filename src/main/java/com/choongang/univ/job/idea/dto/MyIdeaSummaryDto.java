package com.choongang.univ.job.idea.dto;

import lombok.Data;

@Data
public class MyIdeaSummaryDto {
    private int totalCount;              // 전체 등록 수
    private int approvedCount;           // 승인된 아이디어 수
    private int pendingCount;            // 대기 중 아이디어 수
    private int rejectedCount;           // 반려된 아이디어 수
    private int totalLikeCount;          // 총 좋아요 수
    private int totalParticipationCount; // 총 참여자 수
}

