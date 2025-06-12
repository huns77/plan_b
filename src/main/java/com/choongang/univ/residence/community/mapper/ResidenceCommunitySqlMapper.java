package com.choongang.univ.residence.community.mapper;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ResidenceCommunitySqlMapper {

    public int checkResidenceCommunityUser(int userId);

    public int checkConditionForCommunityRegister(int userId);

}

// [ explanations ]

// checkResidenceCommunityUser(int userId) 로 기숙사 회원인지 검증 (1 이상일 시 기숙사 회원)
