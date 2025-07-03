package com.choongang.univ.internship.isp.admin.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.internship.isp.admin.service.IspAdminServiceImpl;
import com.choongang.univ.internship.isp.admin.service.IspStatisticsServiceImpl;
import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
import com.choongang.univ.internship.isp.dto.IspRecruitDto;
import com.choongang.univ.internship.isp.exrelation.service.ExRelationServiceImpl;
import com.choongang.univ.internship.isp.exrelation.service.InternshipServiceImpl;
import com.choongang.univ.internship.isp.professor.service.IspProfessorServiceImpl;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.DepartmentDto;
import com.choongang.univ.portal.dto.ProfessorDto;

import jakarta.servlet.http.HttpSession;

@RequestMapping("internship/isp/admin")
@Controller
public class IspAdminController {
    @Autowired
    public IspAdminServiceImpl ispAdminService;
    @Autowired
    public ExRelationServiceImpl exRelationService;
    @Autowired
    public InternshipServiceImpl internshipService;
    @Autowired
    public IspProfessorServiceImpl ispProfessorService;
    @Autowired
    public IspStatisticsServiceImpl ispStatisticsService;


    // ///////////////////////////////// 페이지 ////////////////////////////////

    // 기관별 관리 페이지
    @RequestMapping("exRelationManagement")
    public String exRelationManagement(HttpSession session, Model model){

        AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");

        if (administrationDto == null) {
            return "portal/auth/login/adminLoginPage";  // 세션에 로그인 정보 없음
        }

        List<InternshipExRelationDto> list = ispAdminService.getExRelationInfoList();
        model.addAttribute("exRelationInfoList", list);

        return "internship/isp/admin/exRelationManagement";
    }

    // 기관 활동 상세페이지
    @RequestMapping("detailExRelationAct")
    public String detailExRelationAct(Model model, @RequestParam("exRelationId") int exRelationId){
            
        // 우리쪽 정보 삽입된 Dto(기관정보)
        InternshipExRelationDto internshipExRelationDto = exRelationService.getMyExRelationInfo(exRelationId);
        model.addAttribute("exRelationInfo", internshipExRelationDto);

        // 기관 글 리스트 정보(현장실습모집글)
        List<IspRecruitDto> recruitList = internshipService.getMyRecruitInfo(exRelationId);
        model.addAttribute("recruitList", recruitList);
        

        return "internship/isp/admin/detailExRelationAct";
    }

    // 승인대기목록 페이지
    @RequestMapping("approvalRequests")
    public String approvalRequests(Model model){

        // 승인대기 리스트
        List<IspRecruitDto> recruitList = ispAdminService.getWaitingRequestsList();
        model.addAttribute("recruitList", recruitList);

        // 승인된 리스트
        List<Map<String,Object>> agreeList = ispAdminService.getAgreeRequestsList();
        model.addAttribute("agreeList", agreeList);

        // 반려된 리스트
        List<IspRecruitDto> exceptionList = ispAdminService.getExceptRequestsList();
        model.addAttribute("exceptionList", exceptionList);

        // 교수목록 리스트
        List<ProfessorDto> profList = ispProfessorService.getProfList();
        model.addAttribute("professorList", profList);

        // 교수전공리스트...
        List<DepartmentDto> majorList = ispAdminService.getProfDepartmentDto();
        model.addAttribute("majorList", majorList);

        // 각 실습글에 신청한 학생 정보리스트
//        List<Map<String, Object>> list = ispAdminService.applyStudentInfo()

        return "internship/isp/admin/approvalRequests";
    }

    // 실습모집현황
    @RequestMapping("internshipApplicantManagement")
    public String internshipApplicantManagement(Model model){
        List<Map<String, Object>> list = ispAdminService.allRecruit();
        model.addAttribute("recruitlist", list);

        return  "internship/isp/admin/internshipApplicantManagement";
    }

    // 실습정보 자세히 보기
    @RequestMapping("detailInternshipInfo")
    public String detailInternshipInfo(
        HttpSession session,
        Model model,
        @RequestParam("recruitId") int recruitId
        ){

        List<Map<String, Object>> recruitList = internshipService.getRecruitDtoAndStudentList(recruitId);
        model.addAttribute("recruitList", recruitList);

        List<Map<String, Object>> studentList = internshipService.getStudentListAndDepartmentDto(recruitId);
        model.addAttribute("studentList", studentList);

        return "internship/isp/admin/detailInternshipInfo";
    }

    // 실습정보 자세히 보기
    @RequestMapping("detailInternshipInfo1")
    public String detailInternshipInfo1(
        HttpSession session,
        Model model,
        @RequestParam("recruitId") int recruitId
        ){

        List<Map<String, Object>> recruitList = internshipService.getRecruitDtoAndStudentList(recruitId);
        model.addAttribute("recruitList", recruitList);

        List<Map<String, Object>> studentList = internshipService.getStudentListAndDepartmentDto(recruitId);
        model.addAttribute("studentList", studentList);

        return "internship/isp/admin/detailInternshipInfo1";
    }

    // 통계관리 페이지
    @RequestMapping("internshipStatistics")
    public String internshipStatistics(Model model){

        int totalRecruitCount = ispStatisticsService.getTotalRecruitCount();
        int waitingRecruitCount = ispStatisticsService.getWaitingRecruitCount();
        double getFinishedPercent = ispStatisticsService.getFinishedPercent();

        model.addAttribute("totalRecruitCount", totalRecruitCount);
        model.addAttribute("waitingRecruitCount", waitingRecruitCount);
        model.addAttribute("getFinishedPercent", getFinishedPercent);

        return "internship/isp/admin/internshipStatistics";
    }




    // //////////////////////////////// 프로세스 /////////////////////////////////////

    @RequestMapping("approvalProcess")
    public String updateStateAndProf(
        @RequestParam("professorId") int professorId,
        @RequestParam("recruitId") int recruitId){
            ispAdminService.updateStateAndProf(professorId, recruitId);
            String progress = "실습예정";
            ispAdminService.changeRecruitProgress(progress, recruitId);
        return "redirect:/internship/isp/admin/approvalRequests?result=ok";
    }

    // 반려사유입력
    @RequestMapping("rejectProcess")
    public String rejectProcess(
        @RequestParam("comment") String comment,
        @RequestParam("recruitId") int recruitId
    ){
        ispAdminService.inputRejectComment(comment, recruitId);
        String progress = "승인대기";
        ispAdminService.changeRecruitProgress(progress, recruitId);
        return "redirect:/internship/isp/admin/approvalRequests?result=ok";
    }
}
