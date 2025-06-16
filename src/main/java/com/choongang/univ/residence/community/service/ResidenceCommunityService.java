package com.choongang.univ.residence.community.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf3rdBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityBoardDto;
import com.choongang.univ.residence.community.mapper.ResidenceCommunitySqlMapper;

@Service
public class ResidenceCommunityService {

    @Autowired
    private ResidenceCommunitySqlMapper residenceCommunitySqlMapper;

    public int checkResidenceCommunityUser(int userId) {

        return residenceCommunitySqlMapper.checkResidenceCommunityUser(userId);

    }

    public int checkConditionAboutCommunityRegister(int userId) {

        return residenceCommunitySqlMapper.checkConditionForCommunityRegister(userId);

    }

    public int countsOfBoard() {

        return residenceCommunitySqlMapper.countsOfBoard();

    }

    public ResidenceCommunityBoardDto findBoardInfo(int boardId) {

        return residenceCommunitySqlMapper.findBoardInfo(boardId);

    }

    public List<ResidenceCommunityBoardDto> findAllBoardInfos() {

        return residenceCommunitySqlMapper.findAllBoardInfos();

    }

    public List<ResidenceCommunityArticleOf1stBoardDto> get1stBoardArticleListForPage(int currentPage, int articleCountForPage) {

        return residenceCommunitySqlMapper.get1stBoardArticleListForPage((currentPage - 1) * articleCountForPage, articleCountForPage);

    }

    public List<ResidenceCommunityArticleOf2ndBoardDto> get2ndBoardArticleListForPage(int currentPage, int articleCountForPage) {

        return residenceCommunitySqlMapper.get2ndBoardArticleListForPage((currentPage - 1) * articleCountForPage, articleCountForPage);

    }

    public List<ResidenceCommunityArticleOf3rdBoardDto> get3rdBoardArticleListForPage(int currentPage, int articleCountForPage) {

        return residenceCommunitySqlMapper.get3rdBoardArticleListForPage((currentPage - 1) * articleCountForPage, articleCountForPage);

    }

    public int getArticleCountOf1stBoard() {

        return residenceCommunitySqlMapper.getArticleCountOf1stBoard();

    }

    public int getArticleCountOf2ndBoard() {

        return residenceCommunitySqlMapper.getArticleCountOf2ndBoard();

    }

    public int getArticleCountOf3rdBoard() {

        return residenceCommunitySqlMapper.getArticleCountOf3rdBoard();

    }

    public void writeArticleOn1stBoard(int residenceCommunityUserId, String title, String content, 
    String isTitlePublicOnMainPage, String isUserResidenceInfoPublic, String isProfileOfArticleWriterPublic) {

        residenceCommunitySqlMapper.writeArticleOn1stBoard(residenceCommunityUserId, title, content, 
        isTitlePublicOnMainPage, isUserResidenceInfoPublic, isProfileOfArticleWriterPublic);

    }

    public void writeArticleOn2ndBoard(int residenceCommunityUserId, String title, String content,
    String isTitlePublicOnMainPage, String isUserResidenceInfoPublic, String isProfileOfArticleWriterPublic,
    String areItemsRegistered, String isSharingEnded) {

        residenceCommunitySqlMapper.writeArticleOn2ndBoard(residenceCommunityUserId, title, content,
        isTitlePublicOnMainPage, isUserResidenceInfoPublic, isProfileOfArticleWriterPublic,
        areItemsRegistered, isSharingEnded);

    }

    public void writeArticleOn3rdBoard(int residenceCommunityUserId, String title, String content,
    String isTitlePublicOnMainPage, String isUserResidenceInfoPublic, String isProfileOfArticleWriterPublic,
    String isMemberRecruitingInfoRegistered, String isMemberRecruitingEnded) {

        residenceCommunitySqlMapper.writeArticleOn3rdBoard(residenceCommunityUserId, title, content,
        isTitlePublicOnMainPage, isUserResidenceInfoPublic, isProfileOfArticleWriterPublic,
        isMemberRecruitingInfoRegistered, isMemberRecruitingEnded);

    }

    public ResidenceCommunityArticleOf1stBoardDto getArticleFrom1stBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getArticleFrom1stBoardByArticleId(articleId);

    }

    public ResidenceCommunityArticleOf2ndBoardDto getArticleFrom2ndBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getArticleFrom2ndBoardByArticleId(articleId);

    }

    public ResidenceCommunityArticleOf3rdBoardDto getArticleFrom3rdBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getArticleFrom3rdBoardByArticleId(articleId);

    }

}

// [ explanations ]

//
