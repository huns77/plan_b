package com.choongang.univ.internship.mentoring.student.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.internship.mentoring.dto.InternshipMentoringDto;
import com.choongang.univ.internship.mentoring.dto.InternshipMentoringInfoDto;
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
            return "portal/auth/login/studentLoginPage";  // 로그인 안 되어 있으면 로그인 페이지로
        }

        InternshipMentoringInfoDto infoDto = mentoringService.findMentoringInfoByStudentId(sessionStudentDto.getId());

        if (infoDto == null) {
            return "redirect:/internship/mentoring/student/writeMentoringInfoPage"; // 추가정보 없으면 작성 페이지로
        }

        List<Map<String,Object>> dataList = mentoringService.getMentorArticleList();
        model.addAttribute("dataList", dataList);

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

        List<Map<String,Object>> dataList = mentoringService.getMenteeArticleList();
        model.addAttribute("dataList", dataList);

        return "internship/mentoring/findMenteeListPage";
    }

    // 멘토링 추가정보 작성하는 페이지 
    @RequestMapping("writeMentoringInfoPage")
    public String writeMentoringInfoPage(){   

        return "internship/mentoring/writeMentoringInfoPage";
    }

    // 멘토링 추가정보 작성 프로세스  
    @RequestMapping("writeMentoringInfoProcess")
    public String writeMentoringInfoProcess(HttpSession session, @ModelAttribute InternshipMentoringInfoDto params){  

        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
      
        if (studentDto == null) {
            return "portal/auth/login/studentLoginPage"; 
        }
        
        params.setStudentId(studentDto.getId());

        mentoringService.registerMentoringInfo(params);
        
        return "internship/mentoring/registerComplete";
    }

    // 멘토링 추가정보 작성 프로세스  
    @RequestMapping("registerComplete")
    public String registerComplete(){   

        return "internship/mentoring/registerComplete";
    }

    // 멘토구해요 글 작성 페이지 
    @RequestMapping("writeFindMentorArticle")
    public String writeFindMentorArticle(HttpSession session) {

        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        if (sessionStudentDto == null) {
            return "portal/auth/login/studentLoginPage";  // 로그인 안 되어 있으면 로그인 페이지로
        }

        InternshipMentoringInfoDto infoDto = mentoringService.findMentoringInfoByStudentId(sessionStudentDto.getId());

        if (infoDto == null) {
            return "redirect:/internship/mentoring/student/writeMentoringInfoPage";  // 추가정보가 없으면 작성 페이지로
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
    HttpSession session, InternshipMentoringDto params
    ){

        StudentDto sessionStudentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        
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
        HttpSession session, InternshipMentoringDto params
    ){
        StudentDto sessionStudentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        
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
    public String myMentoringPage(HttpSession session, Model model){

        StudentDto sessionStudentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        
            if (sessionStudentDto == null) {
                return "portal/auth/login/studentLoginPage"; 
            }
        model.addAttribute("studentInfo", sessionStudentDto);

        InternshipMentoringInfoDto aaa = mentoringService.getMentoringInfoByStudentId(sessionStudentDto.getId());
        model.addAttribute("mentoringInfo", aaa);

        DepartmentDto departmentDto = mentoringService.getDepartmentByMajorId(sessionStudentDto.getMajor());
        model.addAttribute("departmentInfo", departmentDto);
        
        return "internship/mentoring/myMentoringPage";
    }

    // 내가 쓴 '멘티구해요' 글목록 보는 페이지 -> @@@@ 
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

    // 내가 쓴 '멘토구해요' 글목록 보는 페이지 -> @@@@ 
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
    public String myReviewPage(){

        return "internship/mentoring/myReviewPage";
    }

    // 내 멘토링 추가정보 수정하기 
    @RequestMapping("updateMyMentoringInfoPage")
    public String updateMyMentoringInfoPage(HttpSession session, Model model){

        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        
        InternshipMentoringInfoDto aaa = mentoringService.getMentoringInfoByStudentId(sessionStudentDto.getId());
        
        model.addAttribute("myInfo", aaa);

        return "internship/mentoring/updateMyMentoringInfoPage";
    }

    // 내 멘토링 추가정보 수정 프로세스 
    @RequestMapping("updateMyMentoringInfoProcess")
    public String updateMyMentoringInfoProcess(InternshipMentoringInfoDto params){

        mentoringService.updateMyMentoringInfo(params);

        return "redirect:/internship/mentoring/student/myMentoringPage";
    }

    
    
}
