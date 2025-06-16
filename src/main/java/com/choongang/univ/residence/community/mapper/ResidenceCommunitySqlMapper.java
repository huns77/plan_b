package com.choongang.univ.residence.community.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf3rdBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityBoardDto;

@Mapper
public interface ResidenceCommunitySqlMapper {

    public int checkResidenceCommunityUser(int userId);

    public int checkConditionForCommunityRegister(int userId);

    public int countsOfBoard();

    public ResidenceCommunityBoardDto findBoardInfo(int boardId);

    public List<ResidenceCommunityBoardDto> findAllBoardInfos();

    public List<ResidenceCommunityArticleOf1stBoardDto> get1stBoardArticleListForPage
    (@Param("startingPointOfArticleId") int startingPointOfArticleId, @Param("articleCountForPage")int articleCountForPage);

    public List<ResidenceCommunityArticleOf2ndBoardDto> get2ndBoardArticleListForPage
    (@Param("startingPointOfArticleId") int startingPointOfArticleId, @Param("articleCountForPage")int articleCountForPage);

    public List<ResidenceCommunityArticleOf3rdBoardDto> get3rdBoardArticleListForPage
    (@Param("startingPointOfArticleId") int startingPointOfArticleId, @Param("articleCountForPage")int articleCountForPage);

    public int getArticleCountOf1stBoard();

    public int getArticleCountOf2ndBoard();

    public int getArticleCountOf3rdBoard();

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

    public ResidenceCommunityArticleOf1stBoardDto getArticleFrom1stBoardByArticleId(int articleId);

    public ResidenceCommunityArticleOf2ndBoardDto getArticleFrom2ndBoardByArticleId(int articleId);

    public ResidenceCommunityArticleOf3rdBoardDto getArticleFrom3rdBoardByArticleId(int articleId);

}

// [ explanations ]

// checkResidenceCommunityUser(int userId) 로 기숙사 회원인지 검증 (1 이상일 시 기숙사 회원)
