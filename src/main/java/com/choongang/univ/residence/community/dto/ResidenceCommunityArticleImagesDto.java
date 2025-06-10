package com.choongang.univ.residence.community.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ResidenceCommunityArticleImagesDto {

    private int id;
    private int communityArticleInfoId;
    private String location;
    private LocalDateTime createdAt;

}
