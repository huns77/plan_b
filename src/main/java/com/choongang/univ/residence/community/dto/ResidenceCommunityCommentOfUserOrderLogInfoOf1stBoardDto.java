package com.choongang.univ.residence.community.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ResidenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto {

    private int id;
    private int residenceCommunityArticleId;
    private int residenceCommunityUserId;
    private int residenceCommunityUserOrderOfCommentId;
    private LocalDateTime createdAt; 
    
}
