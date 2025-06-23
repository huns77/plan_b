package com.choongang.univ.residence.community.controller;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.portal.dto.StudentDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityAllArticleLogDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityAllCommentOnArticleLogDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleIdAndUserNicknameOn1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf3rdBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOf1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOf2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOf3rdBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityUserDto;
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
        List<ResidenceCommunityArticleOf1stBoardDto> residenceCommunityArticleOf1stBoardDtoListForMainPage = new ArrayList<>();
        List<ResidenceCommunityArticleOf2ndBoardDto> residenceCommunityArticleOf2ndBoardDtoListForMainPage = new ArrayList<>();
        List<Map<String, Object>> residenceCommunity1stTopicCardArticleMapListAndInfoForMainPage = new ArrayList<>();
        List<Map<String, Object>> residenceCommunity2ndTopicCardArticleMapListAndInfoForMainPage = new ArrayList<>();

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

                    ResidenceCommunityUserDto residenceCommunityUserDto = new ResidenceCommunityUserDto();
                    residenceCommunityUserDto = residenceCommunityService.findUserInformationByUserId(sessionStudentDto.getId()); // Dto

                    model.addAttribute("residenceCommunityUserDto", residenceCommunityUserDto);

                }

            }

        }

        boardCount = residenceCommunityService.countsOfBoard();

        residenceCommunityBoardDtoList = residenceCommunityService.findAllBoardInfos();

        residenceCommunityArticleOf1stBoardDtoListForMainPage = residenceCommunityService.get1stBoardArticleListForMainPage();
        residenceCommunityArticleOf2ndBoardDtoListForMainPage = residenceCommunityService.get2ndBoardArticleListForMainPage();
        residenceCommunity1stTopicCardArticleMapListAndInfoForMainPage = residenceCommunityService.get1stTopicCardArticleListAndInfoForMainPage();
        residenceCommunity2ndTopicCardArticleMapListAndInfoForMainPage = residenceCommunityService.get2ndTopicCardArticleListAndInfoForMainPage();

        model.addAttribute("accessPermitted", accessPermitted);
        model.addAttribute("registerPermitted", registerPermitted);
        model.addAttribute("boardCount", boardCount);
        model.addAttribute("residenceCommunityBoardDtoList", residenceCommunityBoardDtoList);
        model.addAttribute("residenceCommunityArticleOf1stBoardDtoListForMainPage", residenceCommunityArticleOf1stBoardDtoListForMainPage);
        model.addAttribute("residenceCommunityArticleOf2ndBoardDtoListForMainPage", residenceCommunityArticleOf2ndBoardDtoListForMainPage);
        model.addAttribute("residenceCommunity1stTopicCardArticleMapListAndInfoForMainPage", residenceCommunity1stTopicCardArticleMapListAndInfoForMainPage);
        model.addAttribute("residenceCommunity2ndTopicCardArticleMapListAndInfoForMainPage", residenceCommunity2ndTopicCardArticleMapListAndInfoForMainPage);

        return "residence/community/residenceCommunityMainPage";

    }

    // [ explanations ]

    // 기숙사 커뮤니티 메인 페이지 

    // boardId 에 따라 보여지는 게시판 카테고리가 다름

    // html 뷰

    //

    @RequestMapping("registerResidenceCommunityUserPage")
    public String registerResidenceCommunityUserPage(
        Model model, HttpSession session) {

        if (session != null) {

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

                    ResidenceCommunityUserDto residenceCommunityUserDto = new ResidenceCommunityUserDto();
                    residenceCommunityUserDto = residenceCommunityService.findUserInformationByUserId(sessionStudentDto.getId()); // Dto

                    model.addAttribute("residenceCommunityUserDto", residenceCommunityUserDto);

                }

            }

        }

        model.addAttribute("accessPermitted", accessPermitted);
        model.addAttribute("registerPermitted", registerPermitted);

        }

        return "residence/community/residenceCommunityRegisterUserPage";

    }

    @RequestMapping("registerResidenceCommunityUserCompleted")
    public String registerResidenceCommunityUserCompleted() {

        return "residence/community/registerResidenceCommunityTestCompleted";

    }

    @RequestMapping("editMyProfile")
    public String editMyProfile(
        Model model, HttpSession session, 
        @RequestParam("residenceCommunityUserId") int residenceCommunityUserId) {

        int accessPermitted = 0;
        int registerPermitted = 0;

        if (session != null) {

            if (session.getAttribute("studentLoginInfo") != null) {

                StudentDto sessionStudentDto = (StudentDto)session.getAttribute("studentLoginInfo");
                accessPermitted = residenceCommunityService.checkResidenceCommunityUser(sessionStudentDto.getId());
                registerPermitted = residenceCommunityService.checkConditionAboutCommunityRegister(sessionStudentDto.getId());

                if (accessPermitted == 1) {

                    ResidenceCommunityUserDto residenceCommunityUserDto = new ResidenceCommunityUserDto();
                    residenceCommunityUserDto = residenceCommunityService.findUserInformationByUserId(sessionStudentDto.getId()); // Dto

                    model.addAttribute("residenceCommunityUserDto", residenceCommunityUserDto);

                }

            }

        }

        model.addAttribute("accessPermitted", accessPermitted);
        model.addAttribute("registerPermitted", registerPermitted);

        return "residence/community/residenceCommunityEditMyProfile";

    }

    // [ explanations ]

    // 기숙사 커뮤니티 회원 등록 전용 페이지 (모달 페이지로 수정될 수 있음)

    // html 뷰

    //

    @RequestMapping("boardPage")
    public String boardPage(
        Model model, HttpSession session, 
        @RequestParam("boardId") int boardId,
        @RequestParam(value = "currentPage", required = false, defaultValue = "1") int currentPage,
        @RequestParam(value = "articleCountForPage", required = false, defaultValue = "10") int articleCountForPage,
        @RequestParam(value = "searchOption", required = false) String searchOption,
        @RequestParam(value = "searchWord", required = false) String searchWord
    ) {

        int accessPermitted = 0;
        int registerPermitted = 0;
        int boardCount = 0;
        ResidenceCommunityBoardDto residenceCommunityBoardDto = new ResidenceCommunityBoardDto();
        List<ResidenceCommunityBoardDto> residenceCommunityBoardDtoList = new ArrayList<>();
        List<Map<String, Object>> residenceCommunity1stTopicCardArticleMapListAndInfoForMainPage = new ArrayList<>();
        List<Map<String, Object>> residenceCommunity2ndTopicCardArticleMapListAndInfoForMainPage = new ArrayList<>();
        int totalArticleCountForBoard = 0;

        if (boardId == 1) {

            totalArticleCountForBoard = residenceCommunityService.getArticleCountOf1stBoard(searchOption, searchWord);

        } else if (boardId == 2) {

            totalArticleCountForBoard = residenceCommunityService.getArticleCountOf2ndBoard(searchOption, searchWord);

        } else if (boardId == 3) {

            totalArticleCountForBoard = residenceCommunityService.getArticleCountOf3rdBoard(searchOption, searchWord);

        }

        int lastPageAffectedByPageCountSetting = (int)Math.ceil(totalArticleCountForBoard / (articleCountForPage * 1.0)); // 계산식을 만들어야 됨 
        int startPageOnPageBar = ((currentPage - 1) / 5) * 5 + 1;
        int endPageOnPageBar = ((currentPage - 1) / 5) * 5 + 5;
        String searchQuery = "";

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

                    ResidenceCommunityUserDto residenceCommunityUserDto = new ResidenceCommunityUserDto();
                    residenceCommunityUserDto = residenceCommunityService.findUserInformationByUserId(sessionStudentDto.getId()); // Dto

                    model.addAttribute("residenceCommunityUserDto", residenceCommunityUserDto);

                }

            }

        }

        boardCount = residenceCommunityService.countsOfBoard();

        residenceCommunityBoardDto = residenceCommunityService.findBoardInfo(boardId);
        residenceCommunityBoardDtoList = residenceCommunityService.findAllBoardInfos();

        if (endPageOnPageBar > lastPageAffectedByPageCountSetting) {

            endPageOnPageBar = lastPageAffectedByPageCountSetting;

        }

        if (endPageOnPageBar <= 0) {

            endPageOnPageBar = 1;

        }

        if (searchOption != null) {

            searchQuery = searchQuery + "&searchOption=" + searchOption;

        }

        if (searchWord != null) {

            searchQuery = searchQuery + "&searchWord=" + URLEncoder.encode(searchWord, StandardCharsets.UTF_8);

        } 

        if (boardId == 1) {

            List<ResidenceCommunityArticleOf1stBoardDto> residenceCommunityArticleOf1stBoardDtoList = 
            residenceCommunityService.get1stBoardArticleListForPage(searchOption, searchWord, currentPage, articleCountForPage);

            List<Map<String, Object>> residenceCommunityArticleIdAndUserNicknameOn1stBoardDtoList =
            residenceCommunityService.getWriterInfoAndArticleInfoAboutArticleOn1stBoard(searchOption, searchWord, currentPage, articleCountForPage);

            model.addAttribute("residenceCommunityArticleOf1stBoardDtoList", residenceCommunityArticleOf1stBoardDtoList); // Dto + List
            model.addAttribute("residenceCommunityArticleIdAndUserNicknameOn1stBoardDtoList", residenceCommunityArticleIdAndUserNicknameOn1stBoardDtoList);
            // List + Map

        } else if (boardId == 2) {

            List<ResidenceCommunityArticleOf2ndBoardDto> residenceCommunityArticleOf2ndBoardDtoList = 
            residenceCommunityService.get2ndBoardArticleListForPage(searchOption, searchWord, currentPage, articleCountForPage);

            List<Map<String, Object>> residenceCommunityArticleIdAndUserNicknameOn2ndBoardDtoList =
            residenceCommunityService.getWriterInfoAndArticleInfoAboutArticleOn2ndBoard(searchOption, searchWord, currentPage, articleCountForPage);

            model.addAttribute("residenceCommunityArticleOf2ndBoardDtoList", residenceCommunityArticleOf2ndBoardDtoList); // Dto + List
            model.addAttribute("residenceCommunityArticleIdAndUserNicknameOn2ndBoardDtoList", residenceCommunityArticleIdAndUserNicknameOn2ndBoardDtoList);
            // List + Map

        } else if (boardId == 3) {

            List<ResidenceCommunityArticleOf3rdBoardDto> residenceCommunityArticleOf3rdBoardDtoList = 
            residenceCommunityService.get3rdBoardArticleListForPage(searchOption, searchWord, currentPage, articleCountForPage);

            List<Map<String, Object>> residenceCommunityArticleIdAndUserNicknameOn3rdBoardDtoList =
            residenceCommunityService.getWriterInfoAndArticleInfoAboutArticleOn3rdBoard(searchOption, searchWord, currentPage, articleCountForPage);

            model.addAttribute("residenceCommunityArticleOf3rdBoardDtoList", residenceCommunityArticleOf3rdBoardDtoList); // Dto + List
            model.addAttribute("residenceCommunityArticleIdAndUserNicknameOn3rdBoardDtoList", residenceCommunityArticleIdAndUserNicknameOn3rdBoardDtoList);
            // List + Map

        }

        residenceCommunity1stTopicCardArticleMapListAndInfoForMainPage = residenceCommunityService.get1stTopicCardArticleListAndInfoForMainPage();
        residenceCommunity2ndTopicCardArticleMapListAndInfoForMainPage = residenceCommunityService.get2ndTopicCardArticleListAndInfoForMainPage();

        model.addAttribute("accessPermitted", accessPermitted);
        model.addAttribute("registerPermitted", registerPermitted);
        model.addAttribute("boardCount", boardCount);
        model.addAttribute("residenceCommunityBoardDto", residenceCommunityBoardDto); // Dto
        model.addAttribute("residenceCommunityBoardDtoList", residenceCommunityBoardDtoList); // Dto + List
        model.addAttribute("totalArticleCountForBoard", totalArticleCountForBoard);
        model.addAttribute("lastPageAffectedByPageCountSetting", lastPageAffectedByPageCountSetting);
        model.addAttribute("startPageOnPageBar", startPageOnPageBar);
        model.addAttribute("endPageOnPageBar", endPageOnPageBar);
        model.addAttribute("searchQuery", searchQuery);
        model.addAttribute("searchOption", searchOption);
        model.addAttribute("searchWord", searchWord);
        model.addAttribute("currentPage", currentPage);
        model.addAttribute("articleCountForPage", articleCountForPage);
        model.addAttribute("boardId", boardId);
        model.addAttribute("residenceCommunity1stTopicCardArticleMapListAndInfoForMainPage", residenceCommunity1stTopicCardArticleMapListAndInfoForMainPage);
        model.addAttribute("residenceCommunity2ndTopicCardArticleMapListAndInfoForMainPage", residenceCommunity2ndTopicCardArticleMapListAndInfoForMainPage);

        return "residence/community/residenceCommunityBoardPage";

    }

    // [ explanations ]

    // 기숙사 커뮤니티 게시판으로 보여지는 페이지 

    // 기숙사 회원 상태 체크 코드 (test 부분에 있음)

    // boardCount 는 존재하는 게시판 종류의 개수

    // residenceCommunityBoardDto 로 해당 게시판의 정보 얻고 보여줌

    // residenceCommunityBoardDtoList 는 존재하는 모든 게시판들의 모든 정보

    // totalArticleCountForBoard 는 해당 게시판들의 존재하는 전체 글 개수

    // lastPageAffectedByPageCountSetting 는 totalArticleCountForBoard 를 통해 구할 수 있는 총 페이지의 개수

    // startPageOnPageBar 는 해당 조건을 통한, 현재 페이지 바의 첫 페이지 번호
    // endPageOnPageBar 는 해당 조건을 통한, 현재 페이지 바의 마지막 페이지 번호

    // searchQuery 는 페이지 뒤에 붙는 쿼리 (검색 옵션과 검색 키워드가 담김)
    // searchWord 는 검색어 (검색어 없을 시 null)

    // residenceCommunityArticleOf/(~~~)/BoardDtoList 는 해당 조건을 통해 구한 모든 게시글들의 속성의 결과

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

                if (residenceCommunityService.checkUserIdForResidenceCommunity(sessionStudentDto.getId()) == 0) {

                    int registerCondition = 0;

                    if (residenceCommunityService.checkRegisterConditionForUnivId(sessionStudentDto.getId()) >= 1) {

                        registerCondition = 1;

                    }

                    residenceCommunityService.residenceCommunityUserInfoSettings(sessionStudentDto.getId(), registerCondition);

                }

                accessPermitted = residenceCommunityService.checkResidenceCommunityUser(sessionStudentDto.getId());
                registerPermitted = residenceCommunityService.checkConditionAboutCommunityRegister(sessionStudentDto.getId());
                residenceCommunityUserId = sessionStudentDto.getId();

                if (accessPermitted == 1) {

                    ResidenceCommunityUserDto residenceCommunityUserDto = new ResidenceCommunityUserDto();
                    residenceCommunityUserDto = residenceCommunityService.findUserInformationByUserId(sessionStudentDto.getId()); // Dto

                    model.addAttribute("residenceCommunityUserDto", residenceCommunityUserDto);

                }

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
        Model model, HttpSession session, 
        @RequestParam("boardId") int boardId, @RequestParam("articleId") int articleId,
        @RequestParam(value = "currentPage", required = false, defaultValue = "1") int currentPage,
        @RequestParam(value = "articleCountForPage", required = false, defaultValue = "10") int articleCountForPage,
        @RequestParam(value = "searchOption", required = false) String searchOption,
        @RequestParam(value = "searchWord", required = false) String searchWord
    ) {

        int accessPermitted = 0;
        int registerPermitted = 0;
        int residenceCommunityUserId = 0;
        int boardCount = 0;
        ResidenceCommunityBoardDto residenceCommunityBoardDto = new ResidenceCommunityBoardDto();
        List<ResidenceCommunityBoardDto> residenceCommunityBoardDtoList = new ArrayList<>();
        List<Map<String, Object>> residenceCommunity1stTopicCardArticleMapListAndInfoForMainPage = new ArrayList<>();
        List<Map<String, Object>> residenceCommunity2ndTopicCardArticleMapListAndInfoForMainPage = new ArrayList<>();
        String searchQuery = "";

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
                residenceCommunityUserId = sessionStudentDto.getId();

                if (accessPermitted == 1) {

                    ResidenceCommunityUserDto residenceCommunityUserDto = new ResidenceCommunityUserDto();
                    residenceCommunityUserDto = residenceCommunityService.findUserInformationByUserId(sessionStudentDto.getId()); // Dto

                    model.addAttribute("residenceCommunityUserDto", residenceCommunityUserDto);

                }

            }

        }

        boardCount = residenceCommunityService.countsOfBoard();

        residenceCommunityBoardDto = residenceCommunityService.findBoardInfo(boardId);
        residenceCommunityBoardDtoList = residenceCommunityService.findAllBoardInfos();

        if (searchOption != null) {

            searchQuery = searchQuery + "&searchOption=" + searchOption;

        }

        if (searchWord != null) {

            searchQuery = searchQuery + "&searchWord=" + URLEncoder.encode(searchWord, StandardCharsets.UTF_8);

        } 

        System.out.println("searchQuery = " + searchQuery);

        if (boardId == 1) {

            ResidenceCommunityArticleOf1stBoardDto residenceCommunityArticleOf1stBoardDto = new ResidenceCommunityArticleOf1stBoardDto();
            residenceCommunityArticleOf1stBoardDto = residenceCommunityService.getArticleFrom1stBoardByArticleId(articleId);
            model.addAttribute("residenceCommunityArticleOf1stBoardDto", residenceCommunityArticleOf1stBoardDto); // Dto

            Map<String, Object> infosAboutArticleOn1stBoard = new HashMap<>();
            infosAboutArticleOn1stBoard = residenceCommunityService.getWriterInfoAndArticleInfoFrom1stBoardByArticleId(articleId);
            model.addAttribute("infosAboutArticleOn1stBoard", infosAboutArticleOn1stBoard); // Map --- Dto

            int totalCommentCountForArticleOn1stBoard = residenceCommunityService.totalCommentCountForArticleOn1stBoard(articleId);
            model.addAttribute("totalCommentCountForArticleOn1stBoard", totalCommentCountForArticleOn1stBoard);

            ResidenceCommunityArticleOf1stBoardDto previousResidenceCommunityArticleOf1stBoardDto =
            new ResidenceCommunityArticleOf1stBoardDto();
            previousResidenceCommunityArticleOf1stBoardDto = residenceCommunityService.getPreviousArticleOn1stBoardByArticleId(articleId);
            model.addAttribute("previousResidenceCommunityArticleOf1stBoardDto", previousResidenceCommunityArticleOf1stBoardDto); // Dto

            Map<String, Object> infosAboutPreviousArticleOn1stBoard = new HashMap<>();
            infosAboutPreviousArticleOn1stBoard = residenceCommunityService.getWriterAndArticleInfosAboutPreviousArticleOn1stBoardByArticleId(articleId);
            model.addAttribute("infosAboutPreviousArticleOn1stBoard", infosAboutPreviousArticleOn1stBoard); // Map --- Dto

            ResidenceCommunityArticleOf1stBoardDto nextResidenceCommunityArticleOf1stBoardDto =
            new ResidenceCommunityArticleOf1stBoardDto();
            nextResidenceCommunityArticleOf1stBoardDto = residenceCommunityService.getNextArticleOn1stBoardByArticleId(articleId);
            model.addAttribute("nextResidenceCommunityArticleOf1stBoardDto", nextResidenceCommunityArticleOf1stBoardDto); // Dto

            Map<String, Object> infosAboutNextArticleOn1stBoard = new HashMap<>();
            infosAboutNextArticleOn1stBoard = residenceCommunityService.getWriterAndArticleInfosAboutNextArticleOn1stBoardByArticleId(articleId);
            model.addAttribute("infosAboutNextArticleOn1stBoard", infosAboutNextArticleOn1stBoard); // Map --- Dto

            List<ResidenceCommunityCommentOf1stBoardDto> residenceCommunityCommentOf1stBoardDtoList =
            residenceCommunityService.get1stBoardCommentListOnArticle(articleId);
            model.addAttribute("residenceCommunityCommentOf1stBoardDtoList", residenceCommunityCommentOf1stBoardDtoList); // Dto + List

            List<Map<String, Object>> infosAboutCommentsOn1stBoardList = new ArrayList<>();
            infosAboutCommentsOn1stBoardList = residenceCommunityService.get1stBoardCommentInfoAndWriterInfoListOnArticle(articleId);
            model.addAttribute("infosAboutCommentsOn1stBoardList", infosAboutCommentsOn1stBoardList); // List --- Map --- Dto


        } else if (boardId == 2) {

            ResidenceCommunityArticleOf2ndBoardDto residenceCommunityArticleOf2ndBoardDto = new ResidenceCommunityArticleOf2ndBoardDto();
            residenceCommunityArticleOf2ndBoardDto = residenceCommunityService.getArticleFrom2ndBoardByArticleId(articleId);
            model.addAttribute("residenceCommunityArticleOf2ndBoardDto", residenceCommunityArticleOf2ndBoardDto); // Dto

            Map<String, Object> infosAboutArticleOn2ndBoard = new HashMap<>();
            infosAboutArticleOn2ndBoard = residenceCommunityService.getWriterInfoAndArticleInfoFrom2ndBoardByArticleId(articleId);
            model.addAttribute("infosAboutArticleOn2ndBoard", infosAboutArticleOn2ndBoard); // Map --- Dto

            int totalCommentCountForArticleOn2ndBoard = residenceCommunityService.totalCommentCountForArticleOn2ndBoard(articleId);
            model.addAttribute("totalCommentCountForArticleOn2ndBoard", totalCommentCountForArticleOn2ndBoard);

            ResidenceCommunityArticleOf2ndBoardDto previousResidenceCommunityArticleOf2ndBoardDto =
            new ResidenceCommunityArticleOf2ndBoardDto();
            previousResidenceCommunityArticleOf2ndBoardDto = residenceCommunityService.getPreviousArticleOn2ndBoardByArticleId(articleId);
            model.addAttribute("previousResidenceCommunityArticleOf2ndBoardDto", previousResidenceCommunityArticleOf2ndBoardDto); // Dto
            
            Map<String, Object> infosAboutPreviousArticleOn2ndBoard = new HashMap<>();
            infosAboutPreviousArticleOn2ndBoard = residenceCommunityService.getWriterAndArticleInfosAboutPreviousArticleOn2ndBoardByArticleId(articleId);
            model.addAttribute("infosAboutPreviousArticleOn2ndBoard", infosAboutPreviousArticleOn2ndBoard); // Map --- Dto

            ResidenceCommunityArticleOf2ndBoardDto nextResidenceCommunityArticleOf2ndBoardDto =
            new ResidenceCommunityArticleOf2ndBoardDto();
            nextResidenceCommunityArticleOf2ndBoardDto = residenceCommunityService.getNextArticleOn2ndBoardByArticleId(articleId);
            model.addAttribute("nextResidenceCommunityArticleOf2ndBoardDto", nextResidenceCommunityArticleOf2ndBoardDto); // Dto

            Map<String, Object> infosAboutNextArticleOn2ndBoard = new HashMap<>();
            infosAboutNextArticleOn2ndBoard = residenceCommunityService.getWriterAndArticleInfosAboutNextArticleOn2ndBoardByArticleId(articleId);
            model.addAttribute("infosAboutNextArticleOn2ndBoard", infosAboutNextArticleOn2ndBoard); // Map --- Dto

            List<ResidenceCommunityCommentOf2ndBoardDto> residenceCommunityCommentOf2ndBoardDtoList =
            residenceCommunityService.get2ndBoardCommentListOnArticle(articleId);
            model.addAttribute("residenceCommunityCommentOf2ndBoardDtoList", residenceCommunityCommentOf2ndBoardDtoList); // Dto + List

            List<Map<String, Object>> infosAboutCommentsOn2ndBoardList = new ArrayList<>();
            infosAboutCommentsOn2ndBoardList = residenceCommunityService.get2ndBoardCommentInfoAndWriterInfoListOnArticle(articleId);
            model.addAttribute("infosAboutCommentsOn2ndBoardList", infosAboutCommentsOn2ndBoardList); // List --- Map --- Dto

        } else if (boardId == 3) {

            ResidenceCommunityArticleOf3rdBoardDto residenceCommunityArticleOf3rdBoardDto = new ResidenceCommunityArticleOf3rdBoardDto();
            residenceCommunityArticleOf3rdBoardDto = residenceCommunityService.getArticleFrom3rdBoardByArticleId(articleId);
            model.addAttribute("residenceCommunityArticleOf3rdBoardDto", residenceCommunityArticleOf3rdBoardDto); // Dto

            Map<String, Object> infosAboutArticleOn3rdBoard = new HashMap<>();
            infosAboutArticleOn3rdBoard = residenceCommunityService.getWriterInfoAndArticleInfoFrom3rdBoardByArticleId(articleId);
            model.addAttribute("infosAboutArticleOn3rdBoard", infosAboutArticleOn3rdBoard); // Map --- Dto

            int totalCommentCountForArticleOn3rdBoard = residenceCommunityService.totalCommentCountForArticleOn3rdBoard(articleId);
            model.addAttribute("totalCommentCountForArticleOn3rdBoard", totalCommentCountForArticleOn3rdBoard);

            ResidenceCommunityArticleOf3rdBoardDto previousResidenceCommunityArticleOf3rdBoardDto =
            new ResidenceCommunityArticleOf3rdBoardDto();
            previousResidenceCommunityArticleOf3rdBoardDto = residenceCommunityService.getPreviousArticleOn3rdBoardByArticleId(articleId);
            model.addAttribute("previousResidenceCommunityArticleOf3rdBoardDto", previousResidenceCommunityArticleOf3rdBoardDto); // Dto

            Map<String, Object> infosAboutPreviousArticleOn3rdBoard = new HashMap<>();
            infosAboutPreviousArticleOn3rdBoard = residenceCommunityService.getWriterAndArticleInfosAboutPreviousArticleOn3rdBoardByArticleId(articleId);
            model.addAttribute("infosAboutPreviousArticleOn3rdBoard", infosAboutPreviousArticleOn3rdBoard); // Map --- Dto


            ResidenceCommunityArticleOf3rdBoardDto nextResidenceCommunityArticleOf3rdBoardDto =
            new ResidenceCommunityArticleOf3rdBoardDto();
            nextResidenceCommunityArticleOf3rdBoardDto = residenceCommunityService.getNextArticleOn3rdBoardByArticleId(articleId);
            model.addAttribute("nextResidenceCommunityArticleOf3rdBoardDto", nextResidenceCommunityArticleOf3rdBoardDto); // Dto

            Map<String, Object> infosAboutNextArticleOn3rdBoard = new HashMap<>();
            infosAboutNextArticleOn3rdBoard = residenceCommunityService.getWriterAndArticleInfosAboutNextArticleOn3rdBoardByArticleId(articleId);
            model.addAttribute("infosAboutNextArticleOn3rdBoard", infosAboutNextArticleOn3rdBoard); // Map --- Dto


            List<ResidenceCommunityCommentOf3rdBoardDto> residenceCommunityCommentOf3rdBoardDtoList =
            residenceCommunityService.get3rdBoardCommentListOnArticle(articleId);
            model.addAttribute("residenceCommunityCommentOf3rdBoardDtoList", residenceCommunityCommentOf3rdBoardDtoList); // Dto + List


            List<Map<String, Object>> infosAboutCommentsOn3rdBoardList = new ArrayList<>();
            infosAboutCommentsOn3rdBoardList = residenceCommunityService.get3rdBoardCommentInfoAndWriterInfoListOnArticle(articleId);
            model.addAttribute("infosAboutCommentsOn3rdBoardList", infosAboutCommentsOn3rdBoardList); // List --- Map --- Dto

        }

        residenceCommunity1stTopicCardArticleMapListAndInfoForMainPage = residenceCommunityService.get1stTopicCardArticleListAndInfoForMainPage();
        residenceCommunity2ndTopicCardArticleMapListAndInfoForMainPage = residenceCommunityService.get2ndTopicCardArticleListAndInfoForMainPage();

        model.addAttribute("accessPermitted", accessPermitted);
        model.addAttribute("registerPermitted", registerPermitted);
        model.addAttribute("residenceCommunityUserId", residenceCommunityUserId);
        model.addAttribute("boardCount", boardCount);
        model.addAttribute("residenceCommunityBoardDto", residenceCommunityBoardDto);
        model.addAttribute("residenceCommunityBoardDtoList", residenceCommunityBoardDtoList);
        model.addAttribute("searchQuery", searchQuery);
        model.addAttribute("searchOption", searchOption);
        model.addAttribute("searchWord", searchWord);
        model.addAttribute("currentPage", currentPage);
        model.addAttribute("articleCountForPage", articleCountForPage);
        model.addAttribute("boardId", boardId);
        model.addAttribute("articleId", articleId);
        model.addAttribute("residenceCommunity1stTopicCardArticleMapListAndInfoForMainPage", residenceCommunity1stTopicCardArticleMapListAndInfoForMainPage);
        model.addAttribute("residenceCommunity2ndTopicCardArticleMapListAndInfoForMainPage", residenceCommunity2ndTopicCardArticleMapListAndInfoForMainPage);

        return "residence/community/residenceCommunityArticlePage";

    }

    // [ explanations ]

    // 게시글 읽기 페이지

    // boardId 와 articleId 에 따라 보여지는 게시글이 다름

    // html 뷰

    //

    @RequestMapping("editArticlePage")
    public String editArticlePage(
        Model model, HttpSession session, 
        @RequestParam("boardId") int boardId, @RequestParam("articleId") int articleId
    ) {

        int accessPermitted = 0;
        int registerPermitted = 0;
        int residenceCommunityUserId = 0;
        ResidenceCommunityBoardDto residenceCommunityBoardDto = new ResidenceCommunityBoardDto();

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

                    ResidenceCommunityUserDto residenceCommunityUserDto = new ResidenceCommunityUserDto();
                    residenceCommunityUserDto = residenceCommunityService.findUserInformationByUserId(sessionStudentDto.getId()); // Dto

                    model.addAttribute("residenceCommunityUserDto", residenceCommunityUserDto);

                }

            }

        }

        residenceCommunityBoardDto = residenceCommunityService.findBoardInfo(boardId); // Dto

        if (boardId == 1) {

            ResidenceCommunityArticleOf1stBoardDto residenceCommunityArticleOf1stBoardDto = new ResidenceCommunityArticleOf1stBoardDto();
            residenceCommunityArticleOf1stBoardDto = residenceCommunityService.getArticleFrom1stBoardByArticleId(articleId);
            model.addAttribute("residenceCommunityArticleOf1stBoardDto", residenceCommunityArticleOf1stBoardDto); // Dto

        } else if (boardId == 2) {

            ResidenceCommunityArticleOf2ndBoardDto residenceCommunityArticleOf2ndBoardDto = new ResidenceCommunityArticleOf2ndBoardDto();
            residenceCommunityArticleOf2ndBoardDto = residenceCommunityService.getArticleFrom2ndBoardByArticleId(articleId);
            model.addAttribute("residenceCommunityArticleOf2ndBoardDto", residenceCommunityArticleOf2ndBoardDto); // Dto

        } else if (boardId == 3) {

            ResidenceCommunityArticleOf3rdBoardDto residenceCommunityArticleOf3rdBoardDto = new ResidenceCommunityArticleOf3rdBoardDto();
            residenceCommunityArticleOf3rdBoardDto = residenceCommunityService.getArticleFrom3rdBoardByArticleId(articleId);
            model.addAttribute("residenceCommunityArticleOf3rdBoardDto", residenceCommunityArticleOf3rdBoardDto); // Dto

        } 
        
        // 나중에 "residenceCommunityArticleOf3rdBoardDto" 이 부분을 "residenceCommunityArticleOfBoardDto" 로 일괄 통일시킬 수도 있음
        // 통일 시 html 코드 낭비가 적을 거라고 판단했기 때문... 일단은 코드 확실성을 위해 이 부분은 향후 수정 (여유될 시)

        model.addAttribute("accessPermitted", accessPermitted);
        model.addAttribute("registerPermitted", registerPermitted);
        model.addAttribute("residenceCommunityUserId", residenceCommunityUserId);
        model.addAttribute("residenceCommunityBoardDto", residenceCommunityBoardDto);
        
        model.addAttribute("boardId", boardId);
        model.addAttribute("articleId", articleId);

        return "residence/community/residenceCommunityEditArticlePage";
        
    }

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

    @RequestMapping("withdrawMyResidenceCommunityUserStatusCompleted")
    public String withdrawMyResidenceCommunityUserStatus() {

        return "residence/community/withdrawResidenceCommunityCompletedTest";

    }

    @RequestMapping("registerResidenceCommunityUserProcess")
    public String registerUserOnResidenceCommunityProcess(
        @RequestParam("residenceStudentId") int residenceStudentId,
        @RequestParam("nickname") String nickname,
        @RequestParam(value = "profileImage", required = false) String profileImage,
        @RequestParam("profileIntroduction") String profileIntroduction
    ) {

        ResidenceCommunityUserDto residenceCommunityUserDto = new ResidenceCommunityUserDto();

        residenceCommunityUserDto.setResidenceStudentId(residenceStudentId);
        residenceCommunityUserDto.setNickname(nickname);
        residenceCommunityUserDto.setProfileImage(profileImage);
        residenceCommunityUserDto.setProfileIntroduction(profileIntroduction);

        residenceCommunityService.registerResidenceCommunityUserAndInsertUserInformation(residenceCommunityUserDto);
        residenceCommunityService.activateResidenceCommunityMemberCondition(residenceStudentId);

        return "redirect:/residence/community/registerResidenceCommunityUserCompleted";

    }

    @RequestMapping("editMyProfileProcess")
    public String editMyProfileProcess(
        @RequestParam("residenceStudentId") int residenceStudentId,
        @RequestParam("nickname") String nickname,
        @RequestParam("profileIntroduction") String profileIntroduction
    ) {

        ResidenceCommunityUserDto residenceCommunityUserDto = new ResidenceCommunityUserDto();

        residenceCommunityUserDto.setResidenceStudentId(residenceStudentId);
        residenceCommunityUserDto.setNickname(nickname);
        residenceCommunityUserDto.setProfileIntroduction(profileIntroduction);

        residenceCommunityService.editUserInformationByUserId(residenceCommunityUserDto);

        return "redirect:/residence/community/mainPage";

    }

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

        return "redirect:/residence/community/boardPage?boardId=" + boardId;

    }

    // [ explanations ]

    // 글을 쓰기 위한 과정

    // 글을 쓰기 위한 각종 parameter 들을 받고, 게시판의 번호에 따라 양식에 맞춰 데이터베이스에 값을 넣어 줌.

    // 글을 썼을 때, 제목 및 내용에 아무것도 안 쓰고 action 을 취할 시 error page 가 뜨는지 안 뜨는지 검증해봐야 됨.

    // 글을 쓴 후, 해당 boardId 게시판으로 리다이렉트

    @RequestMapping("editArticleProcess")
    public String editArticleProcess(
        @RequestParam("boardId") int boardId, @RequestParam("articleId") int articleId,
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

            ResidenceCommunityArticleOf1stBoardDto residenceCommunityArticleOf1stBoardDto = new ResidenceCommunityArticleOf1stBoardDto();

            residenceCommunityArticleOf1stBoardDto.setId(articleId);
            residenceCommunityArticleOf1stBoardDto.setTitle(title);
            residenceCommunityArticleOf1stBoardDto.setContent(content);
            residenceCommunityArticleOf1stBoardDto.setIsTitlePublicOnMainPage(isTitlePublicOnMainPage);
            residenceCommunityArticleOf1stBoardDto.setIsUserResidenceInfoPublic(isUserResidenceInfoPublic);
            residenceCommunityArticleOf1stBoardDto.setIsProfileOfArticleWriterPublic(isProfileOfArticleWriterPublic);

            residenceCommunityService.editArticleOn1stBoardByArticleId(residenceCommunityArticleOf1stBoardDto);

        } else if (boardId == 2) {

            ResidenceCommunityArticleOf2ndBoardDto residenceCommunityArticleOf2ndBoardDto = new ResidenceCommunityArticleOf2ndBoardDto();

            residenceCommunityArticleOf2ndBoardDto.setId(articleId);
            residenceCommunityArticleOf2ndBoardDto.setTitle(title);
            residenceCommunityArticleOf2ndBoardDto.setContent(content);
            residenceCommunityArticleOf2ndBoardDto.setIsTitlePublicOnMainPage(isTitlePublicOnMainPage);
            residenceCommunityArticleOf2ndBoardDto.setIsUserResidenceInfoPublic(isUserResidenceInfoPublic);
            residenceCommunityArticleOf2ndBoardDto.setIsProfileOfArticleWriterPublic(isProfileOfArticleWriterPublic);
            residenceCommunityArticleOf2ndBoardDto.setAreItemsRegistered(areItemsRegistered);
            residenceCommunityArticleOf2ndBoardDto.setIsSharingEnded(isSharingEnded);

            residenceCommunityService.editArticleOn2ndBoardByArticleId(residenceCommunityArticleOf2ndBoardDto);

        } else if (boardId == 3) {

            ResidenceCommunityArticleOf3rdBoardDto residenceCommunityArticleOf3rdBoardDto = new ResidenceCommunityArticleOf3rdBoardDto();
            
            residenceCommunityArticleOf3rdBoardDto.setId(articleId);
            residenceCommunityArticleOf3rdBoardDto.setTitle(title);
            residenceCommunityArticleOf3rdBoardDto.setContent(content);
            residenceCommunityArticleOf3rdBoardDto.setIsTitlePublicOnMainPage(isTitlePublicOnMainPage);
            residenceCommunityArticleOf3rdBoardDto.setIsUserResidenceInfoPublic(isUserResidenceInfoPublic);
            residenceCommunityArticleOf3rdBoardDto.setIsProfileOfArticleWriterPublic(isProfileOfArticleWriterPublic);
            residenceCommunityArticleOf3rdBoardDto.setIsMemberRecruitingInfoRegistered(isMemberRecruitingInfoRegistered);
            residenceCommunityArticleOf3rdBoardDto.setIsMemberRecruitingEnded(isMemberRecruitingEnded);

            residenceCommunityService.editArticleOn3rdBoardByArticleId(residenceCommunityArticleOf3rdBoardDto);

        }

        String redirString = "";
        redirString = "redirect:/residence/community/articlePage?boardId=";
        redirString = redirString + boardId;
        redirString = redirString + "&articleId=";
        redirString = redirString + articleId;

        return redirString;

    }

    // [ explanations ]

    // 글을 수정하기 위한 과정

    // 글을 수정한 후, 해당 boardId 게시판으로 리다이렉트

    @RequestMapping("deleteArticleProcess")
    public String deleteArticleProcess(
        @RequestParam("boardId") int boardId, @RequestParam("articleId") int articleId
    ) {

        if (boardId == 1) {

            residenceCommunityService.deleteArticleOn1stBoardByArticleId(articleId);

        } else if (boardId == 2) {

            residenceCommunityService.deleteArticleOn2ndBoardByArticleId(articleId);

        } else if (boardId == 3) {

            residenceCommunityService.deleteArticleOn3rdBoardByArticleId(articleId);

        }

        return "redirect:/residence/community/boardPage?boardId=" + boardId;

    }

    // [ explanations ]

    // 글을 삭제하기 위한 과정

    // 글을 삭제한 후, 해당 boardId 게시판으로 리다이렉트



    @RequestMapping("writeCommentOnArticleProcess") // 3차 내용 적용 시 사라짐 (restController 로 전부 이사할 예정)
    public String writeCommentOnArticleProcess(
        @RequestParam("residenceCommunityUserId") int residenceCommunityUserId,
        @RequestParam("boardId") int boardId, @RequestParam("articleId") int articleId,
        @RequestParam("content") String content,
        @RequestParam("isUserResidenceInfoPublic") String isUserResidenceInfoPublic,
        @RequestParam("isProfileOfCommentWriterPublic") String isProfileOfCommentWriterPublic,
        @RequestParam("isCommentOfCommentId") String isCommentOfCommentId
    ) {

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

            residenceCommunityService.writeLogAboutCommentOnArticle(residenceCommunityAllCommentOnArticleLogDto);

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

            residenceCommunityService.writeLogAboutCommentOnArticle(residenceCommunityAllCommentOnArticleLogDto);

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

            residenceCommunityService.writeLogAboutCommentOnArticle(residenceCommunityAllCommentOnArticleLogDto);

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

        String redirString = "";
        redirString = "redirect:/residence/community/articlePage?boardId=";
        redirString = redirString + boardId;
        redirString = redirString + "&articleId=";
        redirString = redirString + articleId;

        return redirString;

    }
    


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



    @RequestMapping("editCommentTest") // 3차 내용 적용 시 사라짐 (restController 로 전부 이사할 예정)
    public String editCommentTest(
        Model model, HttpSession session,
        @RequestParam("boardId") int boardId, @RequestParam("articleId") int articleId, @RequestParam("commentId") int commentId
    ) {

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

                    ResidenceCommunityUserDto residenceCommunityUserDto = new ResidenceCommunityUserDto();
                    residenceCommunityUserDto = residenceCommunityService.findUserInformationByUserId(sessionStudentDto.getId()); // Dto

                    model.addAttribute("residenceCommunityUserDto", residenceCommunityUserDto);

                }

            }

        }

        if (boardId == 1) {

            ResidenceCommunityCommentOf1stBoardDto residenceCommunityCommentOf1stBoardDto = new ResidenceCommunityCommentOf1stBoardDto();
            residenceCommunityCommentOf1stBoardDto = 
            residenceCommunityService.getCommentDtoOn1stBoardByBoardIdAndArticleIdAndCommentId(articleId, commentId);

            model.addAttribute("residenceCommunityCommentOf1stBoardDto", residenceCommunityCommentOf1stBoardDto);

        } else if (boardId == 2) {

            ResidenceCommunityCommentOf2ndBoardDto residenceCommunityCommentOf2ndBoardDto = new ResidenceCommunityCommentOf2ndBoardDto();
            residenceCommunityCommentOf2ndBoardDto =
            residenceCommunityService.getCommentDtoOn2ndBoardByBoardIdAndArticleIdAndCommentId(articleId, commentId);

            model.addAttribute("residenceCommunityCommentOf2ndBoardDto", residenceCommunityCommentOf2ndBoardDto);

        } else if (boardId == 3) {

            ResidenceCommunityCommentOf3rdBoardDto residenceCommunityCommentOf3rdBoardDto = new ResidenceCommunityCommentOf3rdBoardDto();
            residenceCommunityCommentOf3rdBoardDto =
            residenceCommunityService.getCommentDtoOn3rdBoardByBoardIdAndArticleIdAndCommentId(articleId, commentId);

            model.addAttribute("residenceCommunityCommentOf3rdBoardDto", residenceCommunityCommentOf3rdBoardDto);
        
        }

        model.addAttribute("accessPermitted", accessPermitted);
        model.addAttribute("registerPermitted", registerPermitted);

        model.addAttribute("boardId", boardId);
        model.addAttribute("articleId", articleId);
        model.addAttribute("commentId", commentId);

        return "residence/community/editCommentTest";

    }



    @RequestMapping("editCommentProcessTest")
    public String editCommentProcess(
        @RequestParam("boardId") int boardId, @RequestParam("articleId") int articleId, @RequestParam("commentId") int commentId,
        @RequestParam("content") String content,
        @RequestParam("isUserResidenceInfoPublic") String isUserResidenceInfoPublic,
        @RequestParam("isProfileOfCommentWriterPublic") String isProfileOfCommentWriterPublic
    ) {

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

        String redirString = "";
        redirString = "redirect:/residence/community/articlePage?boardId=";
        redirString = redirString + boardId;
        redirString = redirString + "&articleId=";
        redirString = redirString + articleId;
        redirString = redirString + "&commentId=";
        redirString = redirString + commentId;

        return redirString;

    }



    @RequestMapping("deleteCommentProcess") // 3차 내용 적용 시 사라짐 (restController 로 전부 이사할 예정)
    public String deleteCommentProcess(
        @RequestParam("boardId") int boardId, @RequestParam("articleId") int articleId, @RequestParam("commentId") int commentId
    ) {

        if (boardId == 1) {

            residenceCommunityService.deleteCommentOnArticleOn1stBoard(commentId);

        } else if (boardId == 2) {

            residenceCommunityService.deleteCommentOnArticleOn2ndBoard(commentId);

        } else if (boardId == 3) {

            residenceCommunityService.deleteCommentOnArticleOn3rdBoard(commentId);

        }

        String redirString = "";
        redirString = "redirect:/residence/community/articlePage?boardId=";
        redirString = redirString + boardId;
        redirString = redirString + "&articleId=";
        redirString = redirString + articleId;

        return redirString;

    }



    @RequestMapping("commentOfCommentOnArticleTest") // 3차 내용 적용 시 사라짐 (restController 로 전부 이사할 예정)
    public String commentOfCommentOnArticleTest(
        Model model, HttpSession session,
        @RequestParam("boardId") int boardId, @RequestParam("articleId") int articleId, @RequestParam("commentId") int commentId
    ) {

        int accessPermitted = 0;
        int registerPermitted = 0;
        int residenceCommunityUserId = 0;
        ResidenceCommunityBoardDto residenceCommunityBoardDto = new ResidenceCommunityBoardDto();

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

                residenceCommunityUserId = sessionStudentDto.getId();

                if (accessPermitted == 1) {

                    ResidenceCommunityUserDto residenceCommunityUserDto = new ResidenceCommunityUserDto();
                    residenceCommunityUserDto = residenceCommunityService.findUserInformationByUserId(sessionStudentDto.getId()); // Dto

                    model.addAttribute("residenceCommunityUserDto", residenceCommunityUserDto);

                }

            }

        }

        // if 조건으로 대댓글이 가능한지 불가능한지 검토하기

        model.addAttribute("accessPermitted", accessPermitted);
        model.addAttribute("registerPermitted", registerPermitted);
        model.addAttribute("residenceCommunityUserId", residenceCommunityUserId);

        model.addAttribute("boardId", boardId);
        model.addAttribute("articleId", articleId);
        model.addAttribute("commentId", commentId);

        return "residence/community/commentOfCommentOnArticleTest";

    }

    // 대댓글을 쓰는 창



    @RequestMapping("commentOfCommentOnArticleProcessTest") // 3차 내용 적용 시 사라짐 (restController 로 전부 이사할 예정)
    public String commentOfCommentOnArticleProcessTest(
        @RequestParam("residenceCommunityUserId") int residenceCommunityUserId,
        @RequestParam("boardId") int boardId, @RequestParam("articleId") int articleId, @RequestParam("commentId") int commentId,
        @RequestParam("content") String content,
        @RequestParam("isUserResidenceInfoPublic") String isUserResidenceInfoPublic,
        @RequestParam("isProfileOfCommentWriterPublic") String isProfileOfCommentWriterPublic,
        @RequestParam("isCommentOfCommentId") String isCommentOfCommentId
    ) {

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

            residenceCommunityService.writeLogAboutCommentOnArticle(residenceCommunityAllCommentOnArticleLogDto);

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

            residenceCommunityService.writeLogAboutCommentOnArticle(residenceCommunityAllCommentOnArticleLogDto);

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

            residenceCommunityService.writeLogAboutCommentOnArticle(residenceCommunityAllCommentOnArticleLogDto);

            int id = 0; // 임시 매개변수용 (댓글 생성 시 나오는 id)
            id = residenceCommunityCommentOf3rdBoardDto.getId();

            if (!isCommentOfCommentId.equals("Y")) {

                residenceCommunityService.updateCommentOfCommentIdOnArticleOn3rdBoardWhenItIsMainComment(id);

            } else {

                residenceCommunityService.updateCommentOfCommentIdOnArticleOn3rdBoardWhenItIsCommentOfComment(id, commentId);

            }

        }

        String redirString = "";
        redirString = "redirect:/residence/community/articlePage?boardId=";
        redirString = redirString + boardId;
        redirString = redirString + "&articleId=";
        redirString = redirString + articleId;

        return redirString;

    }

    @RequestMapping("withdrawMyResidenceCommunityUserStatusProcess")
    public String withdrawMyResidenceCommunityUserStatusProcess(
        @RequestParam("residenceStudentId") int residenceStudentId
    ) {

        residenceCommunityService.deleteMyResidenceCommunityUserInformation(residenceStudentId);
        residenceCommunityService.deactivateResidenceCommunityMemberCondition(residenceStudentId);

        return "redirect:/residence/community/withdrawMyResidenceCommunityUserStatusCompleted";

    }
    
    // 대댓글을 올리는 과정을 진행하는 창

}
