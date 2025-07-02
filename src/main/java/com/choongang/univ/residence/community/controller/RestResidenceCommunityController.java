package com.choongang.univ.residence.community.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.portal.dto.StudentDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityAllArticleLogDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityAllCommentOnArticleLogDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf3rdBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOf1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOf2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOf3rdBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityUserDto;
import com.choongang.univ.residence.community.service.ResidenceCommunityService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("rest/residence/community")
public class RestResidenceCommunityController {

    @Autowired
    private ResidenceCommunityService residenceCommunityService;

    @RequestMapping("registerResidenceCommunityUserProcess")
    public Map<String, Object> registerResidenceCommunityUserProcess(
    @RequestParam("residenceStudentId") int residenceStudentId,
    @RequestParam("nickname") String nickname,
    @RequestParam(value = "profileImage", required = false) String profileImage,
    @RequestParam("profileIntroduction") String profileIntroduction) {

        ResidenceCommunityUserDto residenceCommunityUserDto = new ResidenceCommunityUserDto();

        residenceCommunityUserDto.setResidenceStudentId(residenceStudentId);
        residenceCommunityUserDto.setNickname(nickname);
        residenceCommunityUserDto.setProfileImage(profileImage);
        residenceCommunityUserDto.setProfileIntroduction(profileIntroduction);

        residenceCommunityService.registerResidenceCommunityUserAndInsertUserInformation(residenceCommunityUserDto);
        residenceCommunityService.activateResidenceCommunityMemberCondition(residenceStudentId);

        Map<String, Object> map = new HashMap<>();

        map.put("result", "successed");

        return map;

    }
    
    @RequestMapping("setMyResidenceCommunityUserSession")
    public Map<String, Object> setMyResidenceCommunityUserSession(HttpSession session) {
        
        Map<String, Object> map = new HashMap<>();
        
        int accessPermitted = 0;
        int registerPermitted = 0;
        
        if (session != null) {

            if (session.getAttribute("studentLoginInfo") != null) {

                StudentDto sessionStudentDto = (StudentDto)session.getAttribute("studentLoginInfo");

                if (residenceCommunityService.checkUserIdForResidenceCommunity(sessionStudentDto.getId()) == 0) {

                    int registerCondition = 0;

                    if (residenceCommunityService.checkRegisterConditionForUnivId(sessionStudentDto.getId()) >= 1) {

                        registerCondition = 1;

                    }

                    residenceCommunityService.residenceCommunityUserInfoSettings(sessionStudentDto.getId(), registerCondition);

                }

                accessPermitted = residenceCommunityService.checkResidenceCommunityUser(sessionStudentDto.getId());
                registerPermitted = residenceCommunityService.checkConditionAboutCommunityRegister(sessionStudentDto.getId());

                if (accessPermitted == 1) {
                    
                    map.put("result", sessionStudentDto);

                } else {
                    
                    map.put("result", null);
                    
                }

            } else {
                
                map.put("result", null);
                
            }

        } else {
            
            map.put("result", null);
            
        }
        
        
        
        return map;
        
        
    }
    
    @RequestMapping("getResidenceCommunityUserInformationsByUserId")
    public Map<String, Object> getResidenceCommunityUserInformationsByUserId() {
        
        Map<String, Object> map = new HashMap();
        
        return map;
        
    }

    @RequestMapping("editMyProfileProcess")
    public Map<String, Object> editMyProfileProcess(
    @RequestParam("residenceStudentId") int residenceStudentId,
    @RequestParam("nickname") String nickname,
    @RequestParam("profileIntroduction") String profileIntroduction) {

        Map<String, Object> map = new HashMap<>();

        ResidenceCommunityUserDto residenceCommunityUserDto = new ResidenceCommunityUserDto();

        residenceCommunityUserDto.setResidenceStudentId(residenceStudentId);
        residenceCommunityUserDto.setNickname(nickname);
        residenceCommunityUserDto.setProfileIntroduction(profileIntroduction);

        residenceCommunityService.editUserInformationByUserId(residenceCommunityUserDto);

        map.put("result", "successed");

        return map;

    }
    

    @RequestMapping("writeArticleProcess")
    public Map<String, Object> writeArticleProcess(
    @RequestParam("residenceCommunityUserId") int residenceCommunityUserId,
    @RequestParam("boardId") int boardId, 
    @RequestParam("title") String title, 
    @RequestParam("content") String content,
    @RequestParam("isTitlePublicOnMainPage") String isTitlePublicOnMainPage, 
    @RequestParam("isUserResidenceInfoPublic") String isUserResidenceInfoPublic, 
    @RequestParam("isProfileOfArticleWriterPublic") String isProfileOfArticleWriterPublic,
    @RequestParam(value = "areItemsRegistered", required = false) String areItemsRegistered, 
    @RequestParam(value = "isSharingEnded", required = false) String isSharingEnded,
    @RequestParam(value = "isMemberRecruitingInfoRegistered", required = false) String isMemberRecruitingInfoRegistered, 
    @RequestParam(value = "isMemberRecruitingEnded", required = false) String isMemberRecruitingEnded) {
            
        Map<String, Object> map = new HashMap<>();

        if (boardId == 1) {

            ResidenceCommunityArticleOf1stBoardDto residenceCommunityArticleOf1stBoardDto = new ResidenceCommunityArticleOf1stBoardDto();

            residenceCommunityArticleOf1stBoardDto.setResidenceCommunityUserId(residenceCommunityUserId);
            residenceCommunityArticleOf1stBoardDto.setTitle(title);
            residenceCommunityArticleOf1stBoardDto.setContent(content);
            residenceCommunityArticleOf1stBoardDto.setIsTitlePublicOnMainPage(isTitlePublicOnMainPage);
            residenceCommunityArticleOf1stBoardDto.setIsUserResidenceInfoPublic(isUserResidenceInfoPublic);
            residenceCommunityArticleOf1stBoardDto.setIsProfileOfArticleWriterPublic(isProfileOfArticleWriterPublic);

            residenceCommunityService.writeArticleOn1stBoard(residenceCommunityArticleOf1stBoardDto);

            ResidenceCommunityAllArticleLogDto residenceCommunityAllArticleLogDto = new ResidenceCommunityAllArticleLogDto();

            residenceCommunityAllArticleLogDto.setResidenceCommunityBoardId(boardId); // 코드의 통일성을 원한다면 selectKey 이후 get~~() 쓰면 됨....
            residenceCommunityAllArticleLogDto.setResidenceCommunityArticleId(residenceCommunityArticleOf1stBoardDto.getId());
            residenceCommunityAllArticleLogDto.setResidenceCommunityUserId(residenceCommunityArticleOf1stBoardDto.getResidenceCommunityUserId());
            residenceCommunityAllArticleLogDto.setCreatedAt(residenceCommunityArticleOf1stBoardDto.getCreatedAt());

            residenceCommunityService.writeLogAboutArticle(residenceCommunityAllArticleLogDto);

        } else if (boardId == 2) {

            ResidenceCommunityArticleOf2ndBoardDto residenceCommunityArticleOf2ndBoardDto = new ResidenceCommunityArticleOf2ndBoardDto();

            residenceCommunityArticleOf2ndBoardDto.setResidenceCommunityUserId(residenceCommunityUserId);
            residenceCommunityArticleOf2ndBoardDto.setTitle(title);
            residenceCommunityArticleOf2ndBoardDto.setContent(content);
            residenceCommunityArticleOf2ndBoardDto.setIsTitlePublicOnMainPage(isTitlePublicOnMainPage);
            residenceCommunityArticleOf2ndBoardDto.setIsUserResidenceInfoPublic(isUserResidenceInfoPublic);
            residenceCommunityArticleOf2ndBoardDto.setIsProfileOfArticleWriterPublic(isProfileOfArticleWriterPublic);
            residenceCommunityArticleOf2ndBoardDto.setAreItemsRegistered(areItemsRegistered);
            residenceCommunityArticleOf2ndBoardDto.setIsSharingEnded(isSharingEnded);

            residenceCommunityService.writeArticleOn2ndBoard(residenceCommunityArticleOf2ndBoardDto);

            ResidenceCommunityAllArticleLogDto residenceCommunityAllArticleLogDto = new ResidenceCommunityAllArticleLogDto();

            residenceCommunityAllArticleLogDto.setResidenceCommunityBoardId(boardId); // 코드의 통일성을 원한다면 selectKey 이후 get~~() 쓰면 됨....
            residenceCommunityAllArticleLogDto.setResidenceCommunityArticleId(residenceCommunityArticleOf2ndBoardDto.getId());
            residenceCommunityAllArticleLogDto.setResidenceCommunityUserId(residenceCommunityArticleOf2ndBoardDto.getResidenceCommunityUserId());
            residenceCommunityAllArticleLogDto.setCreatedAt(residenceCommunityArticleOf2ndBoardDto.getCreatedAt());

            residenceCommunityService.writeLogAboutArticle(residenceCommunityAllArticleLogDto);

        } else if (boardId == 3) {

            ResidenceCommunityArticleOf3rdBoardDto residenceCommunityArticleOf3rdBoardDto = new ResidenceCommunityArticleOf3rdBoardDto();

            residenceCommunityArticleOf3rdBoardDto.setResidenceCommunityUserId(residenceCommunityUserId);
            residenceCommunityArticleOf3rdBoardDto.setTitle(title);
            residenceCommunityArticleOf3rdBoardDto.setContent(content);
            residenceCommunityArticleOf3rdBoardDto.setIsTitlePublicOnMainPage(isTitlePublicOnMainPage);
            residenceCommunityArticleOf3rdBoardDto.setIsUserResidenceInfoPublic(isUserResidenceInfoPublic);
            residenceCommunityArticleOf3rdBoardDto.setIsProfileOfArticleWriterPublic(isProfileOfArticleWriterPublic);
            residenceCommunityArticleOf3rdBoardDto.setIsMemberRecruitingInfoRegistered(isMemberRecruitingInfoRegistered);
            residenceCommunityArticleOf3rdBoardDto.setIsMemberRecruitingEnded(isMemberRecruitingEnded);

            residenceCommunityService.writeArticleOn3rdBoard(residenceCommunityArticleOf3rdBoardDto);

            ResidenceCommunityAllArticleLogDto residenceCommunityAllArticleLogDto = new ResidenceCommunityAllArticleLogDto();

            residenceCommunityAllArticleLogDto.setResidenceCommunityBoardId(boardId); // 코드의 통일성을 원한다면 selectKey 이후 get~~() 쓰면 됨....
            residenceCommunityAllArticleLogDto.setResidenceCommunityArticleId(residenceCommunityArticleOf3rdBoardDto.getId());
            residenceCommunityAllArticleLogDto.setResidenceCommunityUserId(residenceCommunityArticleOf3rdBoardDto.getResidenceCommunityUserId());
            residenceCommunityAllArticleLogDto.setCreatedAt(residenceCommunityArticleOf3rdBoardDto.getCreatedAt());

            residenceCommunityService.writeLogAboutArticle(residenceCommunityAllArticleLogDto);

        }
        
        map.put("result", "successed");

        return map;

    }
    
    @RequestMapping("getCommentListOnArticleProcess")
    public List<Map<String, Object>> getCommentListOnArticleProcess(
    @RequestParam("boardId") int boardId, @RequestParam("articleId") int articleId) {
        
        List<Map<String, Object>> infosAboutCommentsOnBoardList = new ArrayList<>();
        
        if (boardId == 1) {
            
            infosAboutCommentsOnBoardList = residenceCommunityService.get1stBoardCommentInfoAndWriterInfoListOnArticle(articleId);
            
        } else if (boardId == 2) {
            
            infosAboutCommentsOnBoardList = residenceCommunityService.get2ndBoardCommentInfoAndWriterInfoListOnArticle(articleId);
            
        } else if (boardId == 3) {
            
            infosAboutCommentsOnBoardList = residenceCommunityService.get3rdBoardCommentInfoAndWriterInfoListOnArticle(articleId);
            
        }
        
        return infosAboutCommentsOnBoardList;
        
    }
    
    @RequestMapping("writeCommentOnArticleProcess") // 3차 내용 적용 시 사라짐 (restController 로 전부 이사할 예정)
    public Map<String, Object> writeCommentOnArticleProcess(
    @RequestParam("residenceCommunityUserId") int residenceCommunityUserId,
    @RequestParam("boardId") int boardId, @RequestParam("articleId") int articleId,
    @RequestParam("content") String content,
    @RequestParam("isUserResidenceInfoPublic") String isUserResidenceInfoPublic,
    @RequestParam("isProfileOfCommentWriterPublic") String isProfileOfCommentWriterPublic,
    @RequestParam("isCommentOfCommentId") String isCommentOfCommentId) {
            
        Map<String, Object> map = new HashMap<>();

        if (boardId == 1) {

            ResidenceCommunityCommentOf1stBoardDto residenceCommunityCommentOf1stBoardDto = new ResidenceCommunityCommentOf1stBoardDto();

            residenceCommunityCommentOf1stBoardDto.setResidenceCommunityArticleId(articleId);
            residenceCommunityCommentOf1stBoardDto.setResidenceCommunityUserId(residenceCommunityUserId);
            residenceCommunityCommentOf1stBoardDto.setContent(content);
            residenceCommunityCommentOf1stBoardDto.setIsUserResidenceInfoPublic(isUserResidenceInfoPublic);
            residenceCommunityCommentOf1stBoardDto.setIsProfileOfCommentWriterPublic(isProfileOfCommentWriterPublic);
            
            residenceCommunityService.writeCommentOnArticleOn1stBoard(residenceCommunityCommentOf1stBoardDto);

            ResidenceCommunityAllCommentOnArticleLogDto residenceCommunityAllCommentOnArticleLogDto =
            new ResidenceCommunityAllCommentOnArticleLogDto();

            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityBoardId(boardId);
            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityArticleId(residenceCommunityCommentOf1stBoardDto.getResidenceCommunityArticleId());
            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityCommentId(residenceCommunityCommentOf1stBoardDto.getId());
            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityUserId(residenceCommunityCommentOf1stBoardDto.getResidenceCommunityUserId());
            residenceCommunityAllCommentOnArticleLogDto.setCreatedAt(residenceCommunityCommentOf1stBoardDto.getCreatedAt());
            
            ResidenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto residenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto = 
            new ResidenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto();
            
            residenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto.setResidenceCommunityArticleId
            (residenceCommunityCommentOf1stBoardDto.getResidenceCommunityArticleId());
            residenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto.setResidenceCommunityUserId
            (residenceCommunityCommentOf1stBoardDto.getResidenceCommunityUserId());
            residenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto.setCreatedAt
            (residenceCommunityCommentOf1stBoardDto.getCreatedAt());
            
            int residenceCommunityUserOrderOfCommentId = 0;
            
            if (residenceCommunityService.checkUserOrderOfCommentExistsOn1stBoard(residenceCommunityCommentOf1stBoardDto.getResidenceCommunityArticleId()) <= 0) {
                
                residenceCommunityUserOrderOfCommentId = 1;
                
            } else {
                
                if (residenceCommunityService.checkMyUserOrderOfCommentExistsOn1stBoard
                (residenceCommunityCommentOf1stBoardDto.getResidenceCommunityArticleId(), residenceCommunityCommentOf1stBoardDto.getResidenceCommunityUserId()) <= 0) {
                    
                    residenceCommunityUserOrderOfCommentId =
                    residenceCommunityService.findMaxUserOrderOfCommentIdOn1stArticle(residenceCommunityCommentOf1stBoardDto.getResidenceCommunityArticleId()) + 1;
                    
                } else {
                    
                    residenceCommunityUserOrderOfCommentId =
                    residenceCommunityService.findMyUserOrderOfCommentIdOn1stArticle
                    (residenceCommunityCommentOf1stBoardDto.getResidenceCommunityArticleId(), residenceCommunityCommentOf1stBoardDto.getResidenceCommunityUserId());
                    
                }
                
            }
            
            residenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto.setResidenceCommunityUserOrderOfCommentId(residenceCommunityUserOrderOfCommentId);
            
            residenceCommunityService.writeLogAboutCommentOnArticle(residenceCommunityAllCommentOnArticleLogDto);
            residenceCommunityService.useMyCommentUserOrderIdAndWriteUserOrderLogOn1stArticle(residenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto);

            int id = 0; // 임시 매개변수용 (댓글 생성 시 나오는 id)
            id = residenceCommunityCommentOf1stBoardDto.getId();
            int commentId = 0; // 임시 매개변수용 (몇 번째 댓글의 대댓글인지 알기 위한 id)
            commentId = 0; // 대댓글 미구현... 일단 댓글 쓰는 거 되는지부터 해 보고 대댓글 ui 노출 후 구현

            if (!isCommentOfCommentId.equals("Y")) {

                residenceCommunityService.updateCommentOfCommentIdOnArticleOn1stBoardWhenItIsMainComment(id);

            } else {

                residenceCommunityService.updateCommentOfCommentIdOnArticleOn1stBoardWhenItIsCommentOfComment(id, commentId);

            }

        } else if (boardId == 2) {

            ResidenceCommunityCommentOf2ndBoardDto residenceCommunityCommentOf2ndBoardDto = new ResidenceCommunityCommentOf2ndBoardDto();

            residenceCommunityCommentOf2ndBoardDto.setResidenceCommunityArticleId(articleId);
            residenceCommunityCommentOf2ndBoardDto.setResidenceCommunityUserId(residenceCommunityUserId);
            residenceCommunityCommentOf2ndBoardDto.setContent(content);
            residenceCommunityCommentOf2ndBoardDto.setIsUserResidenceInfoPublic(isUserResidenceInfoPublic);
            residenceCommunityCommentOf2ndBoardDto.setIsProfileOfCommentWriterPublic(isProfileOfCommentWriterPublic);
            
            residenceCommunityService.writeCommentOnArticleOn2ndBoard(residenceCommunityCommentOf2ndBoardDto);

            ResidenceCommunityAllCommentOnArticleLogDto residenceCommunityAllCommentOnArticleLogDto =
            new ResidenceCommunityAllCommentOnArticleLogDto();

            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityBoardId(boardId);
            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityArticleId(residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityArticleId());
            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityCommentId(residenceCommunityCommentOf2ndBoardDto.getId());
            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityUserId(residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityUserId());
            residenceCommunityAllCommentOnArticleLogDto.setCreatedAt(residenceCommunityCommentOf2ndBoardDto.getCreatedAt());
            
            ResidenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto residenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto = 
            new ResidenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto();
            
            residenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto.setResidenceCommunityArticleId
            (residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityArticleId());
            residenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto.setResidenceCommunityUserId
            (residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityUserId());
            residenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto.setCreatedAt
            (residenceCommunityCommentOf2ndBoardDto.getCreatedAt());
            
            int residenceCommunityUserOrderOfCommentId = 0;
            
            if (residenceCommunityService.checkUserOrderOfCommentExistsOn2ndBoard(residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityArticleId()) <= 0) {
                
                residenceCommunityUserOrderOfCommentId = 1;
                
            } else {
                
                if (residenceCommunityService.checkMyUserOrderOfCommentExistsOn2ndBoard
                (residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityArticleId(), residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityUserId()) <= 0) {
                    
                    residenceCommunityUserOrderOfCommentId =
                    residenceCommunityService.findMaxUserOrderOfCommentIdOn2ndArticle(residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityArticleId()) + 1;
                    
                } else {
                    
                    residenceCommunityUserOrderOfCommentId =
                    residenceCommunityService.findMyUserOrderOfCommentIdOn2ndArticle
                    (residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityArticleId(), residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityUserId());
                    
                }
                
            }
            
            residenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto.setResidenceCommunityUserOrderOfCommentId(residenceCommunityUserOrderOfCommentId);
            
            residenceCommunityService.writeLogAboutCommentOnArticle(residenceCommunityAllCommentOnArticleLogDto);
            residenceCommunityService.useMyCommentUserOrderIdAndWriteUserOrderLogOn2ndArticle(residenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto);

            int id = 0; // 임시 매개변수용 (댓글 생성 시 나오는 id)
            id = residenceCommunityCommentOf2ndBoardDto.getId();
            int commentId = 0; // 임시 매개변수용 (몇 번째 댓글의 대댓글인지 알기 위한 id)
            commentId = 0; // 대댓글 미구현... 일단 댓글 쓰는 거 되는지부터 해 보고 대댓글 ui 노출 후 구현

            if (!isCommentOfCommentId.equals("Y")) {

                residenceCommunityService.updateCommentOfCommentIdOnArticleOn2ndBoardWhenItIsMainComment(id);

            } else {

                residenceCommunityService.updateCommentOfCommentIdOnArticleOn2ndBoardWhenItIsCommentOfComment(id, commentId);

            }

        } else if (boardId == 3) {

            ResidenceCommunityCommentOf3rdBoardDto residenceCommunityCommentOf3rdBoardDto = new ResidenceCommunityCommentOf3rdBoardDto();

            residenceCommunityCommentOf3rdBoardDto.setResidenceCommunityArticleId(articleId);
            residenceCommunityCommentOf3rdBoardDto.setResidenceCommunityUserId(residenceCommunityUserId);
            residenceCommunityCommentOf3rdBoardDto.setContent(content);
            residenceCommunityCommentOf3rdBoardDto.setIsUserResidenceInfoPublic(isUserResidenceInfoPublic);
            residenceCommunityCommentOf3rdBoardDto.setIsProfileOfCommentWriterPublic(isProfileOfCommentWriterPublic);
            
            residenceCommunityService.writeCommentOnArticleOn3rdBoard(residenceCommunityCommentOf3rdBoardDto);

            ResidenceCommunityAllCommentOnArticleLogDto residenceCommunityAllCommentOnArticleLogDto =
            new ResidenceCommunityAllCommentOnArticleLogDto();

            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityBoardId(boardId);
            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityArticleId(residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityArticleId());
            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityCommentId(residenceCommunityCommentOf3rdBoardDto.getId());
            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityUserId(residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityUserId());
            residenceCommunityAllCommentOnArticleLogDto.setCreatedAt(residenceCommunityCommentOf3rdBoardDto.getCreatedAt());
            
            ResidenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto residenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto = 
            new ResidenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto();
            
            residenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto.setResidenceCommunityArticleId
            (residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityArticleId());
            residenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto.setResidenceCommunityUserId
            (residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityUserId());
            residenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto.setCreatedAt
            (residenceCommunityCommentOf3rdBoardDto.getCreatedAt());
            
            int residenceCommunityUserOrderOfCommentId = 0;
            
            if (residenceCommunityService.checkUserOrderOfCommentExistsOn3rdBoard(residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityArticleId()) <= 0) {
                
                residenceCommunityUserOrderOfCommentId = 1;
                
            } else {
                
                if (residenceCommunityService.checkMyUserOrderOfCommentExistsOn3rdBoard
                (residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityArticleId(), residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityUserId()) <= 0) {
                    
                    residenceCommunityUserOrderOfCommentId =
                    residenceCommunityService.findMaxUserOrderOfCommentIdOn3rdArticle(residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityArticleId()) + 1;
                    
                } else {
                    
                    residenceCommunityUserOrderOfCommentId =
                    residenceCommunityService.findMyUserOrderOfCommentIdOn3rdArticle
                    (residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityArticleId(), residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityUserId());
                    
                }
                
            }
            
            residenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto.setResidenceCommunityUserOrderOfCommentId(residenceCommunityUserOrderOfCommentId);
            
            residenceCommunityService.writeLogAboutCommentOnArticle(residenceCommunityAllCommentOnArticleLogDto);
            residenceCommunityService.useMyCommentUserOrderIdAndWriteUserOrderLogOn3rdArticle(residenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto);

            int id = 0; // 임시 매개변수용 (댓글 생성 시 나오는 id)
            id = residenceCommunityCommentOf3rdBoardDto.getId();
            int commentId = 0; // 임시 매개변수용 (몇 번째 댓글의 대댓글인지 알기 위한 id)
            commentId = 0; // 대댓글 미구현... 일단 댓글 쓰는 거 되는지부터 해 보고 대댓글 ui 노출 후 구현

            if (!isCommentOfCommentId.equals("Y")) {

                residenceCommunityService.updateCommentOfCommentIdOnArticleOn3rdBoardWhenItIsMainComment(id);

            } else {

                residenceCommunityService.updateCommentOfCommentIdOnArticleOn3rdBoardWhenItIsCommentOfComment(id, commentId);

            }

        }

        map.put("result", "successed");

        return map;

    }
    
    @RequestMapping("writeCommentOfCommentOnArticleProcess") // 3차 내용 적용 시 사라짐 (restController 로 전부 이사할 예정)
    public Map<String, Object> writeCommentOfCommentOnArticleProcess(
        @RequestParam("residenceCommunityUserId") int residenceCommunityUserId,
        @RequestParam("boardId") int boardId, @RequestParam("articleId") int articleId, @RequestParam("commentId") int commentId,
        @RequestParam("content") String content,
        @RequestParam("isUserResidenceInfoPublic") String isUserResidenceInfoPublic,
        @RequestParam("isProfileOfCommentWriterPublic") String isProfileOfCommentWriterPublic,
        @RequestParam("isCommentOfCommentId") String isCommentOfCommentId
    ) {
        
        Map<String, Object> map = new HashMap<>();

        if (boardId == 1) {

            ResidenceCommunityCommentOf1stBoardDto residenceCommunityCommentOf1stBoardDto = new ResidenceCommunityCommentOf1stBoardDto();

            residenceCommunityCommentOf1stBoardDto.setResidenceCommunityArticleId(articleId);
            residenceCommunityCommentOf1stBoardDto.setResidenceCommunityUserId(residenceCommunityUserId);
            residenceCommunityCommentOf1stBoardDto.setContent(content);
            residenceCommunityCommentOf1stBoardDto.setIsUserResidenceInfoPublic(isUserResidenceInfoPublic);
            residenceCommunityCommentOf1stBoardDto.setIsProfileOfCommentWriterPublic(isProfileOfCommentWriterPublic);
            
            residenceCommunityService.writeCommentOnArticleOn1stBoard(residenceCommunityCommentOf1stBoardDto);

            ResidenceCommunityAllCommentOnArticleLogDto residenceCommunityAllCommentOnArticleLogDto =
            new ResidenceCommunityAllCommentOnArticleLogDto();

            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityBoardId(boardId);
            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityArticleId(residenceCommunityCommentOf1stBoardDto.getResidenceCommunityArticleId());
            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityCommentId(residenceCommunityCommentOf1stBoardDto.getId());
            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityUserId(residenceCommunityCommentOf1stBoardDto.getResidenceCommunityUserId());
            residenceCommunityAllCommentOnArticleLogDto.setCreatedAt(residenceCommunityCommentOf1stBoardDto.getCreatedAt());
            
            ResidenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto residenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto = 
            new ResidenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto();
            
            residenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto.setResidenceCommunityArticleId
            (residenceCommunityCommentOf1stBoardDto.getResidenceCommunityArticleId());
            residenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto.setResidenceCommunityUserId
            (residenceCommunityCommentOf1stBoardDto.getResidenceCommunityUserId());
            residenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto.setCreatedAt
            (residenceCommunityCommentOf1stBoardDto.getCreatedAt());
            
            int residenceCommunityUserOrderOfCommentId = 0;
            
            if (residenceCommunityService.checkUserOrderOfCommentExistsOn1stBoard(residenceCommunityCommentOf1stBoardDto.getResidenceCommunityArticleId()) <= 0) {
                
                residenceCommunityUserOrderOfCommentId = 1;
                
            } else {
                
                if (residenceCommunityService.checkMyUserOrderOfCommentExistsOn1stBoard
                (residenceCommunityCommentOf1stBoardDto.getResidenceCommunityArticleId(), residenceCommunityCommentOf1stBoardDto.getResidenceCommunityUserId()) <= 0) {
                    
                    residenceCommunityUserOrderOfCommentId =
                    residenceCommunityService.findMaxUserOrderOfCommentIdOn1stArticle(residenceCommunityCommentOf1stBoardDto.getResidenceCommunityArticleId()) + 1;
                    
                } else {
                    
                    residenceCommunityUserOrderOfCommentId =
                    residenceCommunityService.findMyUserOrderOfCommentIdOn1stArticle
                    (residenceCommunityCommentOf1stBoardDto.getResidenceCommunityArticleId(), residenceCommunityCommentOf1stBoardDto.getResidenceCommunityUserId());
                    
                }
                
            }
            
            residenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto.setResidenceCommunityUserOrderOfCommentId(residenceCommunityUserOrderOfCommentId);
            
            residenceCommunityService.writeLogAboutCommentOnArticle(residenceCommunityAllCommentOnArticleLogDto);
            residenceCommunityService.useMyCommentUserOrderIdAndWriteUserOrderLogOn1stArticle(residenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto);

            int id = 0; // 임시 매개변수용 (댓글 생성 시 나오는 id)
            id = residenceCommunityCommentOf1stBoardDto.getId();

            if (!isCommentOfCommentId.equals("Y")) {

                residenceCommunityService.updateCommentOfCommentIdOnArticleOn1stBoardWhenItIsMainComment(id);

            } else {

                residenceCommunityService.updateCommentOfCommentIdOnArticleOn1stBoardWhenItIsCommentOfComment(id, commentId);

            }

        } else if (boardId == 2) {

            ResidenceCommunityCommentOf2ndBoardDto residenceCommunityCommentOf2ndBoardDto = new ResidenceCommunityCommentOf2ndBoardDto();

            residenceCommunityCommentOf2ndBoardDto.setResidenceCommunityArticleId(articleId);
            residenceCommunityCommentOf2ndBoardDto.setResidenceCommunityUserId(residenceCommunityUserId);
            residenceCommunityCommentOf2ndBoardDto.setContent(content);
            residenceCommunityCommentOf2ndBoardDto.setIsUserResidenceInfoPublic(isUserResidenceInfoPublic);
            residenceCommunityCommentOf2ndBoardDto.setIsProfileOfCommentWriterPublic(isProfileOfCommentWriterPublic);
            
            residenceCommunityService.writeCommentOnArticleOn2ndBoard(residenceCommunityCommentOf2ndBoardDto);

            ResidenceCommunityAllCommentOnArticleLogDto residenceCommunityAllCommentOnArticleLogDto =
            new ResidenceCommunityAllCommentOnArticleLogDto();

            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityBoardId(boardId);
            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityArticleId(residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityArticleId());
            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityCommentId(residenceCommunityCommentOf2ndBoardDto.getId());
            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityUserId(residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityUserId());
            residenceCommunityAllCommentOnArticleLogDto.setCreatedAt(residenceCommunityCommentOf2ndBoardDto.getCreatedAt());
            
            ResidenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto residenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto = 
            new ResidenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto();
            
            residenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto.setResidenceCommunityArticleId
            (residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityArticleId());
            residenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto.setResidenceCommunityUserId
            (residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityUserId());
            residenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto.setCreatedAt
            (residenceCommunityCommentOf2ndBoardDto.getCreatedAt());
            
            int residenceCommunityUserOrderOfCommentId = 0;
            
            if (residenceCommunityService.checkUserOrderOfCommentExistsOn2ndBoard(residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityArticleId()) <= 0) {
                
                residenceCommunityUserOrderOfCommentId = 1;
                
            } else {
                
                if (residenceCommunityService.checkMyUserOrderOfCommentExistsOn2ndBoard
                (residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityArticleId(), residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityUserId()) <= 0) {
                    
                    residenceCommunityUserOrderOfCommentId =
                    residenceCommunityService.findMaxUserOrderOfCommentIdOn2ndArticle(residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityArticleId()) + 1;
                    
                } else {
                    
                    residenceCommunityUserOrderOfCommentId =
                    residenceCommunityService.findMyUserOrderOfCommentIdOn2ndArticle
                    (residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityArticleId(), residenceCommunityCommentOf2ndBoardDto.getResidenceCommunityUserId());
                    
                }
                
            }
            
            residenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto.setResidenceCommunityUserOrderOfCommentId(residenceCommunityUserOrderOfCommentId);
            
            residenceCommunityService.writeLogAboutCommentOnArticle(residenceCommunityAllCommentOnArticleLogDto);
            residenceCommunityService.useMyCommentUserOrderIdAndWriteUserOrderLogOn2ndArticle(residenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto);

            int id = 0; // 임시 매개변수용 (댓글 생성 시 나오는 id)
            id = residenceCommunityCommentOf2ndBoardDto.getId();

            if (!isCommentOfCommentId.equals("Y")) {

                residenceCommunityService.updateCommentOfCommentIdOnArticleOn2ndBoardWhenItIsMainComment(id);

            } else {

                residenceCommunityService.updateCommentOfCommentIdOnArticleOn2ndBoardWhenItIsCommentOfComment(id, commentId);

            }

        } else if (boardId == 3) {


            ResidenceCommunityCommentOf3rdBoardDto residenceCommunityCommentOf3rdBoardDto = new ResidenceCommunityCommentOf3rdBoardDto();

            residenceCommunityCommentOf3rdBoardDto.setResidenceCommunityArticleId(articleId);
            residenceCommunityCommentOf3rdBoardDto.setResidenceCommunityUserId(residenceCommunityUserId);
            residenceCommunityCommentOf3rdBoardDto.setContent(content);
            residenceCommunityCommentOf3rdBoardDto.setIsUserResidenceInfoPublic(isUserResidenceInfoPublic);
            residenceCommunityCommentOf3rdBoardDto.setIsProfileOfCommentWriterPublic(isProfileOfCommentWriterPublic);
            
            residenceCommunityService.writeCommentOnArticleOn3rdBoard(residenceCommunityCommentOf3rdBoardDto);

            ResidenceCommunityAllCommentOnArticleLogDto residenceCommunityAllCommentOnArticleLogDto =
            new ResidenceCommunityAllCommentOnArticleLogDto();

            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityBoardId(boardId);
            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityArticleId(residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityArticleId());
            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityCommentId(residenceCommunityCommentOf3rdBoardDto.getId());
            residenceCommunityAllCommentOnArticleLogDto.setResidenceCommunityUserId(residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityUserId());
            residenceCommunityAllCommentOnArticleLogDto.setCreatedAt(residenceCommunityCommentOf3rdBoardDto.getCreatedAt());
            
            ResidenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto residenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto = 
            new ResidenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto();
            
            residenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto.setResidenceCommunityArticleId
            (residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityArticleId());
            residenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto.setResidenceCommunityUserId
            (residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityUserId());
            residenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto.setCreatedAt
            (residenceCommunityCommentOf3rdBoardDto.getCreatedAt());
            
            int residenceCommunityUserOrderOfCommentId = 0;
            
            if (residenceCommunityService.checkUserOrderOfCommentExistsOn3rdBoard(residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityArticleId()) <= 0) {
                
                residenceCommunityUserOrderOfCommentId = 1;
                
            } else {
                
                if (residenceCommunityService.checkMyUserOrderOfCommentExistsOn3rdBoard
                (residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityArticleId(), residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityUserId()) <= 0) {
                    
                    residenceCommunityUserOrderOfCommentId =
                    residenceCommunityService.findMaxUserOrderOfCommentIdOn3rdArticle(residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityArticleId()) + 1;
                    
                } else {
                    
                    residenceCommunityUserOrderOfCommentId =
                    residenceCommunityService.findMyUserOrderOfCommentIdOn3rdArticle
                    (residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityArticleId(), residenceCommunityCommentOf3rdBoardDto.getResidenceCommunityUserId());
                    
                }
                
            }
            
            residenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto.setResidenceCommunityUserOrderOfCommentId(residenceCommunityUserOrderOfCommentId);
            
            residenceCommunityService.writeLogAboutCommentOnArticle(residenceCommunityAllCommentOnArticleLogDto);
            residenceCommunityService.useMyCommentUserOrderIdAndWriteUserOrderLogOn3rdArticle(residenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto);

            int id = 0; // 임시 매개변수용 (댓글 생성 시 나오는 id)
            id = residenceCommunityCommentOf3rdBoardDto.getId();

            if (!isCommentOfCommentId.equals("Y")) {

                residenceCommunityService.updateCommentOfCommentIdOnArticleOn3rdBoardWhenItIsMainComment(id);

            } else {

                residenceCommunityService.updateCommentOfCommentIdOnArticleOn3rdBoardWhenItIsCommentOfComment(id, commentId);

            }

        }
        
        map.put("result", "successed");
        
        return map;

    }
    
    @RequestMapping("editCommentOnArticleProcess")
    public Map<String, Object> editCommentOnArticleProcess(
    @RequestParam("boardId") int boardId, @RequestParam("articleId") int articleId, @RequestParam("commentId") int commentId,
    @RequestParam("content") String content,
    @RequestParam("isUserResidenceInfoPublic") String isUserResidenceInfoPublic,
    @RequestParam("isProfileOfCommentWriterPublic") String isProfileOfCommentWriterPublic) {
        
        Map<String, Object> map = new HashMap<>();

        if (boardId == 1) {

            ResidenceCommunityCommentOf1stBoardDto residenceCommunityCommentOf1stBoardDto = new ResidenceCommunityCommentOf1stBoardDto();

            residenceCommunityCommentOf1stBoardDto.setResidenceCommunityArticleId(articleId);
            residenceCommunityCommentOf1stBoardDto.setId(commentId);
            residenceCommunityCommentOf1stBoardDto.setContent(content);
            residenceCommunityCommentOf1stBoardDto.setIsUserResidenceInfoPublic(isUserResidenceInfoPublic);
            residenceCommunityCommentOf1stBoardDto.setIsProfileOfCommentWriterPublic(isProfileOfCommentWriterPublic);

            residenceCommunityService.editCommentContentOnArticleByCommentIdOn1stBoard(residenceCommunityCommentOf1stBoardDto);

        } else if (boardId == 2) {

            ResidenceCommunityCommentOf2ndBoardDto residenceCommunityCommentOf2ndBoardDto = new ResidenceCommunityCommentOf2ndBoardDto();

            residenceCommunityCommentOf2ndBoardDto.setResidenceCommunityArticleId(articleId);
            residenceCommunityCommentOf2ndBoardDto.setId(commentId);
            residenceCommunityCommentOf2ndBoardDto.setContent(content);
            residenceCommunityCommentOf2ndBoardDto.setIsUserResidenceInfoPublic(isUserResidenceInfoPublic);
            residenceCommunityCommentOf2ndBoardDto.setIsProfileOfCommentWriterPublic(isProfileOfCommentWriterPublic);

            residenceCommunityService.editCommentContentOnArticleByCommentIdOn2ndBoard(residenceCommunityCommentOf2ndBoardDto);

        } else if (boardId == 3) {

            ResidenceCommunityCommentOf3rdBoardDto residenceCommunityCommentOf3rdBoardDto = new ResidenceCommunityCommentOf3rdBoardDto();

            residenceCommunityCommentOf3rdBoardDto.setResidenceCommunityArticleId(articleId);
            residenceCommunityCommentOf3rdBoardDto.setId(commentId);
            residenceCommunityCommentOf3rdBoardDto.setContent(content);
            residenceCommunityCommentOf3rdBoardDto.setIsUserResidenceInfoPublic(isUserResidenceInfoPublic);
            residenceCommunityCommentOf3rdBoardDto.setIsProfileOfCommentWriterPublic(isProfileOfCommentWriterPublic);

            residenceCommunityService.editCommentContentOnArticleByCommentIdOn3rdBoard(residenceCommunityCommentOf3rdBoardDto);

        }
        
        map.put("result", "successed");

        return map;

    }
    
    @RequestMapping("deleteCommentOnArticleProcess") // 3차 내용 적용 시 사라짐 (restController 로 전부 이사할 예정)
    public Map<String, Object> deleteCommentProcess(
    @RequestParam("boardId") int boardId, @RequestParam("articleId") int articleId, @RequestParam("commentId") int commentId) {
        
        Map<String, Object> map = new HashMap<>();

        if (boardId == 1) {

            residenceCommunityService.deleteCommentOnArticleOn1stBoard(commentId);

        } else if (boardId == 2) {

            residenceCommunityService.deleteCommentOnArticleOn2ndBoard(commentId);

        } else if (boardId == 3) {

            residenceCommunityService.deleteCommentOnArticleOn3rdBoard(commentId);

        }
        
        map.put("result", "successed");

        return map;

    }
    

    @RequestMapping("articleLikeChecked")
    public Map<String, Object> ArticleLikeChecked() {

        Map<String, Object> map = new HashMap<>();

        return map;

    }

    // [ explanations ]

    // 내가 좋아요를 했는지

    //

    @RequestMapping("articleLikeUnchecked")
    public Map<String, Object> ArticleLikeUnchecked() {

        Map<String, Object> map = new HashMap<>();

        return map;

    }

    // [ explanations ]

    // 내가 좋아요를 하지 않았는지

    //

    @RequestMapping("totalLikeCountOnArticle")
    public Map<String, Object> totalLikeCountOnArticle() {
    
        Map<String, Object> map = new HashMap<>();

        return map;

    }

    // [ explanations ]

    // 게시물의 좋아요 개수 구하기

    //

    @RequestMapping("storeArticle")
    public Map<String, Object> storeArticle() {

        Map<String, Object> map = new HashMap<>();

        return map;

    }

    // [ explanations ]

    // 새로고침 없이 내 보관함에 게시물 저장하기

    //


    @RequestMapping("writeComment")
    public Map<String, Object> writeComment() {

        Map<String, Object> map = new HashMap<>();

        return map;

    }

    // [ explanations ]

    // 새로고침 없이 댓글 쓰기

    //

    @RequestMapping("updateComment")
    public Map<String, Object> updateComment() {

        Map<String, Object> map = new HashMap<>();

        return map;

    }

    // [ explanations ]

    // 새로고침 없이 댓글 수정

    //

    @RequestMapping("deleteComment")
    public Map<String, Object> deleteComment() {

        Map<String, Object> map = new HashMap<>();

        return map;

    }

    // [ explanations ]

    // 새로고침 없이 댓글 삭제

    //

    @RequestMapping("totalCommentCountOnArticle")
    public Map<String, Object> totalCommentCountOnArticle() {

        Map<String, Object> map = new HashMap<>();

        return map;

    }

    // [ explanations ]

    // 댓글 개수 구하기

    //

    @RequestMapping("withdrawMyResidenceCommunityUserStatusProcess")
    public Map<String, Object> withdrawMyResidenceCommunityUserStatusProcess(
    @RequestParam("residenceStudentId") int residenceStudentId) {

        Map<String, Object> map = new HashMap<>();

        residenceCommunityService.deleteMyResidenceCommunityUserInformation(residenceStudentId);
        residenceCommunityService.deactivateResidenceCommunityMemberCondition(residenceStudentId);

        map.put("result", "succeessed");

        return map;

    }


}

// [ explanations ]

// RestController 로, 사이트 새로고침 없이 해당 구문을 실행할 수 있도록 함.

//