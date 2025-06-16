package com.choongang.univ.residence.community.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ResidenceCommunityCommentOf1stBoardDto {

    private int id;
    private int commentOfCommentId;
    private int residenceCommunityArticleId;
    private int residenceCommunityUserId;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime editedAt;
    private String isUserResidenceInfoPublic;
    private String isProfileOfCommentWriterPublic;

}
