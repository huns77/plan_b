package com.choongang.univ.residence.community.mapper;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.residence.community.dto.ResidenceCommunityAllArticleLogDto;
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

    public void writeArticleOn1stBoard(ResidenceCommunityArticleOf1stBoardDto residenceCommunityArticleOf1stBoardDto);

    public void writeArticleOn2ndBoard(ResidenceCommunityArticleOf2ndBoardDto residenceCommunityArticleOf2ndBoardDto);

    public void writeArticleOn3rdBoard(ResidenceCommunityArticleOf3rdBoardDto residenceCommunityArticleOf3rdBoardDto);

    public void writeLogAboutArticle(ResidenceCommunityAllArticleLogDto residenceCommunityAllArticleLogDto);
    // int boardId, int articleId, int userId, LocalDateTime createdAt

    public ResidenceCommunityArticleOf1stBoardDto getArticleFrom1stBoardByArticleId(int articleId);

    public ResidenceCommunityArticleOf2ndBoardDto getArticleFrom2ndBoardByArticleId(int articleId);

    public ResidenceCommunityArticleOf3rdBoardDto getArticleFrom3rdBoardByArticleId(int articleId);

    public void editArticleOn1stBoardByArticleId(ResidenceCommunityArticleOf1stBoardDto residenceCommunityArticleOf1stBoardDto);

    public void editArticleOn2ndBoardByArticleId(ResidenceCommunityArticleOf2ndBoardDto residenceCommunityArticleOf2ndBoardDto);

    public void editArticleOn3rdBoardByArticleId(ResidenceCommunityArticleOf3rdBoardDto residenceCommunityArticleOf3rdBoardDto);

    public void deleteArticleOn1stBoardByArticleId(int articleId);

    public void deleteArticleOn2ndBoardByArticleId(int articleId);

    public void deleteArticleOn3rdBoardByArticleId(int articleId);

}

// [ explanations ]

// checkResidenceCommunityUser(int userId) 로 기숙사 회원인지 검증 (1 이상일 시 기숙사 회원)
