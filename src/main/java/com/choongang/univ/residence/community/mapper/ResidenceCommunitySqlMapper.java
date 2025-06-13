package com.choongang.univ.residence.community.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.residence.community.dto.ResidenceCommunityBoardDto;

@Mapper
public interface ResidenceCommunitySqlMapper {

    public int checkResidenceCommunityUser(int userId);

    public int checkConditionForCommunityRegister(int userId);

    public int countsOfBoard();

    public ResidenceCommunityBoardDto findBoardInfo(int boardId);

    public List<ResidenceCommunityBoardDto> findAllBoardInfos();

    public void writeArticleOn1stBoard(@Param("residenceCommunityUserId") int residenceCommunityUserId, 
    @Param("title") String title, @Param("content") String content, 
    @Param("isTitlePublicOnMainPage") String isTitlePublicOnMainPage, 
    @Param("isUserResidenceInfoPublic") String isUserResidenceInfoPublic, 
    @Param("isProfileOfArticleWriterPublic") String isProfileOfArticleWriterPublic);

    public void writeArticleOn2ndBoard(@Param("residenceCommunityUserId") int residenceCommunityUserId, 
    @Param("title") String title, @Param("content") String content, 
    @Param("isTitlePublicOnMainPage") String isTitlePublicOnMainPage, 
    @Param("isUserResidenceInfoPublic") String isUserResidenceInfoPublic, 
    @Param("isProfileOfArticleWriterPublic") String isProfileOfArticleWriterPublic,
    @Param("areItemsRegistered") String areItemsRegistered, 
    @Param("isSharingEnded") String isSharingEnded);

    public void writeArticleOn3rdBoard(@Param("residenceCommunityUserId") int residenceCommunityUserId, 
    @Param("title") String title, @Param("content") String content, 
    @Param("isTitlePublicOnMainPage") String isTitlePublicOnMainPage, 
    @Param("isUserResidenceInfoPublic") String isUserResidenceInfoPublic, 
    @Param("isProfileOfArticleWriterPublic") String isProfileOfArticleWriterPublic,
    @Param("isMemberRecruitingInfoRegistered") String isMemberRecruitingInfoRegistered, 
    @Param("isMemberRecruitingEnded") String isMemberRecruitingEnded);

}

// [ explanations ]

// checkResidenceCommunityUser(int userId) 로 기숙사 회원인지 검증 (1 이상일 시 기숙사 회원)
