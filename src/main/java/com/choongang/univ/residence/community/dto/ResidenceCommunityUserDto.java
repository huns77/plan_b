package com.choongang.univ.residence.community.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ResidenceCommunityUserDto {

    private int id;
    private int residenceStudentId;
    private String nickname;
    private String profileImage;
    private LocalDateTime createdAt;
    private LocalDateTime profileEditedAt;
    private String profileIntroduction;

}
