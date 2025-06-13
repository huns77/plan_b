package com.choongang.univ.residence.community.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ResidenceCommunityArticleOf3rdBoardDto {

    private int id;
    private int residenceCommunityBoardId;
    private int residenceCommunityUserId;
    private int viewedCount;
    private LocalDateTime createdAt;
    private LocalDateTime editedAt;
    private String title;
    private String content;
    private String isTitlePublicOnMainPage;
    private String isUserResidenceInfoPublic;
    private String isProfileOfArticleWriterPublic;
    private String isMemberRecruitingInfoRegistered;
    private String isMemberRecruitingEnded;

}
