package com.choongang.univ.residence.community.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

}

// [ explanations ]

//
