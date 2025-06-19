package com.choongang.univ.residence.community.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.residence.community.dto.ResidenceCommunityAllArticleLogDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityAllCommentOnArticleLogDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleIdAndUserNicknameOn1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleIdAndUserNicknameOn2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleIdAndUserNicknameOn3rdBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf3rdBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOf1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOf2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOf3rdBoardDto;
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

        log.info(infoListOn1stCard.toString());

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
    (String searchOption, String searchWord, int startingPointOfArticleId, int articleCountForPage) {

        List<Map<String, Object>> infoListOn1stBoard = new ArrayList<>();

        List<ResidenceCommunityArticleOf1stBoardDto> residenceCommunityArticleOf1stBoardDtoList = 
        residenceCommunitySqlMapper.get1stBoardArticleListForPage
        (searchOption, searchWord, startingPointOfArticleId, articleCountForPage);

        for(ResidenceCommunityArticleOf1stBoardDto residenceCommunityArticleOf1stBoardDto : residenceCommunityArticleOf1stBoardDtoList) {

            Map<String, Object> map = new HashMap<>();
            ResidenceCommunityUserDto residenceCommunityUserDto = 
            residenceCommunitySqlMapper.findUserInformationByUserId(residenceCommunityArticleOf1stBoardDto.getResidenceCommunityUserId());
            map.put("residenceCommunityUserDto", residenceCommunityUserDto);
            map.put("residenceCommunityArticleOf1stBoardDto", residenceCommunityArticleOf1stBoardDto);
            infoListOn1stBoard.add(map);

        }

        return infoListOn1stBoard;

    }

    public List<Map<String, Object>> getWriterInfoAndArticleInfoAboutArticleOn2ndBoard
    (String searchOption, String searchWord, int startingPointOfArticleId, int articleCountForPage) {

        List<Map<String, Object>> infoListOn2ndBoard = new ArrayList<>();

        List<ResidenceCommunityArticleOf2ndBoardDto> residenceCommunityArticleOf2ndBoardDtoList = 
        residenceCommunitySqlMapper.get2ndBoardArticleListForPage
        (searchOption, searchWord, startingPointOfArticleId, articleCountForPage);

        for(ResidenceCommunityArticleOf2ndBoardDto residenceCommunityArticleOf2ndBoardDto : residenceCommunityArticleOf2ndBoardDtoList) {

            Map<String, Object> map = new HashMap<>();
            ResidenceCommunityUserDto residenceCommunityUserDto = 
            residenceCommunitySqlMapper.findUserInformationByUserId(residenceCommunityArticleOf2ndBoardDto.getResidenceCommunityUserId());
            map.put("residenceCommunityUserDto", residenceCommunityUserDto);
            map.put("residenceCommunityArticleOf2ndBoardDto", residenceCommunityArticleOf2ndBoardDto);
            infoListOn2ndBoard.add(map);

        }

        return infoListOn2ndBoard;

    }

    public List<Map<String, Object>> getWriterInfoAndArticleInfoAboutArticleOn3rdBoard
    (String searchOption, String searchWord, int startingPointOfArticleId, int articleCountForPage) {

        List<Map<String, Object>> infoListOn3rdBoard = new ArrayList<>();

        List<ResidenceCommunityArticleOf3rdBoardDto> residenceCommunityArticleOf3rdBoardDtoList = 
        residenceCommunitySqlMapper.get3rdBoardArticleListForPage
        (searchOption, searchWord, startingPointOfArticleId, articleCountForPage);

        for(ResidenceCommunityArticleOf3rdBoardDto residenceCommunityArticleOf3rdBoardDto : residenceCommunityArticleOf3rdBoardDtoList) {

            Map<String, Object> map = new HashMap<>();
            ResidenceCommunityUserDto residenceCommunityUserDto = 
            residenceCommunitySqlMapper.findUserInformationByUserId(residenceCommunityArticleOf3rdBoardDto.getResidenceCommunityUserId());
            map.put("residenceCommunityUserDto", residenceCommunityUserDto);
            map.put("residenceCommunityArticleOf3rdBoardDto", residenceCommunityArticleOf3rdBoardDto);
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

    public ResidenceCommunityArticleOf2ndBoardDto getArticleFrom2ndBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getArticleFrom2ndBoardByArticleId(articleId);

    }

    public ResidenceCommunityArticleOf3rdBoardDto getArticleFrom3rdBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getArticleFrom3rdBoardByArticleId(articleId);

    }

    public ResidenceCommunityArticleOf1stBoardDto getPreviousArticleOn1stBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getPreviousArticleOn1stBoardByArticleId(articleId);

    }

    public ResidenceCommunityArticleOf1stBoardDto getNextArticleOn1stBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getNextArticleOn1stBoardByArticleId(articleId);

    }

    public ResidenceCommunityArticleOf2ndBoardDto getPreviousArticleOn2ndBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getPreviousArticleOn2ndBoardByArticleId(articleId);

    }

    public ResidenceCommunityArticleOf2ndBoardDto getNextArticleOn2ndBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getNextArticleOn2ndBoardByArticleId(articleId);

    }

    public ResidenceCommunityArticleOf3rdBoardDto getPreviousArticleOn3rdBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getPreviousArticleOn3rdBoardByArticleId(articleId);

    }

    public ResidenceCommunityArticleOf3rdBoardDto getNextArticleOn3rdBoardByArticleId(int articleId) {

        return residenceCommunitySqlMapper.getNextArticleOn3rdBoardByArticleId(articleId);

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

    public List<ResidenceCommunityCommentOf2ndBoardDto> get2ndBoardCommentListOnArticle(int articleId) {

        return residenceCommunitySqlMapper.get2ndBoardCommentListOnArticle(articleId);

    }

    public List<ResidenceCommunityCommentOf3rdBoardDto> get3rdBoardCommentListOnArticle(int articleId) {

        return residenceCommunitySqlMapper.get3rdBoardCommentListOnArticle(articleId);

    }

    public ResidenceCommunityCommentOf1stBoardDto getCommentDtoOn1stBoardByBoardIdAndArticleIdAndCommentId(int articleId, int commentId) {

        return residenceCommunitySqlMapper.getCommentDtoOn1stBoardByBoardIdAndArticleIdAndCommentId(articleId, commentId);

    }

    public ResidenceCommunityCommentOf2ndBoardDto getCommentDtoOn2ndBoardByBoardIdAndArticleIdAndCommentId(int articleId, int commentId) {

        return residenceCommunitySqlMapper.getCommentDtoOn2ndBoardByBoardIdAndArticleIdAndCommentId(articleId, commentId);

    }

    public ResidenceCommunityCommentOf3rdBoardDto getCommentDtoOn3rdBoardByBoardIdAndArticleIdAndCommentId(int articleId, int commentId) {

        return residenceCommunitySqlMapper.getCommentDtoOn3rdBoardByBoardIdAndArticleIdAndCommentId(articleId, commentId);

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
