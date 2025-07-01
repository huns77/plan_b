package com.choongang.univ.internship.mentoring.student.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.internship.mentoring.dto.InternshipMentoringDto;
import com.choongang.univ.internship.mentoring.dto.InternshipMentoringInfoDto;
import com.choongang.univ.internship.mentoring.dto.InternshipMentoringMatchingDto;
import com.choongang.univ.internship.mentoring.dto.InternshipMentoringReviewDto;
import com.choongang.univ.internship.mentoring.student.service.MentoringService;
import com.choongang.univ.portal.dto.DepartmentDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("internship/mentoring/student")
public class MentoringController {

    @Autowired
    private MentoringService mentoringService;

    // 멘토구해요 글목록
    @RequestMapping("findMentorListPage")
    public String findMentorListPage(HttpSession session, Model model) {

        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        if (sessionStudentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/internship/mentoring/student/findMentorListPage"; // 로그인
                                                                                                                     // 안
                                                                                                                     // 되어
                                                                                                                     // 있으면
                                                                                                                     // 로그인
                                                                                                                     // 페이지로
        }

        InternshipMentoringInfoDto infoDto = mentoringService.findMentoringInfoByStudentId(sessionStudentDto.getId());

        if (infoDto == null) {
            return "redirect:/internship/mentoring/student/writeMentoringInfoPage?redirectUrl=/internship/mentoring/findMentorListPage"; // 추가정보
                                                                                                                                         // 없으면
                                                                                                                                         // 작성
                                                                                                                                         // 페이지로
        }

        List<Map<String, Object>> dataList = mentoringService.getMentorArticleList(session);
        model.addAttribute("dataList", dataList);

        List<InternshipMentoringMatchingDto> matching = mentoringService.findMentoringMatchingByInfoId(infoDto.getId());

        if (matching == null) {
            matching = new ArrayList<>(); // null 방지
        }

        model.addAttribute("matching", matching); // 로그인한 사람이 작성한 요청들 model에 넣기

        model.addAttribute("loginUserInfoId", infoDto.getId()); // 로그인한 사용자의 mentoring_info_id

        return "internship/mentoring/findMentorListPage";
    }

    // 멘티구해요 글목록
    @RequestMapping("findMenteeListPage")
    public String findMenteeListPage(HttpSession session, Model model) {

        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        if (sessionStudentDto == null) {
            return "portal/auth/login/studentLoginPage";
        }

        InternshipMentoringInfoDto infoDto = mentoringService.findMentoringInfoByStudentId(sessionStudentDto.getId());

        if (infoDto == null) {
            return "redirect:/internship/mentoring/student/writeMentoringInfoPage";
        }

        List<Map<String, Object>> dataList = mentoringService.getMenteeArticleList(session);
        model.addAttribute("dataList", dataList);

        List<InternshipMentoringMatchingDto> matching = mentoringService.findMentoringMatchingByInfoId(infoDto.getId());

        if (matching == null) {
            matching = new ArrayList<>(); // null 방지
        }

        model.addAttribute("matching", matching); // 로그인한 사람이 작성한 요청들 model에 넣기

        model.addAttribute("loginUserInfoId", infoDto.getId()); // 로그인한 사용자의 mentoring_info_id

        return "internship/mentoring/findMenteeListPage";
    }

    // 멘토링 추가정보 작성하는 페이지
    @RequestMapping("writeMentoringInfoPage")
    public String writeMentoringInfoPage() {

        return "internship/mentoring/writeMentoringInfoPage";
    }

    // 멘토링 추가정보 작성 프로세스
    @RequestMapping("writeMentoringInfoProcess")
    public String writeMentoringInfoProcess(HttpSession session, @ModelAttribute InternshipMentoringInfoDto params) {

        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        if (studentDto == null) {
            return "portal/auth/login/studentLoginPage";
        }

        params.setStudentId(studentDto.getId());

        mentoringService.registerMentoringInfo(params);

        return "internship/mentoring/registerComplete";
    }

    // 멘토링 추가정보 작성 프로세스
    @RequestMapping("registerComplete")
    public String registerComplete() {

        return "internship/mentoring/registerComplete";
    }

    // 멘토구해요 글 작성 페이지
    @RequestMapping("writeFindMentorArticle")
    public String writeFindMentorArticle(HttpSession session) {

        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        if (sessionStudentDto == null) {
            return "portal/auth/login/studentLoginPage";
        }

        InternshipMentoringInfoDto infoDto = mentoringService.findMentoringInfoByStudentId(sessionStudentDto.getId());

        if (infoDto == null) {
            return "redirect:/internship/mentoring/student/writeMentoringInfoPage";
        }

        return "internship/mentoring/writeFindMentorArticle"; // 통과 시 정상 페이지 이동
    }

    // 멘티구해요 글 작성 페이지
    @RequestMapping("writeFindMenteeArticle")
    public String writeFindMenteeArticle(HttpSession session) {

        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        if (sessionStudentDto == null) {
            return "portal/auth/login/studentLoginPage";
        }

        InternshipMentoringInfoDto infoDto = mentoringService.findMentoringInfoByStudentId(sessionStudentDto.getId());

        if (infoDto == null) {
            return "redirect:/internship/mentoring/student/writeMentoringInfoPage";
        }

        return "internship/mentoring/writeFindMenteeArticle";
    }

    // 멘토구해요 글 작성 프로세스
    @RequestMapping("writeFindMentorArticleProcess")
    public String writeFindMentorArticleProcess(
            HttpSession session, InternshipMentoringDto params) {

        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        if (sessionStudentDto == null) {
            return "portal/auth/login/studentLoginPage";
        }

        InternshipMentoringInfoDto aaa = mentoringService.findMentoringInfoByStudentId(sessionStudentDto.getId());

        params.setMentoringInfoId(aaa.getId());
        params.setOpeningDate(LocalDate.now());
        params.setClosingDate(params.getStartDate().minusDays(1));
        params.setDeleteStatus("N");
        params.setWriterType("mentee");

        mentoringService.writeArticle(params);

        return "redirect:/internship/mentoring/student/findMentorListPage";
    }

    // 멘티구해요 글 작성 프로세스
    @RequestMapping("writeFindMenteeArticleProcess")
    public String writeFindMenteeArticleProcess(
            HttpSession session, InternshipMentoringDto params) {
        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        if (sessionStudentDto == null) {
            return "portal/auth/login/studentLoginPage";
        }

        InternshipMentoringInfoDto aaa = mentoringService.findMentoringInfoByStudentId(sessionStudentDto.getId());

        params.setMentoringInfoId(aaa.getId());
        params.setOpeningDate(LocalDate.now());
        params.setClosingDate(params.getStartDate().minusDays(1));
        params.setDeleteStatus("N");
        params.setWriterType("mentor");

        mentoringService.writeArticle(params);

        return "redirect:/internship/mentoring/student/findMenteeListPage";
    }

    // 내 멘토링 현황 페이지
    @RequestMapping("myMentoringPage")
    public String myMentoringPage(HttpSession session, Model model) {
        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (sessionStudentDto == null) {
            return "portal/auth/login/studentLoginPage";
        }

        InternshipMentoringInfoDto infoDtos = mentoringService.findMentoringInfoByStudentId(sessionStudentDto.getId());
        if (infoDtos == null) {
            return "redirect:/internship/mentoring/student/writeMentoringInfoPage";
        }

        model.addAttribute("studentInfo", sessionStudentDto);

        InternshipMentoringInfoDto aaa = mentoringService.getMentoringInfoByStudentId(sessionStudentDto.getId());
        model.addAttribute("mentoringInfo", aaa);

        DepartmentDto departmentDto = mentoringService.getDepartmentByMajorId(sessionStudentDto.getMajor());
        model.addAttribute("departmentInfo", departmentDto);

        InternshipMentoringInfoDto infoDto = mentoringService.findMentoringInfoByStudentId(sessionStudentDto.getId());
        model.addAttribute("mentoringInfo", infoDto);

        // ⬇️ 오늘 날짜를 추가
        model.addAttribute("today", LocalDate.now());

        // 진행 중인 멘토링 가져오기
        List<Map<String, Object>> ongoingMentoringList = mentoringService.getOngoingMentoringList(infoDto.getId(),
                sessionStudentDto.getId());
        model.addAttribute("ongoingMentoringList", ongoingMentoringList);
        model.addAttribute("loginUserInfoId", sessionStudentDto.getId());

        List<InternshipMentoringDto> latestMentorArticle = mentoringService
                .findLatestMentorArticleByInfoId(infoDto.getId());
        model.addAttribute("latestMentorArticle", latestMentorArticle);

        List<InternshipMentoringDto> latestMenteeArticle = mentoringService
                .findLatestMenteeArticleByInfoId(infoDto.getId());
        model.addAttribute("latestMenteeArticle", latestMenteeArticle);

        return "internship/mentoring/myMentoringPage";
    }

    // 내가 쓴 '멘티구해요' 글목록 보는 페이지
    @RequestMapping("myFindMenteeArticlePage")
    public String myFindMenteeArticlePage(HttpSession session, Model model) {

        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        if (sessionStudentDto == null) {
            return "portal/auth/login/studentLoginPage";
        }

        InternshipMentoringInfoDto aaa = mentoringService.findMentoringInfoByStudentId(sessionStudentDto.getId());

        List<InternshipMentoringDto> dataList = mentoringService.getMyFindMenteeArticleListByMentoringId(aaa.getId());

        model.addAttribute("dataList", dataList);

        return "internship/mentoring/myFindMenteeArticlePage";
    }

    // 내가 쓴 '멘토구해요' 글목록 보는 페이지
    @RequestMapping("myFindMentorArticlePage")
    public String myFindMentorArticlePage(HttpSession session, Model model) {

        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        if (sessionStudentDto == null) {
            return "portal/auth/login/studentLoginPage";
        }

        InternshipMentoringInfoDto aaa = mentoringService.findMentoringInfoByStudentId(sessionStudentDto.getId());

        List<InternshipMentoringDto> dataList = mentoringService.getMyFindMentorArticleListByMentoringId(aaa.getId());

        model.addAttribute("dataList", dataList);

        return "internship/mentoring/myFindMentorArticlePage";
    }

    // 내 리뷰 보기
    @RequestMapping("myReviewPage")
    public String myReviewPage() {

        return "internship/mentoring/myReviewPage";
    }

    // 내 멘토링 추가정보 수정하기
    @RequestMapping("updateMyMentoringInfoPage")
    public String updateMyMentoringInfoPage(HttpSession session, Model model) {

        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        InternshipMentoringInfoDto aaa = mentoringService.getMentoringInfoByStudentId(sessionStudentDto.getId());

        model.addAttribute("myInfo", aaa);

        return "internship/mentoring/updateMyMentoringInfoPage";
    }

    // 내 멘토링 추가정보 수정 프로세스
    @RequestMapping("updateMyMentoringInfoProcess")
    public String updateMyMentoringInfoProcess(InternshipMentoringInfoDto params) {

        mentoringService.updateMyMentoringInfo(params);

        return "redirect:/internship/mentoring/student/myMentoringPage";
    }

    // '멘티구해요' 에서 모집글에 신청하는 프로세스
    @RequestMapping("applyMentoringProcessInFindMentee")
    public String applyMentoringProcessInFindMentee(HttpSession session,
            @ModelAttribute InternshipMentoringMatchingDto params) {

        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (sessionStudentDto == null) {
            return "portal/auth/login/studentLoginPage";
        }
        InternshipMentoringInfoDto aaa = mentoringService.findMentoringInfoByStudentId(sessionStudentDto.getId()); // 로그인한
                                                                                                                   // 사람의
                                                                                                                   // 멘토링
                                                                                                                   // 추가정보
        int mentoringInfoId = aaa.getId(); // 로그인한 사람의 멘토링 추가정보ID

        params.setMentoringInfoId(mentoringInfoId); // 멘토링을 신청한 사람의 추가정보 ID
        params.setMatchingStatus("N");

        mentoringService.sendingRequestToMentoringArticle(params); // 신청 테이블에 내 멘토링 정보ID와 해당글ID로 행 만들기

        return "redirect:/internship/mentoring/student/findMenteeListPage";
    }

    // '멘토구해요' 에서 모집글에 신청하는 프로세스
    @RequestMapping("applyMentoringProcessInFindMentor")
    public String applyMentoringProcessInFindMentor(HttpSession session,
            @ModelAttribute InternshipMentoringMatchingDto params) {

        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (sessionStudentDto == null) {
            return "portal/auth/login/studentLoginPage";
        }
        InternshipMentoringInfoDto aaa = mentoringService.findMentoringInfoByStudentId(sessionStudentDto.getId()); // 로그인한
                                                                                                                   // 사람의
                                                                                                                   // 멘토링
                                                                                                                   // 추가정보
        int mentoringInfoId = aaa.getId(); // 로그인한 사람의 멘토링 추가정보ID

        params.setMentoringInfoId(mentoringInfoId); // 멘토링을 신청한 사람의 추가정보 ID
        params.setMatchingStatus("N");

        mentoringService.sendingRequestToMentoringArticle(params); // 신청 테이블에 내 멘토링 정보ID와 해당글ID로 행 만들기

        return "redirect:/internship/mentoring/student/findMentorListPage";
    }

    // '멘티구해요' 글에서 요청 삭제
    @RequestMapping("cancleMatchingRequestInFindMentee")
    public String cancleMatchingRequestInFindMentee(HttpSession session,
            @ModelAttribute InternshipMentoringMatchingDto params) {

        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (sessionStudentDto == null) {
            return "portal/auth/login/studentLoginPage";
        }
        InternshipMentoringInfoDto aaa = mentoringService.findMentoringInfoByStudentId(sessionStudentDto.getId()); // 로그인한
                                                                                                                   // 사람의
                                                                                                                   // 멘토링
                                                                                                                   // 추가정보
        int mentoringInfoId = aaa.getId(); // 로그인한 사람의 멘토링 추가정보ID

        params.setMentoringInfoId(mentoringInfoId);
        mentoringService.cancleMatchingRequest(params); // 신청 테이블에 내 멘토링 정보ID와 해당글ID로 행 만들기

        return "redirect:/internship/mentoring/student/findMenteeListPage";
    }

    // '멘토구해요' 글에서 요청 삭제
    @RequestMapping("cancleMatchingRequestInFindMentor")
    public String cancleMatchingRequestInFindMentor(HttpSession session,
            @ModelAttribute InternshipMentoringMatchingDto params) {

        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (sessionStudentDto == null) {
            return "portal/auth/login/studentLoginPage";
        }
        InternshipMentoringInfoDto aaa = mentoringService.findMentoringInfoByStudentId(sessionStudentDto.getId()); // 로그인한
                                                                                                                   // 사람의
                                                                                                                   // 멘토링
                                                                                                                   // 추가정보
        int mentoringInfoId = aaa.getId(); // 로그인한 사람의 멘토링 추가정보ID

        params.setMentoringInfoId(mentoringInfoId);
        mentoringService.cancleMatchingRequest(params); // 신청 테이블에 내 멘토링 정보ID와 해당글ID로 행 만들기

        return "redirect:/internship/mentoring/student/findMentorListPage";
    }

    // 내가 받은 요청보기
    @RequestMapping("myReceivedRequests")
    public String myReceivedRequests(HttpSession session, Model model) {
        StudentDto loginStudent = (StudentDto) session.getAttribute("studentLoginInfo");
        if (loginStudent == null) {
            return "redirect:/portal/auth/login/studentLoginPage";
        }

        InternshipMentoringInfoDto infoDto = mentoringService.findMentoringInfoByStudentId(loginStudent.getId());
        List<Map<String, Object>> requestList = mentoringService.getReceivedMentoringRequests(infoDto.getId());

        model.addAttribute("requestList", requestList);

        return "internship/mentoring/myReceivedRequests";
    }

    // 매칭하기
    @RequestMapping("matchConfirmProcess")
    public String matchConfirmProcess(@RequestParam("matchingId") int matchingId) {
        mentoringService.matchConfirm(matchingId);
        return "redirect:/internship/mentoring/student/myReceivedRequests";
    }

    // 멘토 구인글 수정 페이지로 이동
    @RequestMapping("updateFindMentorArticlePage/{mentoringId}")
    public String updateFindMentorArticlePage(@PathVariable("mentoringId") int mentoringId, Model model,
            HttpSession session) {
        // 로그인 확인
        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (sessionStudentDto == null) {
            return "redirect:/portal/studentLoginPage";
        }

        // 글 가져오기
        InternshipMentoringDto article = mentoringService.findMentoringArticleById(mentoringId);

        // 본인이 작성한 글인지 확인
        InternshipMentoringInfoDto infoDto = mentoringService.findMentoringInfoByStudentId(sessionStudentDto.getId());
        if (article.getMentoringInfoId() != infoDto.getId()) {
            return "redirect:/internship/mentoring/student/findMentorListPage"; // 권한 없음
        }

        model.addAttribute("article", article);
        return "internship/mentoring/updateFindMentorArticle";
    }

    // 멘토 구인글 수정 처리
    @RequestMapping("updateFindMentorArticleProcess")
    public String updateFindMentorArticleProcess(@ModelAttribute InternshipMentoringDto params, HttpSession session) {
        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (sessionStudentDto == null) {
            return "redirect:/portal/studentLoginPage";
        }

        params.setOpeningDate(LocalDate.now());
        params.setClosingDate(params.getStartDate().minusDays(1));

        mentoringService.updateMentoringArticle(params);

        return "redirect:/internship/mentoring/student/findMentorListPage";
    }

    // 멘티 구인글 수정 페이지로 이동
    @RequestMapping("updateFindMenteeArticlePage/{mentoringId}")
    public String updateFindMenteeArticlePage(@PathVariable("mentoringId") int mentoringId, Model model,
            HttpSession session) {
        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (sessionStudentDto == null) {
            return "redirect:/portal/studentLoginPage";
        }

        InternshipMentoringDto article = mentoringService.findMentoringArticleById(mentoringId);

        InternshipMentoringInfoDto infoDto = mentoringService.findMentoringInfoByStudentId(sessionStudentDto.getId());
        if (article.getMentoringInfoId() != infoDto.getId()) {
            return "redirect:/internship/mentoring/student/findMenteeListPage"; // 권한 없음
        }

        model.addAttribute("article", article);
        return "internship/mentoring/updateFindMenteeArticle";
    }

    // 멘티 구인글 수정 처리
    @RequestMapping("updateFindMenteeArticleProcess")
    public String updateFindMenteeArticleProcess(@ModelAttribute InternshipMentoringDto params, HttpSession session) {
        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (sessionStudentDto == null) {
            return "redirect:/portal/studentLoginPage";
        }

        params.setOpeningDate(LocalDate.now());
        params.setClosingDate(params.getStartDate().minusDays(1));

        mentoringService.updateMentoringArticle(params);

        return "redirect:/internship/mentoring/student/findMenteeListPage";
    }

    @PostMapping("deleteArticleProcess")
    public String deleteArticleProcess(@RequestParam("mentoringId") int mentoringId) {
        mentoringService.markMentoringAsDeleted(mentoringId);
        return "redirect:/internship/mentoring/student/findMenteeListPage";
    }

    // 리뷰 작성 페이지 이동
    @GetMapping("/writeReviewPage")
    public String writeReviewPage(@RequestParam("mentoringId") int mentoringId,
            HttpSession session, Model model) {
        StudentDto sessionStudent = (StudentDto) session.getAttribute("studentLoginInfo");
        if (sessionStudent == null) {
            return "redirect:/portal/studentLoginPage";
        }

        Map<String, Object> reviewInfo = mentoringService.getReviewInfo(mentoringId, sessionStudent.getId());
        model.addAttribute("reviewInfo", reviewInfo);

        model.addAttribute("mentoringInfoId", reviewInfo.get("mentoringInfoId"));
        model.addAttribute("targetId", reviewInfo.get("targetId"));
        model.addAttribute("writerId", sessionStudent.getId());

        return "internship/mentoring/writeReviewPage";
    }

    // 리뷰 등록 처리
    @PostMapping("/writeReviewProcess")
    public String writeReviewProcess(@ModelAttribute InternshipMentoringReviewDto reviewDto, HttpSession session) {
        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (sessionStudentDto == null) {
            return "redirect:/portal/studentLoginPage";
        }

        reviewDto.setWriterId(sessionStudentDto.getId());
        mentoringService.insertReview(reviewDto);

        return "redirect:/internship/mentoring/student/myReviewPage";
    }

    @GetMapping("/myReviewPage")
    public String myReviewPage(HttpSession session, Model model) {
        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (sessionStudentDto == null) {
            return "redirect:/portal/studentLoginPage";
        }

        int writerId = sessionStudentDto.getId();

        // 내가 작성한 리뷰 목록
        List<Map<String, Object>> myReviewList = mentoringService.getMyReviewList(writerId);
        model.addAttribute("myReviewList", myReviewList);

        // mentoringInfoId 추출
        InternshipMentoringInfoDto infoDto = mentoringService.findMentoringInfoByStudentId(writerId);
        if (infoDto != null) {
            List<Map<String, Object>> receivedReviews = mentoringService.getReviewWrittenToMe(infoDto.getId(),
                    writerId);
            model.addAttribute("receivedReviewList", receivedReviews);
        } else {
            model.addAttribute("receivedReviewList", new ArrayList<>());
        }

        return "internship/mentoring/myReviewPage";
    }

}
