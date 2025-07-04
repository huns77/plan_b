package com.choongang.univ.internship.isp.student.controller;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
import com.choongang.univ.internship.isp.dto.IspRecruitDto;
import com.choongang.univ.internship.isp.dto.IspStudentApplicationDto;
import com.choongang.univ.internship.isp.exrelation.service.InternshipServiceImpl;
import com.choongang.univ.internship.isp.student.service.IspApplicationServiceImpl;
import com.choongang.univ.internship.isp.student.service.IspStudentServiceImpl;
import com.choongang.univ.portal.dto.ExRelationDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RequestMapping("internship/isp/student")
@Controller
public class IspStudentController {
    @Autowired
    public IspStudentServiceImpl ispStudentService;
    @Autowired
    public IspApplicationServiceImpl ispApplicationService;
    @Autowired
    public InternshipServiceImpl internshipService;


    // //////////////////////////////// 페이지 /////////////////////////////////////

    @RequestMapping("internshipApplication")
    public String internshipApplication(HttpSession session, Model model,
        @RequestParam(value = "searchOption", required = false) String searchOption,
        @RequestParam(value = "searchWord", required = false) String searchWord,
        @RequestParam(value = "page", required = false, defaultValue = "1") int page){
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto == null){
            // return "/portal/auth/login/studentLoginPage";
            return "redirect:/portal/studentLoginPage?redirectUrl=/internship/isp/student/internshipApplication";
        }

        // 승인된 실습목록
        List<Map<String, Object>> info = ispStudentService.getAllRecruitListForSearch(searchOption, searchWord, (page-1)*10, studentDto.getId());
        model.addAttribute("information", info);


        // 학생신청서(모달용)
        List<IspStudentApplicationDto> applicationList = ispApplicationService.myApplicationList(studentDto.getId());
        model.addAttribute("applicationList", applicationList);

        // 학생신청서(신청 갯수. 모달용)
        int applicationCount = ispApplicationService.myApplicationCount(studentDto.getId());
        model.addAttribute("applicationCount", applicationCount);
        
        Map<Integer, Integer> supportCountMap = new HashMap<>();
        for (IspStudentApplicationDto application : applicationList) {
            int count = ispApplicationService.applicationSupportCount(application.getId());
            supportCountMap.put(application.getId(), count);
        }
        model.addAttribute("applyCount", supportCountMap);


        // 페이징을 위함
        int totalCount = ispStudentService.getArticleTotalCount(searchOption, searchWord);
        int lastPage = (int)Math.ceil(totalCount/10.0);
        int startPage = ((page-1)/5)*5+1;
        int endPage = startPage + 4;
        
        if(endPage > lastPage){
            endPage = lastPage;
        }

        if(endPage == 0){
            endPage = 1;
        }

        String searchQuery = "";
        if(searchOption != null){
            searchQuery += "&searchOption=" + URLEncoder.encode(searchOption, StandardCharsets.UTF_8);
        }
        if(searchWord != null){
            searchQuery += "&searchWord=" + URLEncoder.encode(searchWord, StandardCharsets.UTF_8);
        }



        model.addAttribute("searchQuery", searchQuery);

        model.addAttribute("lastPage", lastPage);
        model.addAttribute("totalCount", totalCount);
        model.addAttribute("startPage", startPage);
        model.addAttribute("endPage", endPage);
        model.addAttribute("currentPage", page);
        
        return "internship/isp/student/internshipApplication";
    }

    // ////////////////////////////////////////////////////////////////////

    // 실습모집 상세보기
    @RequestMapping("detailInternshipInfo")
    public String detailInternshipInfo(
        HttpSession session, 
        Model model,
        @RequestParam("id") int id){
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto == null){
            return "redirect:/portal/studentLoginPage?redirectUrl=/internship/isp/student/internshipApplication";
        }

        List<Map<String, Object>> info = ispStudentService.getAgreeRecruitAllData();
        model.addAttribute("information", info);

        IspRecruitDto ispRecruitDto = internshipService.getRecruitInfo(id);
        model.addAttribute("ispRecruitDto", ispRecruitDto);

        InternshipExRelationDto internshipExRelationDto = internshipService.getExRelationInfo(ispRecruitDto.getExRelationId());
        model.addAttribute("internshipExRelationDto", internshipExRelationDto);
        
        // 학생신청서(모달용)
        List<IspStudentApplicationDto> applicationList = ispApplicationService.myApplicationList(studentDto.getId());
        model.addAttribute("applicationList", applicationList);

        // 학생신청서(신청 갯수. 모달용)
        int applicationCount = ispApplicationService.myApplicationCount(studentDto.getId());
        model.addAttribute("applicationCount", applicationCount);
        
        // 오픈 ai용
        model.addAttribute("recruitId", id);


        return "internship/isp/student/detailInternshipInfo";
    }

    // 신청서 관리 페이지
    @RequestMapping("applicationManagement")
    public String applicationManagement(HttpSession session, Model model){
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if (studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/internship/isp/student/applicationManagement";  // 세션에 로그인 정보 없음
        }
        
        List<IspStudentApplicationDto> applicationList = ispApplicationService.myApplicationList(studentDto.getId());
        model.addAttribute("applicationList", applicationList);

        int applicationCount = ispApplicationService.myApplicationCount(studentDto.getId());
        model.addAttribute("applicationCount", applicationCount);
        
        Map<Integer, Integer> supportCountMap = new HashMap<>();
        for (IspStudentApplicationDto application : applicationList) {
            int count = ispApplicationService.applicationSupportCount(application.getId());
            supportCountMap.put(application.getId(), count);
        }
        model.addAttribute("applyCount", supportCountMap);

        

        return "internship/isp/student/applicationManagement";
    }

    // 신청서 등록페이지
    @RequestMapping("registerApplication")
    public String registerApplication(HttpSession session, Model model){
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if (studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/internship/isp/student/registerApplication";  // 세션에 로그인 정보 없음
        }
        
        model.addAttribute("studentDto", studentDto);

        String major = ispApplicationService.getStudentMajor(studentDto.getId());
        model.addAttribute("major", major);

        return "internship/isp/student/registerApplication";
    }





    // 성적 조회 페이지
    @RequestMapping("gradeCheck")
    public String gradeCheck(HttpSession session, Model model){
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if (studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/internship/isp/student/gradeCheck";  // 세션에 로그인 정보 없음
        }

        List<Map<String, Object>> gradeInfo = ispStudentService.getMyGradeInfo(studentDto.getId());
        model.addAttribute("gradeInfo", gradeInfo);

        return "internship/isp/student/gradeCheck";
    }












    // 테스트 페이지
    @RequestMapping("lala")
    public String lala (){
        return "internship/isp/student/lala";
    }



}
