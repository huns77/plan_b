package com.choongang.univ.residence.community.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ResidenceCommunityAllArticleLogDto {

    private int id;
    private int residenceCommunityBoardId;
    private int residenceCommunityArticleId;
    private int residenceCommunityUserId;
    private LocalDateTime createdAt;

}

// 아마 안 쓸 예정???