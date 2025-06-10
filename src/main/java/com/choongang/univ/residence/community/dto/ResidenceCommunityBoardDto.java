package com.choongang.univ.residence.community.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ResidenceCommunityBoardDto {

    private int id;
    private String name;
    private String explanation;
    private LocalDateTime createdAt;

}
