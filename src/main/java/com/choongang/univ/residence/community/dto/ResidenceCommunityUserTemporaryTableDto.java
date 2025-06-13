package com.choongang.univ.residence.community.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ResidenceCommunityUserTemporaryTableDto {

    private int id;
    private int userId;
    private int memberCondition;
    private int registerCondition;
    private LocalDateTime createdAt;

    // memberCondition 이 1 일 시 기숙사 거주 내역 존재, memberCondition 이 0 일 시 기숙사 거주 내역 없음
    // registerCondition 이 1 일 시 회원 가입 가능, registerCondition 이 0 일 시 회원 가입 불가능

}

// [ 내가 필요한 것 ]

// 기숙사 가입 자격이 되는지 (타 테이블에서 끌어 옴)
// 기숙사에 가입한 상태인지