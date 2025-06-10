package com.choongang.univ.residence.community.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ResidenceCommunityArticleOf2ndBoardDto {

    private int id;
    private int residenceCommunityBoardId;
    private int residenceCommunityUserId;
    private Integer viewedCount;
    private LocalDateTime createdAt;
    private LocalDateTime editedAt;
    private String content;
    private String isTitlePublicOnMainPage;
    private String isUserResidenceInfoPublic;
    private String isProfilePublicOnArticlePage;
    private String areItemsRegistered;
    private String isSharingEnded;

}
