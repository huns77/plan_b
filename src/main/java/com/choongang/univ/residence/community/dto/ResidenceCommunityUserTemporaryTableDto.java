package com.choongang.univ.residence.community.dto;

import lombok.Data;

@Data
public class ResidenceCommunityUserTemporaryTableDto {

    private int id;
    private int condition;

    // condition 이 1 일 시 현재 기숙사 거주 중, condition 이 0 일 시 현재 기숙사 거주 중이 아님

}
