package com.choongang.univ.residence.community.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.residence.community.dto.ResidenceCommunityAllArticleLogDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityAllCommentOnArticleLogDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf3rdBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOf1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOf2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOf3rdBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityUserDto;
import com.choongang.univ.residence.community.mapper.ResidenceCommunitySqlMapper;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ResidenceCommunityService {

    @Autowired
    private ResidenceCommunitySqlMapper residenceCommunitySqlMapper;

    public int checkRegisterConditionForUnivId(int userId) {

        int returnInt = 0;

        if (residenceCommunitySqlMapper.checkRegisterConditionForUnivId(userId) >= 1) {

            returnInt = 1;

        }

        return returnInt;

    }

    public int checkUserIdForResidenceCommunity(int userId) {

        return residenceCommunitySqlMapper.checkUserIdForResidenceCommunity(userId);

    }

    public void residenceCommunityUserInfoSettings(int userId, int registerCondition) {

        residenceCommunitySqlMapper.residenceCommunityUserInfoSettings(userId, registerCondition);

    }
    
    public void applyResidenceCommunityUserInfoSettingChanged(int userId, int registerCondition) {
        
        residenceCommunitySqlMapper.applyResidenceCommunityUserInfoSettingChanged(userId, registerCondition);
        
    }

    public void registerResidenceCommunityUserAndInsertUserInformation(ResidenceCommunityUserDto residenceCommunityUserDto) {

        residenceCommunitySqlMapper.registerResidenceCommunityUserAndInsertUserInformation(residenceCommunityUserDto);

    }

    public void activateResidenceCommunityMemberCondition(int userId) {

        residenceCommunitySqlMapper.activateResidenceCommunityMemberCondition(userId);

    }

    public int checkResidenceCommunityUser(int userId) {

        return residenceCommunitySqlMapper.checkResidenceCommunityUser(userId);

    }

    public int checkConditionAboutCommunityRegister(int userId) {

        return residenceCommunitySqlMapper.checkConditionAboutCommunityRegister(userId);

    }

    public ResidenceCommunityUserDto findUserInformationByUserId(int userId) {

        return residenceCommunitySqlMapper.findUserInformationByUserId(userId);

    }

    public void editUserInformationByUserId(ResidenceCommunityUserDto residenceCommunityUserDto) {

        residenceCommunitySqlMapper.editUserInformationByUserId(residenceCommunityUserDto);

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

    public List<ResidenceCommunityArticleOf1stBoardDto> get1stBoardArticleListForMainPage() {

        return residenceCommunitySqlMapper.get1stBoardArticleListForMainPage();

    }

    public List<ResidenceCommunityArticleOf2ndBoardDto> get2ndBoardArticleListForMainPage() {

        return residenceCommunitySqlMapper.get2ndBoardArticleListForMainPage();

    }

    public List<ResidenceCommunityArticleOf1stBoardDto> get1stTopicCardArticleListForMainPage() {

        return residenceCommunitySqlMapper.get1stTopicCardArticleListForMainPage();

    }

    public List<Map<String, Object>> get1stTopicCardArticleListAndInfoForMainPage() {

        List<Map<String, Object>> infoListOn1stCard = new ArrayList<>();

        List<ResidenceCommunityArticleOf1stBoardDto> residenceCommunityArticleOf1stBoardDtoList 
        = residenceCommunitySqlMapper.get1stTopicCardArticleListForMainPage();

        for (ResidenceCommunityArticleOf1stBoardDto residenceCommunityArticleOf1stBoardDto : residenceCommunityArticleOf1stBoardDtoList) {

            Map<String, Object> map = new HashMap<>();
            ResidenceCommunityBoardDto findBoardInfoById = residenceCommunitySqlMapper.findBoardInfo(1);
            int commentCount = residenceCommunitySqlMapper.totalCommentCountForArticleOn1stBoard(residenceCommunityArticleOf1stBoardDto.getId());
            map.put("findBoardInfoById", findBoardInfoById);
            map.put("commentCount", commentCount);
            map.put("residenceCommunityArticleOf1stBoardDto", residenceCommunityArticleOf1stBoardDto);
            infoListOn1stCard.add(map);

        }

        return infoListOn1stCard;

    }

    public List<ResidenceCommunityArticleOf1stBoardDto> get2ndTopicCardArticleListForMainPage() {

        return residenceCommunitySqlMapper.get2ndTopicCardArticleListForMainPage();

    }

    public List<Map<String, Object>> get2ndTopicCardArticleListAndInfoForMainPage() {

        List<Map<String, Object>> infoListOn2ndCard = new ArrayList<>();

        List<ResidenceCommunityArticleOf1stBoardDto> residenceCommunityArticleOf1stBoardDtoList 
        = residenceCommunitySqlMapper.get2ndTopicCardArticleListForMainPage();

        for (ResidenceCommunityArticleOf1stBoardDto residenceCommunityArticleOf1stBoardDto : residenceCommunityArticleOf1stBoardDtoList) {

            Map<String, Object> map = new HashMap<>();
            ResidenceCommunityBoardDto findBoardInfoById = residenceCommunitySqlMapper.findBoardInfo(1);
            int commentCount = residenceCommunitySqlMapper.totalCommentCountForArticleOn1stBoard(residenceCommunityArticleOf1stBoardDto.getId());
            map.put("findBoardInfoById", findBoardInfoById);
            map.put("commentCount", commentCount);
            map.put("residenceCommunityArticleOf1stBoardDto", residenceCommunityArticleOf1stBoardDto);
            infoListOn2ndCard.add(map);

        }

        return infoListOn2ndCard;

    }

    public List<ResidenceCommunityArticleOf1stBoardDto> get1stBoardArticleListForPage
    (String searchOption, String searchWord, int currentPage, int articleCountForPage) {

        return residenceCommunitySqlMapper.get1stBoardArticleListForPage
        (searchOption, searchWord, (currentPage - 1) * articleCountForPage, articleCountForPage);

    }

    public List<Map<String, Object>> getWriterInfoAndArticleInfoAboutArticleOn1stBoard
    (String searchOption, String searchWord, int currentPage, int articleCountForPage) {

        List<Map<String, Object>> infoListOn1stBoard = new ArrayList<>();

        List<ResidenceCommunityArticleOf1stBoardDto> residenceCommunityArticleOf1stBoardDtoList = 
        residenceCommunitySqlMapper.get1stBoardArticleListForPage
        (searchOption, searchWord, (currentPage - 1) * articleCountForPage, articleCountForPage);

        for (ResidenceCommunityArticleOf1stBoardDto residenceCommunityArticleOf1stBoardDto : residenceCommunityArticleOf1stBoardDtoList) {

            Map<String, Object> map = new HashMap<>();
            ResidenceCommunityUserDto residenceCommunityUserDto = 
            residenceCommunitySqlMapper.findUserInformationByUserId(residenceCommunityArticleOf1stBoardDto.getResidenceCommunityUserId());
            int commentCount = residenceCommunitySqlMapper.totalCommentCountForArticleOn1stBoard(residenceCommunityArticleOf1stBoardDto.getId());
            
            map.put("residenceCommunityUserDto", residenceCommunityUserDto);
            map.put("residenceCommunityArticleOfBoardDto", residenceCommunityArticleOf1stBoardDto);
            map.put("commentCount", commentCount);
            infoListOn1stBoard.add(map);

        }

        return infoListOn1stBoard;

    }

    public List<Map<String, Object>> getWriterInfoAndArticleInfoAboutArticleOn2ndBoard
    (String searchOption, String searchWord, int currentPage, int articleCountForPage) {

        List<Map<String, Object>> infoListOn2ndBoard = new ArrayList<>();

        List<ResidenceCommunityArticleOf2ndBoardDto> residenceCommunityArticleOf2ndBoardDtoList = 
        residenceCommunitySqlMapper.get2ndBoardArticleListForPage
        (searchOption, searchWord, (currentPage - 1) * articleCountForPage, articleCountForPage);

        for (ResidenceCommunityArticleOf2ndBoardDto residenceCommunityArticleOf2ndBoardDto : residenceCommunityArticleOf2ndBoardDtoList) {

            Map<String, Object> map = new HashMap<>();
            ResidenceCommunityUserDto residenceCommunityUserDto = 
            residenceCommunitySqlMapper.findUserInformationByUserId(residenceCommunityArticleOf2ndBoardDto.getResidenceCommunityUserId());
            int commentCount = residenceCommunitySqlMapper.totalCommentCountForArticleOn2ndBoard(residenceCommunityArticleOf2ndBoardDto.getId());
            
            map.put("residenceCommunityUserDto", residenceCommunityUserDto);
            map.put("residenceCommunityArticleOfBoardDto", residenceCommunityArticleOf2ndBoardDto);
            map.put("commentCount", commentCount);
            infoListOn2ndBoard.add(map);

        }

        return infoListOn2ndBoard;

    }

    public List<Map<String, Object>> getWriterInfoAndArticleInfoAboutArticleOn3rdBoard
    (String searchOption, String searchWord, int currentPage, int articleCountForPage) {

        List<Map<String, Object>> infoListOn3rdBoard = new ArrayList<>();

        List<ResidenceCommunityArticleOf3rdBoardDto> residenceCommunityArticleOf3rdBoardDtoList = 
        residenceCommunitySqlMapper.get3rdBoardArticleListForPage
        (searchOption, searchWord, (currentPage - 1) * articleCountForPage, articleCountForPage);

        for (ResidenceCommunityArticleOf3rdBoardDto residenceCommunityArticleOf3rdBoardDto : residenceCommunityArticleOf3rdBoardDtoList) {

            Map<String, Object> map = new HashMap<>();
            ResidenceCommunityUserDto residenceCommunityUserDto = 
            residenceCommunitySqlMapper.findUserInformationByUserId(residenceCommunityArticleOf3rdBoardDto.getResidenceCommunityUserId());
            int commentCount = residenceCommunitySqlMapper.totalCommentCountForArticleOn3rdBoard(residenceCommunityArticleOf3rdBoardDto.getId());
            
            map.put("residenceCommunityUserDto", residenceCommunityUserDto);
            map.put("residenceCommunityArticleOfBoardDto", residenceCommunityArticleOf3rdBoardDto);
            map.put("commentCount", commentCount);
            infoListOn3rdBoard.add(map);

        }

        return infoListOn3rdBoard;

    }

    public List<ResidenceCommunityArticleOf2ndBoardDto> get2ndBoardArticleListForPage
    (String searchOption, String searchWord, int currentPage, int articleCountForPage) {

        return residenceCommunitySqlMapper.get2ndBoardArticleListForPage
        (searchOption, searchWord, (currentPage - 1) * articleCountForPage, articleCountForPage);

    }

    public List<ResidenceCommunityArticleOf3rdBoardDto> get3rdBoardArticleListForPage
    (String searchOption, String searchWord, int currentPage, int articleCountForPage) {

        return residenceCommunitySqlMapper.get3rdBoardArticleListForPage
        (searchOption, searchWord, (currentPage - 1) * articleCountForPage, articleCountForPage);

    }

    public int getArticleCountOf1stBoard(String searchOption, String searchWord) {

        return residenceCommunitySqlMapper.getArticleCountOf1stBoard(searchOption, searchWord);

    }

    public int getArticleCountOf2ndBoard(String searchOption, String searchWord) {

        return residenceCommunitySqlMapper.getArticleCountOf2ndBoard(searchOption, searchWord);

    }

    public int getArticleCountOf3rdBoard(String searchOption, String searchWord) {

        return residenceCommunitySqlMapper.getArticleCountOf3rdBoard(searchOption, searchWord);

    }

    public void writeArticleOn1stBoard(ResidenceCommunityArticleOf1stBoardDto residenceCommunityArticleOf1stBoardDto) {

        residenceCommunitySqlMapper.writeArticleOn1stBoard(residenceCommunityArticleOf1stBoardDto);

    }

    public void writeArticleOn2ndBoard(ResidenceCommunityArticleOf2ndBoardDto residenceCommunityArticleOf2ndBoardDto) {

        residenceCommunitySqlMapper.writeArticleOn2ndBoard(residenceCommunityArticleOf2ndBoardDto);

    }

    public void writeArticleOn3rdBoard(ResidenceCommunityArticleOf3rdBoardDto residenceCommunityArticleOf3rdBoardDto) {

        residenceCommunitySqlMapper.writeArticleOn3rdBoard(residenceCommunityArticleOf3rdBoardDto);

    }

    public void writeLogAboutArticle(ResidenceCommunityAllArticleLogDto residenceCommunityAllArticleLogDto) {

        residenceCommunitySqlMapper.writeLogAboutArticle(residenceCommunityAllArticleLogDto);

    }

    public ResidenceCommunityArticleOf1stBoardDto getArticleFrom1stBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getArticleFrom1stBoardByArticleId(articleId);

    }
   
    public Map<String, Object> getWriterInfoAndArticleInfoFrom1stBoardByArticleId(int articleId) {

        Map<String, Object> infosAboutArticleOnBoard = new HashMap<>();

        ResidenceCommunityArticleOf1stBoardDto residenceCommunityArticleOf1stBoardDto = residenceCommunitySqlMapper.getArticleFrom1stBoardByArticleId(articleId);
        ResidenceCommunityUserDto residenceCommunityUserDto = residenceCommunitySqlMapper.findUserInformationByUserId(residenceCommunityArticleOf1stBoardDto.getResidenceCommunityUserId());
        int commentCount = residenceCommunitySqlMapper.totalCommentCountForArticleOn1stBoard(residenceCommunityArticleOf1stBoardDto.getId());
        
        infosAboutArticleOnBoard.put("residenceCommunityArticleOfBoardDto", residenceCommunityArticleOf1stBoardDto);
        infosAboutArticleOnBoard.put("residenceCommunityUserDto", residenceCommunityUserDto);
        infosAboutArticleOnBoard.put("commentCount", commentCount);

        return infosAboutArticleOnBoard;

    }

    public int totalCommentCountForArticleOn1stBoard(int articleId) {

        return residenceCommunitySqlMapper.totalCommentCountForArticleOn1stBoard(articleId);

    }

    public ResidenceCommunityArticleOf2ndBoardDto getArticleFrom2ndBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getArticleFrom2ndBoardByArticleId(articleId);

    }

    public Map<String, Object> getWriterInfoAndArticleInfoFrom2ndBoardByArticleId(int articleId) {

        Map<String, Object> infosAboutArticleOn2ndBoard = new HashMap<>();

        ResidenceCommunityArticleOf2ndBoardDto residenceCommunityArticleOf2ndBoardDto = residenceCommunitySqlMapper.getArticleFrom2ndBoardByArticleId(articleId);
        ResidenceCommunityUserDto residenceCommunityUserDto = residenceCommunitySqlMapper.findUserInformationByUserId(residenceCommunityArticleOf2ndBoardDto.getResidenceCommunityUserId());
        int commentCount = residenceCommunitySqlMapper.totalCommentCountForArticleOn2ndBoard(residenceCommunityArticleOf2ndBoardDto.getId());
        
        infosAboutArticleOn2ndBoard.put("residenceCommunityArticleOfBoardDto", residenceCommunityArticleOf2ndBoardDto);
        infosAboutArticleOn2ndBoard.put("residenceCommunityUserDto", residenceCommunityUserDto);
        infosAboutArticleOn2ndBoard.put("commentCount", commentCount);

        return infosAboutArticleOn2ndBoard;

    }

    public int totalCommentCountForArticleOn2ndBoard(int articleId) {

        return residenceCommunitySqlMapper.totalCommentCountForArticleOn2ndBoard(articleId);

    }

    public ResidenceCommunityArticleOf3rdBoardDto getArticleFrom3rdBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getArticleFrom3rdBoardByArticleId(articleId);

    }

    public Map<String, Object> getWriterInfoAndArticleInfoFrom3rdBoardByArticleId(int articleId) {

        Map<String, Object> infosAboutArticleOn3rdBoard = new HashMap<>();

        ResidenceCommunityArticleOf3rdBoardDto residenceCommunityArticleOf3rdBoardDto = residenceCommunitySqlMapper.getArticleFrom3rdBoardByArticleId(articleId);
        ResidenceCommunityUserDto residenceCommunityUserDto = residenceCommunitySqlMapper.findUserInformationByUserId(residenceCommunityArticleOf3rdBoardDto.getResidenceCommunityUserId());
        int commentCount = residenceCommunitySqlMapper.totalCommentCountForArticleOn3rdBoard(residenceCommunityArticleOf3rdBoardDto.getId());
        
        infosAboutArticleOn3rdBoard.put("residenceCommunityArticleOfBoardDto", residenceCommunityArticleOf3rdBoardDto);
        infosAboutArticleOn3rdBoard.put("residenceCommunityUserDto", residenceCommunityUserDto);
        infosAboutArticleOn3rdBoard.put("commentCount", commentCount);
        

        return infosAboutArticleOn3rdBoard;

    }

    public int totalCommentCountForArticleOn3rdBoard(int articleId) {

        return residenceCommunitySqlMapper.totalCommentCountForArticleOn3rdBoard(articleId);

    }

    public ResidenceCommunityArticleOf1stBoardDto getPreviousArticleOn1stBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getPreviousArticleOn1stBoardByArticleId(articleId);

    }

    public Map<String, Object> getWriterAndArticleInfosAboutPreviousArticleOn1stBoardByArticleId(int articleId) {

        Map<String, Object> infosAboutPreviousArticleOn1stBoard = new HashMap<>();

        ResidenceCommunityArticleOf1stBoardDto previousResidenceCommunityArticleOf1stBoardDto =  residenceCommunitySqlMapper.getPreviousArticleOn1stBoardByArticleId(articleId);

        infosAboutPreviousArticleOn1stBoard.put("previousResidenceCommunityArticleOfBoardDto", previousResidenceCommunityArticleOf1stBoardDto);

        if (previousResidenceCommunityArticleOf1stBoardDto != null) {

            ResidenceCommunityUserDto residenceCommunityUserDto = 
            residenceCommunitySqlMapper.findUserInformationByUserId(previousResidenceCommunityArticleOf1stBoardDto.getResidenceCommunityUserId());
            int commentCount = residenceCommunitySqlMapper.totalCommentCountForArticleOn1stBoard(previousResidenceCommunityArticleOf1stBoardDto.getId());

            infosAboutPreviousArticleOn1stBoard.put("residenceCommunityUserDto", residenceCommunityUserDto);
            infosAboutPreviousArticleOn1stBoard.put("commentCount", commentCount);

        } 

        return infosAboutPreviousArticleOn1stBoard;

    }

    public ResidenceCommunityArticleOf1stBoardDto getNextArticleOn1stBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getNextArticleOn1stBoardByArticleId(articleId);

    }

    public Map<String, Object> getWriterAndArticleInfosAboutNextArticleOn1stBoardByArticleId(int articleId) {

        Map<String, Object> infosAboutNextArticleOn1stBoard = new HashMap<>();

        ResidenceCommunityArticleOf1stBoardDto nextResidenceCommunityArticleOf1stBoardDto = residenceCommunitySqlMapper.getNextArticleOn1stBoardByArticleId(articleId);

        System.out.println("testNull = " + nextResidenceCommunityArticleOf1stBoardDto);

        infosAboutNextArticleOn1stBoard.put("nextResidenceCommunityArticleOfBoardDto", nextResidenceCommunityArticleOf1stBoardDto);

        if (nextResidenceCommunityArticleOf1stBoardDto != null) {

            ResidenceCommunityUserDto residenceCommunityUserDto = 
            residenceCommunitySqlMapper.findUserInformationByUserId(nextResidenceCommunityArticleOf1stBoardDto.getResidenceCommunityUserId());
            int commentCount = residenceCommunitySqlMapper.totalCommentCountForArticleOn1stBoard(nextResidenceCommunityArticleOf1stBoardDto.getId());

            infosAboutNextArticleOn1stBoard.put("residenceCommunityUserDto", residenceCommunityUserDto);
            infosAboutNextArticleOn1stBoard.put("commentCount", commentCount);

        } 

        return infosAboutNextArticleOn1stBoard;

    }

    public ResidenceCommunityArticleOf2ndBoardDto getPreviousArticleOn2ndBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getPreviousArticleOn2ndBoardByArticleId(articleId);

    }

    public Map<String, Object> getWriterAndArticleInfosAboutPreviousArticleOn2ndBoardByArticleId(int articleId) {

        Map<String, Object> infosAboutPreviousArticleOn2ndBoard = new HashMap<>();

        ResidenceCommunityArticleOf2ndBoardDto previousResidenceCommunityArticleOf2ndBoardDto =  residenceCommunitySqlMapper.getPreviousArticleOn2ndBoardByArticleId(articleId);

        infosAboutPreviousArticleOn2ndBoard.put("previousResidenceCommunityArticleOfBoardDto", previousResidenceCommunityArticleOf2ndBoardDto);

        if (previousResidenceCommunityArticleOf2ndBoardDto != null) {

            ResidenceCommunityUserDto residenceCommunityUserDto = 
            residenceCommunitySqlMapper.findUserInformationByUserId(previousResidenceCommunityArticleOf2ndBoardDto.getResidenceCommunityUserId());
            int commentCount = residenceCommunitySqlMapper.totalCommentCountForArticleOn2ndBoard(previousResidenceCommunityArticleOf2ndBoardDto.getId());

            infosAboutPreviousArticleOn2ndBoard.put("residenceCommunityUserDto", residenceCommunityUserDto);
            infosAboutPreviousArticleOn2ndBoard.put("commentCount", commentCount);

        } 

        return infosAboutPreviousArticleOn2ndBoard;

    }

    public ResidenceCommunityArticleOf2ndBoardDto getNextArticleOn2ndBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getNextArticleOn2ndBoardByArticleId(articleId);

    }

    public Map<String, Object> getWriterAndArticleInfosAboutNextArticleOn2ndBoardByArticleId(int articleId) {

        Map<String, Object> infosAboutNextArticleOn2ndBoard = new HashMap<>();

        ResidenceCommunityArticleOf2ndBoardDto nextResidenceCommunityArticleOf2ndBoardDto = residenceCommunitySqlMapper.getNextArticleOn2ndBoardByArticleId(articleId);

        infosAboutNextArticleOn2ndBoard.put("nextResidenceCommunityArticleOfBoardDto", nextResidenceCommunityArticleOf2ndBoardDto);

        if (nextResidenceCommunityArticleOf2ndBoardDto != null) {

            ResidenceCommunityUserDto residenceCommunityUserDto = 
            residenceCommunitySqlMapper.findUserInformationByUserId(nextResidenceCommunityArticleOf2ndBoardDto.getResidenceCommunityUserId());
            int commentCount = residenceCommunitySqlMapper.totalCommentCountForArticleOn2ndBoard(nextResidenceCommunityArticleOf2ndBoardDto.getId());

            infosAboutNextArticleOn2ndBoard.put("residenceCommunityUserDto", residenceCommunityUserDto);
            infosAboutNextArticleOn2ndBoard.put("commentCount", commentCount);

        } 

        return infosAboutNextArticleOn2ndBoard;

    }

    public ResidenceCommunityArticleOf3rdBoardDto getPreviousArticleOn3rdBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getPreviousArticleOn3rdBoardByArticleId(articleId);

    }

    public Map<String, Object> getWriterAndArticleInfosAboutPreviousArticleOn3rdBoardByArticleId(int articleId) {

        Map<String, Object> infosAboutPreviousArticleOn3rdBoard = new HashMap<>();

        ResidenceCommunityArticleOf3rdBoardDto previousResidenceCommunityArticleOf3rdBoardDto =  residenceCommunitySqlMapper.getPreviousArticleOn3rdBoardByArticleId(articleId);

        infosAboutPreviousArticleOn3rdBoard.put("previousResidenceCommunityArticleOfBoardDto", previousResidenceCommunityArticleOf3rdBoardDto);

        if (previousResidenceCommunityArticleOf3rdBoardDto != null) {

            ResidenceCommunityUserDto residenceCommunityUserDto = 
            residenceCommunitySqlMapper.findUserInformationByUserId(previousResidenceCommunityArticleOf3rdBoardDto.getResidenceCommunityUserId());
            int commentCount = residenceCommunitySqlMapper.totalCommentCountForArticleOn3rdBoard(previousResidenceCommunityArticleOf3rdBoardDto.getId());

            infosAboutPreviousArticleOn3rdBoard.put("residenceCommunityUserDto", residenceCommunityUserDto);
            infosAboutPreviousArticleOn3rdBoard.put("commentCount", commentCount);


        } 

        return infosAboutPreviousArticleOn3rdBoard;

    }

    public ResidenceCommunityArticleOf3rdBoardDto getNextArticleOn3rdBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getNextArticleOn3rdBoardByArticleId(articleId);

    }
    
    public Map<String, Object> getWriterAndArticleInfosAboutNextArticleOn3rdBoardByArticleId(int articleId) {

        Map<String, Object> infosAboutNextArticleOn3rdBoard = new HashMap<>();

        ResidenceCommunityArticleOf3rdBoardDto nextResidenceCommunityArticleOf3rdBoardDto = residenceCommunitySqlMapper.getNextArticleOn3rdBoardByArticleId(articleId);

        infosAboutNextArticleOn3rdBoard.put("nextResidenceCommunityArticleOfBoardDto", nextResidenceCommunityArticleOf3rdBoardDto);

        if (nextResidenceCommunityArticleOf3rdBoardDto != null) {

            ResidenceCommunityUserDto residenceCommunityUserDto = 
            residenceCommunitySqlMapper.findUserInformationByUserId(nextResidenceCommunityArticleOf3rdBoardDto.getResidenceCommunityUserId());
            int commentCount = residenceCommunitySqlMapper.totalCommentCountForArticleOn3rdBoard(nextResidenceCommunityArticleOf3rdBoardDto.getId());

            infosAboutNextArticleOn3rdBoard.put("residenceCommunityUserDto", residenceCommunityUserDto);
            infosAboutNextArticleOn3rdBoard.put("commentCount", commentCount);

        } 

        return infosAboutNextArticleOn3rdBoard;

    }

    public void editArticleOn1stBoardByArticleId(ResidenceCommunityArticleOf1stBoardDto residenceCommunityArticleOf1stBoardDto) {

        residenceCommunitySqlMapper.editArticleOn1stBoardByArticleId(residenceCommunityArticleOf1stBoardDto);

    }

    public void editArticleOn2ndBoardByArticleId(ResidenceCommunityArticleOf2ndBoardDto residenceCommunityArticleOf2ndBoardDto) {

        residenceCommunitySqlMapper.editArticleOn2ndBoardByArticleId(residenceCommunityArticleOf2ndBoardDto);

    }

    public void editArticleOn3rdBoardByArticleId(ResidenceCommunityArticleOf3rdBoardDto residenceCommunityArticleOf3rdBoardDto) {

        residenceCommunitySqlMapper.editArticleOn3rdBoardByArticleId(residenceCommunityArticleOf3rdBoardDto);

    }

    public void deleteArticleOn1stBoardByArticleId(int articleId) {

        residenceCommunitySqlMapper.deleteArticleOn1stBoardByArticleId(articleId);

    }

    public void deleteArticleOn2ndBoardByArticleId(int articleId) {

        residenceCommunitySqlMapper.deleteArticleOn2ndBoardByArticleId(articleId);

    }

    public void deleteArticleOn3rdBoardByArticleId(int articleId) {

        residenceCommunitySqlMapper.deleteArticleOn3rdBoardByArticleId(articleId);

    }

    public void writeCommentOnArticleOn1stBoard(ResidenceCommunityCommentOf1stBoardDto residenceCommunityCommentOf1stBoardDto) {

        residenceCommunitySqlMapper.writeCommentOnArticleOn1stBoard(residenceCommunityCommentOf1stBoardDto);

    }

    public void writeCommentOnArticleOn2ndBoard(ResidenceCommunityCommentOf2ndBoardDto residenceCommunityCommentOf2ndBoardDto) {

        residenceCommunitySqlMapper.writeCommentOnArticleOn2ndBoard(residenceCommunityCommentOf2ndBoardDto);

    }

    public void writeCommentOnArticleOn3rdBoard(ResidenceCommunityCommentOf3rdBoardDto residenceCommunityCommentOf3rdBoardDto) {

        residenceCommunitySqlMapper.writeCommentOnArticleOn3rdBoard(residenceCommunityCommentOf3rdBoardDto);

    }

    public void writeLogAboutCommentOnArticle(ResidenceCommunityAllCommentOnArticleLogDto residenceCommunityAllCommentOnArticleLogDto) {

        residenceCommunitySqlMapper.writeLogAboutCommentOnArticle(residenceCommunityAllCommentOnArticleLogDto);

    }
    
    public int checkUserOrderOfCommentExistsOn1stBoard(int articleId) {
        
        return residenceCommunitySqlMapper.checkUserOrderOfCommentExistsOn1stBoard(articleId);
        
    }
    
    public int checkMyUserOrderOfCommentExistsOn1stBoard(int articleId, int userId) {
        
        return residenceCommunitySqlMapper.checkMyUserOrderOfCommentExistsOn1stBoard(articleId, userId);
        
    }
    
    public int findMaxUserOrderOfCommentIdOn1stArticle(int articleId) {
        
        return residenceCommunitySqlMapper.findMaxUserOrderOfCommentIdOn1stArticle(articleId);
        
    }
    
    public void createNewCommentUserOrderIdAndWriteUserOrderLogOn1stArticle
    (ResidenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto residenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto) {
        
        residenceCommunitySqlMapper.createNewCommentUserOrderIdAndWriteUserOrderLogOn1stArticle(residenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto);
        
    }
    
    public int findMyUserOrderOfCommentIdOn1stArticle(int articleId, int userId) {
        
        return residenceCommunitySqlMapper.findMyUserOrderOfCommentIdOn1stArticle(articleId, userId);
        
    }
    
    public void useMyCommentUserOrderIdAndWriteUserOrderLogOn1stArticle
    (ResidenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto residenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto) {
        
        residenceCommunitySqlMapper.useMyCommentUserOrderIdAndWriteUserOrderLogOn1stArticle(residenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto);
        
    }

    public int checkUserOrderOfCommentExistsOn2ndBoard(int articleId) {
        
        return residenceCommunitySqlMapper.checkUserOrderOfCommentExistsOn2ndBoard(articleId);
        
    }
    
    public int checkMyUserOrderOfCommentExistsOn2ndBoard(int articleId, int userId) {
        
        return residenceCommunitySqlMapper.checkMyUserOrderOfCommentExistsOn2ndBoard(articleId, userId);
        
    }
    
    public int findMaxUserOrderOfCommentIdOn2ndArticle(int articleId) {
        
        return residenceCommunitySqlMapper.findMaxUserOrderOfCommentIdOn2ndArticle(articleId);
        
    }
    
    public void createNewCommentUserOrderIdAndWriteUserOrderLogOn2ndArticle
    (ResidenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto residenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto) {
        
        residenceCommunitySqlMapper.createNewCommentUserOrderIdAndWriteUserOrderLogOn2ndArticle(residenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto);
        
    }
    
    public int findMyUserOrderOfCommentIdOn2ndArticle(int articleId, int userId) {
        
        return residenceCommunitySqlMapper.findMyUserOrderOfCommentIdOn2ndArticle(articleId, userId);
        
    }
    
    public void useMyCommentUserOrderIdAndWriteUserOrderLogOn2ndArticle
    (ResidenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto residenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto) {
        
        residenceCommunitySqlMapper.useMyCommentUserOrderIdAndWriteUserOrderLogOn2ndArticle(residenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto);
        
    }
    
    public int checkUserOrderOfCommentExistsOn3rdBoard(int articleId) {
        
        return residenceCommunitySqlMapper.checkUserOrderOfCommentExistsOn3rdBoard(articleId);
        
    }
    
    public int checkMyUserOrderOfCommentExistsOn3rdBoard(int articleId, int userId) {
        
        return residenceCommunitySqlMapper.checkMyUserOrderOfCommentExistsOn3rdBoard(articleId, userId);
        
    }
    
    public int findMaxUserOrderOfCommentIdOn3rdArticle(int articleId) {
        
        return residenceCommunitySqlMapper.findMaxUserOrderOfCommentIdOn3rdArticle(articleId);
        
    }
    
    public void createNewCommentUserOrderIdAndWriteUserOrderLogOn3rdArticle
    (ResidenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto residenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto) {
        
        residenceCommunitySqlMapper.createNewCommentUserOrderIdAndWriteUserOrderLogOn3rdArticle(residenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto);
        
    }
    
    public int findMyUserOrderOfCommentIdOn3rdArticle(int articleId, int userId) {
        
        return residenceCommunitySqlMapper.findMyUserOrderOfCommentIdOn3rdArticle(articleId, userId);
        
    }
    
    public void useMyCommentUserOrderIdAndWriteUserOrderLogOn3rdArticle
    (ResidenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto residenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto) {
        
        residenceCommunitySqlMapper.useMyCommentUserOrderIdAndWriteUserOrderLogOn3rdArticle(residenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto);
        
    }

    public void updateCommentOfCommentIdOnArticleOn1stBoardWhenItIsMainComment(int id) {

        residenceCommunitySqlMapper.updateCommentOfCommentIdOnArticleOn1stBoardWhenItIsMainComment(id);

    }

    public void updateCommentOfCommentIdOnArticleOn1stBoardWhenItIsCommentOfComment(int id, int commentId) {

        residenceCommunitySqlMapper.updateCommentOfCommentIdOnArticleOn1stBoardWhenItIsCommentOfComment(id, commentId);

    }

    public void updateCommentOfCommentIdOnArticleOn2ndBoardWhenItIsMainComment(int id) {

        residenceCommunitySqlMapper.updateCommentOfCommentIdOnArticleOn2ndBoardWhenItIsMainComment(id);

    }

    public void updateCommentOfCommentIdOnArticleOn2ndBoardWhenItIsCommentOfComment(int id, int commentId) {

        residenceCommunitySqlMapper.updateCommentOfCommentIdOnArticleOn2ndBoardWhenItIsCommentOfComment(id, commentId);

    }

    
    public void updateCommentOfCommentIdOnArticleOn3rdBoardWhenItIsMainComment(int id) {

        residenceCommunitySqlMapper.updateCommentOfCommentIdOnArticleOn3rdBoardWhenItIsMainComment(id);

    }

    public void updateCommentOfCommentIdOnArticleOn3rdBoardWhenItIsCommentOfComment(int id, int commentId) {

        residenceCommunitySqlMapper.updateCommentOfCommentIdOnArticleOn3rdBoardWhenItIsCommentOfComment(id, commentId);

    }

    public List<ResidenceCommunityCommentOf1stBoardDto> get1stBoardCommentListOnArticle(int articleId) {

        return residenceCommunitySqlMapper.get1stBoardCommentListOnArticle(articleId);

    }

    public List<Map<String, Object>> get1stBoardCommentInfoAndWriterInfoListOnArticle(int articleId) {

        List<Map<String, Object>> infosAboutCommentListOn1stBoard = new ArrayList<>();

        List<ResidenceCommunityCommentOf1stBoardDto> ResidenceCommunityCommentOf1stBoardDtoList = residenceCommunitySqlMapper.get1stBoardCommentListOnArticle(articleId);

        for (ResidenceCommunityCommentOf1stBoardDto residenceCommunityCommentOf1stBoardDto : ResidenceCommunityCommentOf1stBoardDtoList) {

            Map<String, Object> map = new HashMap<>();
            ResidenceCommunityUserDto residenceCommunityUserDto = 
            residenceCommunitySqlMapper.findUserInformationByUserId(residenceCommunityCommentOf1stBoardDto.getResidenceCommunityUserId());
            int userOrderOfCommentOn1stBoard 
            = residenceCommunitySqlMapper.findMyUserOrderOfCommentIdOn1stArticle(articleId, residenceCommunityCommentOf1stBoardDto.getResidenceCommunityUserId());
            
            map.put("residenceCommunityCommentOfBoardDto", residenceCommunityCommentOf1stBoardDto);
            map.put("residenceCommunityUserDto", residenceCommunityUserDto);
            map.put("userOrderOfCommentOnBoard", userOrderOfCommentOn1stBoard);
            infosAboutCommentListOn1stBoard.add(map);

        }

        return infosAboutCommentListOn1stBoard;

    }

    public List<ResidenceCommunityCommentOf2ndBoardDto> get2ndBoardCommentListOnArticle(int articleId) {

        return residenceCommunitySqlMapper.get2ndBoardCommentListOnArticle(articleId);

    }

    public List<Map<String, Object>> get2ndBoardCommentInfoAndWriterInfoListOnArticle(int articleId) {

        List<Map<String, Object>> infosAboutCommentListOn2ndBoard = new ArrayList<>();

        List<ResidenceCommunityCommentOf2ndBoardDto> ResidenceCommunityCommentOf2ndBoardDtoList = residenceCommunitySqlMapper.get2ndBoardCommentListOnArticle(articleId);

        for (ResidenceCommunityCommentOf2ndBoardDto residenceCommunityCommentOf2ndBoardDto : ResidenceCommunityCommentOf2ndBoardDtoList) {

            Map<String, Object> map = new HashMap<>();
            ResidenceCommunityUserDto residenceCommunityUserDto = 
            residenceCommunitySqlMapper.findUserInformationByUserId(residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityUserId());
            int userOrderOfCommentOn2ndBoard 
            = residenceCommunitySqlMapper.findMyUserOrderOfCommentIdOn2ndArticle(articleId, residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityUserId());
            
            map.put("residenceCommunityCommentOfBoardDto", residenceCommunityCommentOf2ndBoardDto);
            map.put("residenceCommunityUserDto", residenceCommunityUserDto);
            map.put("userOrderOfCommentOnBoard", userOrderOfCommentOn2ndBoard);
            infosAboutCommentListOn2ndBoard.add(map);

        }

        return infosAboutCommentListOn2ndBoard;

    }

    public List<ResidenceCommunityCommentOf3rdBoardDto> get3rdBoardCommentListOnArticle(int articleId) {

        return residenceCommunitySqlMapper.get3rdBoardCommentListOnArticle(articleId);

    }

    public List<Map<String, Object>> get3rdBoardCommentInfoAndWriterInfoListOnArticle(int articleId) {

        List<Map<String, Object>> infosAboutCommentListOn3rdBoard = new ArrayList<>();

        List<ResidenceCommunityCommentOf3rdBoardDto> ResidenceCommunityCommentOf3rdBoardDtoList = residenceCommunitySqlMapper.get3rdBoardCommentListOnArticle(articleId);

        for (ResidenceCommunityCommentOf3rdBoardDto residenceCommunityCommentOf3rdBoardDto : ResidenceCommunityCommentOf3rdBoardDtoList) {

            Map<String, Object> map = new HashMap<>();
            ResidenceCommunityUserDto residenceCommunityUserDto = 
            residenceCommunitySqlMapper.findUserInformationByUserId(residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityUserId());
            int userOrderOfCommentOn3rdBoard 
            = residenceCommunitySqlMapper.findMyUserOrderOfCommentIdOn3rdArticle(articleId, residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityUserId());
            
            map.put("residenceCommunityCommentOfBoardDto", residenceCommunityCommentOf3rdBoardDto);
            map.put("residenceCommunityUserDto", residenceCommunityUserDto);
            map.put("userOrderOfCommentOnBoard", userOrderOfCommentOn3rdBoard);
            infosAboutCommentListOn3rdBoard.add(map);

        }

        return infosAboutCommentListOn3rdBoard;

    }

    public ResidenceCommunityCommentOf1stBoardDto getCommentDtoOn1stBoardByBoardIdAndArticleIdAndCommentId(int articleId, int commentId) {

        return residenceCommunitySqlMapper.getCommentDtoOn1stBoardByBoardIdAndArticleIdAndCommentId(articleId, commentId);

    }
    
    public Map<String, Object> getInfosAbotCommentOn1stBoardByBoardIdAndArticleIdAndCommentId(int articleId, int commentId) {
        
        Map<String, Object> map = new HashMap<>();
        
        ResidenceCommunityCommentOf1stBoardDto residenceCommunityCommentOf1stBoardDto = 
        residenceCommunitySqlMapper.getCommentDtoOn1stBoardByBoardIdAndArticleIdAndCommentId(articleId, commentId);
        
        ResidenceCommunityUserDto residenceCommunityUserDto = 
        residenceCommunitySqlMapper.findUserInformationByUserId(residenceCommunityCommentOf1stBoardDto.getResidenceCommunityUserId());
        
        map.put("residenceCommunityCommentOfBoardDto", residenceCommunityCommentOf1stBoardDto);
        map.put("residenceCommunityUserDto", residenceCommunityUserDto);
        
        return map;
        
    }

    public ResidenceCommunityCommentOf2ndBoardDto getCommentDtoOn2ndBoardByBoardIdAndArticleIdAndCommentId(int articleId, int commentId) {

        return residenceCommunitySqlMapper.getCommentDtoOn2ndBoardByBoardIdAndArticleIdAndCommentId(articleId, commentId);

    }
    
    public Map<String, Object> getInfosAbotCommentOn2ndBoardByBoardIdAndArticleIdAndCommentId(int articleId, int commentId) {
        
        Map<String, Object> map = new HashMap<>();
        
        ResidenceCommunityCommentOf2ndBoardDto residenceCommunityCommentOf2ndBoardDto = 
        residenceCommunitySqlMapper.getCommentDtoOn2ndBoardByBoardIdAndArticleIdAndCommentId(articleId, commentId);
        
        ResidenceCommunityUserDto residenceCommunityUserDto = 
        residenceCommunitySqlMapper.findUserInformationByUserId(residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityUserId());
        
        map.put("residenceCommunityCommentOfBoardDto", residenceCommunityCommentOf2ndBoardDto);
        map.put("residenceCommunityUserDto", residenceCommunityUserDto);
        
        return map;
        
    }

    public ResidenceCommunityCommentOf3rdBoardDto getCommentDtoOn3rdBoardByBoardIdAndArticleIdAndCommentId(int articleId, int commentId) {

        return residenceCommunitySqlMapper.getCommentDtoOn3rdBoardByBoardIdAndArticleIdAndCommentId(articleId, commentId);

    }
    
   public Map<String, Object> getInfosAbotCommentOn3rdBoardByBoardIdAndArticleIdAndCommentId(int articleId, int commentId) {
        
        Map<String, Object> map = new HashMap<>();
        
        ResidenceCommunityCommentOf3rdBoardDto residenceCommunityCommentOf3rdBoardDto = 
        residenceCommunitySqlMapper.getCommentDtoOn3rdBoardByBoardIdAndArticleIdAndCommentId(articleId, commentId);
        
        ResidenceCommunityUserDto residenceCommunityUserDto = 
        residenceCommunitySqlMapper.findUserInformationByUserId(residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityUserId());
        
        map.put("residenceCommunityCommentOfBoardDto", residenceCommunityCommentOf3rdBoardDto);
        map.put("residenceCommunityUserDto", residenceCommunityUserDto);
        
        return map;
        
    }

    public void editCommentContentOnArticleByCommentIdOn1stBoard(ResidenceCommunityCommentOf1stBoardDto residenceCommunityCommentOf1stBoardDto) {

        residenceCommunitySqlMapper.editCommentContentOnArticleByCommentIdOn1stBoard(residenceCommunityCommentOf1stBoardDto);

    }

    public void editCommentContentOnArticleByCommentIdOn2ndBoard(ResidenceCommunityCommentOf2ndBoardDto residenceCommunityCommentOf2ndBoardDto) {

        residenceCommunitySqlMapper.editCommentContentOnArticleByCommentIdOn2ndBoard(residenceCommunityCommentOf2ndBoardDto);

    }

    public void editCommentContentOnArticleByCommentIdOn3rdBoard(ResidenceCommunityCommentOf3rdBoardDto residenceCommunityCommentOf3rdBoardDto) {

        residenceCommunitySqlMapper.editCommentContentOnArticleByCommentIdOn3rdBoard(residenceCommunityCommentOf3rdBoardDto);

    }

    public void deleteCommentOnArticleOn1stBoard(int commentId) {

        residenceCommunitySqlMapper.deleteCommentOnArticleOn1stBoard(commentId);

    }

    public void deleteCommentOnArticleOn2ndBoard(int commentId) {

        residenceCommunitySqlMapper.deleteCommentOnArticleOn2ndBoard(commentId);

    }

    public void deleteCommentOnArticleOn3rdBoard(int commentId) {

        residenceCommunitySqlMapper.deleteCommentOnArticleOn3rdBoard(commentId);

    }

    public void deleteMyResidenceCommunityUserInformation(int residenceStudentId) {

        residenceCommunitySqlMapper.deleteMyResidenceCommunityUserInformation(residenceStudentId);

    }

    public void deactivateResidenceCommunityMemberCondition(int userId) {

        residenceCommunitySqlMapper.deactivateResidenceCommunityMemberCondition(userId);

    }

}

// [ explanations ]

//
