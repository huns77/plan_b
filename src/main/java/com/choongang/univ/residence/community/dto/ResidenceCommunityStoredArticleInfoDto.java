package com.choongang.univ.residence.community.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ResidenceCommunityStoredArticleInfoDto {

    private int id;
    private int communityArticleInfoId;
    private int residenceCommunityUserId;
    private LocalDateTime storedArticleAt;

}
