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

}

// [ explanations ]

//
