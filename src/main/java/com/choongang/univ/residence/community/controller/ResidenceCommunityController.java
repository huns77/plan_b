package com.choongang.univ.residence.community.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.portal.dto.StudentDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityBoardDto;
import com.choongang.univ.residence.community.service.ResidenceCommunityService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("residence/community")
public class ResidenceCommunityController {

    @Autowired
    private ResidenceCommunityService residenceCommunityService;

    @RequestMapping("mainPage")
    public String mainPage(
        Model model, HttpSession session
    ) {

        int accessPermitted = 0;
        int registerPermitted = 0;
        int boardCount = 0;
        List<ResidenceCommunityBoardDto> residenceCommunityBoardDtoList = new ArrayList<>();

        if (session != null) {

            if (session.getAttribute("studentLoginInfo") != null) {

                StudentDto sessionStudentDto = (StudentDto)session.getAttribute("studentLoginInfo");
                accessPermitted = residenceCommunityService.checkResidenceCommunityUser(sessionStudentDto.getId());
                registerPermitted = residenceCommunityService.checkConditionAboutCommunityRegister(sessionStudentDto.getId());

            }

        }

        boardCount = residenceCommunityService.countsOfBoard();

        residenceCommunityBoardDtoList = residenceCommunityService.findAllBoardInfos();

        model.addAttribute("accessPermitted", accessPermitted);
        model.addAttribute("registerPermitted", registerPermitted);
        model.addAttribute("boardCount", boardCount);
        model.addAttribute("residenceCommunityBoardDtoList", residenceCommunityBoardDtoList);

        return "residence/community/residenceCommunityMainPage";

    }

    // [ explanations ]

    // 기숙사 커뮤니티 메인 페이지 

    // boardId 에 따라 보여지는 게시판 카테고리가 다름

    // html 뷰

    //

    @RequestMapping("registerUserPage")
    public String registerUserPage() {

        return "residence/community/residenceCommunityRegisterUserPage";

    }

    // [ explanations ]

    // 기숙사 커뮤니티 회원 등록 전용 페이지 (모달 페이지로 수정될 수 있음)

    // html 뷰

    //

    @RequestMapping("boardPage")
    public String boardPage(
        Model model, HttpSession session, 
        @RequestParam("boardId") int boardId
    ) {

        int accessPermitted = 0;
        int registerPermitted = 0;
        int boardCount = 0;
        List<ResidenceCommunityBoardDto> residenceCommunityBoardDtoList = new ArrayList<>();

        if (session != null) {

            if (session.getAttribute("studentLoginInfo") != null) {

                StudentDto sessionStudentDto = (StudentDto)session.getAttribute("studentLoginInfo");
                accessPermitted = residenceCommunityService.checkResidenceCommunityUser(sessionStudentDto.getId());
                registerPermitted = residenceCommunityService.checkConditionAboutCommunityRegister(sessionStudentDto.getId());

            }

        }

        boardCount = residenceCommunityService.countsOfBoard();

        residenceCommunityBoardDtoList = residenceCommunityService.findAllBoardInfos();

        model.addAttribute("accessPermitted", accessPermitted);
        model.addAttribute("registerPermitted", registerPermitted);
        model.addAttribute("boardCount", boardCount);
        model.addAttribute("residenceCommunityBoardDtoList", residenceCommunityBoardDtoList);

        model.addAttribute("boardId", boardId);

        return "residence/community/residenceCommunityBoardPage";

    }

    // [ explanations ]

    // 기숙사 커뮤니티 게시판으로 보여지는 페이지 

    // 기숙사 회원 상태 체크 코드 (test 부분에 있음)

    // boardCount 는 존재하는 게시판 종류의 개수

    // residenceCommunityBoardDtoList 는 존재하는 모든 게시판들의 모든 정보

    // html 뷰

    //

    @RequestMapping("writeArticlePage")
    public String writeArticlePage(
        Model model, HttpSession session, 
        @RequestParam("boardId") int boardId
    ) {

        int accessPermitted = 0;
        int registerPermitted = 0;
        int residenceCommunityUserId = 0;
        // int boardCount = 0;  // 필요 없는 코드
        ResidenceCommunityBoardDto residenceCommunityBoardDto = new ResidenceCommunityBoardDto();
        // List<ResidenceCommunityBoardDto> residenceCommunityBoardDtoList = new ArrayList<>();  // 필요 없는 코드

        if (session != null) {

            if (session.getAttribute("studentLoginInfo") != null) {

                StudentDto sessionStudentDto = (StudentDto)session.getAttribute("studentLoginInfo");
                accessPermitted = residenceCommunityService.checkResidenceCommunityUser(sessionStudentDto.getId());
                registerPermitted = residenceCommunityService.checkConditionAboutCommunityRegister(sessionStudentDto.getId());
                residenceCommunityUserId = sessionStudentDto.getId();

            }

        }

        // boardCount = residenceCommunityService.countsOfBoard();  // 필요 없는 코드

        residenceCommunityBoardDto = residenceCommunityService.findBoardInfo(boardId);
        // residenceCommunityBoardDtoList = residenceCommunityService.findAllBoardInfos();  // 필요 없는 코드

        model.addAttribute("accessPermitted", accessPermitted);
        model.addAttribute("registerPermitted", registerPermitted);
        model.addAttribute("residenceCommunityUserId", residenceCommunityUserId);
        // model.addAttribute("boardCount", boardCount);  // 필요 없는 코드
        model.addAttribute("residenceCommunityBoardDto", residenceCommunityBoardDto);
        // model.addAttribute("residenceCommunityBoardDtoList", residenceCommunityBoardDtoList);  // 필요 없는 코드

        model.addAttribute("boardId", boardId);

        return "residence/community/residenceCommunityWriteArticlePage";

    }

    // [ explanations ]

    // 기숙사 커뮤니티 게시판에 따른 글 쓰기 페이지

    // boardId 에 따라 보여지는 글 작성 게시판 카테고리가 다름

    // html 뷰

    //

    @RequestMapping("articlePage")
    public String articlePage(
        @RequestParam("boardId") int boardId, @RequestParam("articleId") int articleId
    ) {

        return "residence/community/residenceCommunityArticlePage";

    }

    // [ explanations ]

    // 게시글 읽기 페이지

    // boardId 와 articleId 에 따라 보여지는 게시글이 다름

    // html 뷰

    //

    @RequestMapping("userActivitiesPage")
    public String userActivitiesPage(
        @RequestParam("userId") int userId, @RequestParam("boardCategoryId") int boardCategoryId
    ) {

        return "residence/community/residenceCommunityUserActivitiesPage";

    }

    // [ explanations ]

    // userId 와 boardCategoryId 에 따라 보여지는 유저의 정보 및 항목들이 다름

    // html 뷰

    //

    @RequestMapping("writeArticleProcess")
    public String writeArticleProcess(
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
        @RequestParam(value = "isMemberRecruitingEnded", required = false) String isMemberRecruitingEnded
        ) {

        if (boardId == 1) {

            residenceCommunityService.writeArticleOn1stBoard(residenceCommunityUserId, title, content,
            isTitlePublicOnMainPage, isUserResidenceInfoPublic, isProfileOfArticleWriterPublic);

        } else if (boardId == 2) {

            residenceCommunityService.writeArticleOn2ndBoard(residenceCommunityUserId, title, content,
            isTitlePublicOnMainPage, isUserResidenceInfoPublic, isProfileOfArticleWriterPublic,
            areItemsRegistered, isSharingEnded);

        } else if (boardId == 3) {

            residenceCommunityService.writeArticleOn3rdBoard(residenceCommunityUserId, title, content,
            isTitlePublicOnMainPage, isUserResidenceInfoPublic, isProfileOfArticleWriterPublic,
            isMemberRecruitingInfoRegistered, isMemberRecruitingEnded);

        }

        return "redirect:/residence/community/boardPage?boardId=" + boardId;

    }

    // [ explanations ]

    // 글을 쓰기 위한 과정

    // 글을 쓰기 위한 각종 parameter 들을 받고, 게시판의 번호에 따라 양식에 맞춰 데이터베이스에 값을 넣어 줌.

    // 글을 썼을 때, 제목 및 내용에 아무것도 안 쓰고 action 을 취할 시 error page 가 뜨는지 안 뜨는지 검증해봐야 됨.

    // 글을 쓴 후, 해당 boardId 게시판으로 리다이렉트

    @RequestMapping("updateArticleProcess")
    public String updateArticleProcess(@RequestParam("boardId") int boardId) {

        return "redirect:/residence/community/boardPage?boardId=" + boardId;

    }

    // [ explanations ]

    // 글을 수정하기 위한 과정

    // 글을 수정한 후, 해당 boardId 게시판으로 리다이렉트

    @RequestMapping("deleteArticleProcess")
    public String deleteArticleProcess(@RequestParam("boardId") int boardId) {

        return "redirect:/residence/community/boardPage?boardId=" + boardId;

    }

    // [ explanations ]

    // 글을 삭제하기 위한 과정

    // 글을 삭제한 후, 해당 boardId 게시판으로 리다이렉트



    @RequestMapping("userRegisteredTest")
    public String userRegisteredTest(
        Model model, HttpSession session
    ) {

        //

        int accessPermitted = 0;
        int registerPermitted = 0;

        if (session != null) {

            if (session.getAttribute("studentLoginInfo") != null) {

                StudentDto sessionStudentDto = (StudentDto)session.getAttribute("studentLoginInfo");
                accessPermitted = residenceCommunityService.checkResidenceCommunityUser(sessionStudentDto.getId());
                registerPermitted = residenceCommunityService.checkConditionAboutCommunityRegister(sessionStudentDto.getId());

            }

        }

        model.addAttribute("accessPermitted", accessPermitted);
        model.addAttribute("registerPermitted", registerPermitted);

        // accessPermitted 는 기숙사 회원 자격으로써 모든 내용을 볼 수 있는지에 대한 변수
        // registerPermitted 는 기숙사 회원 가입 자격이 되는지에 대한 변수

        //

        // 기숙사 커뮤니티 접근 가능한 상태인지 테스트하는 코드

        return "residence/community/userRegisteredTest";

    }

}
