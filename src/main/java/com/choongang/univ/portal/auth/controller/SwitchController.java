package com.choongang.univ.portal.auth.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequiredArgsConstructor
public class SwitchController {

    @RequestMapping("exRelation/job")
    public String jobExRelationPage() {
        return "job/jobExRelationPage";
    }
    @RequestMapping("exRelation/barrierFree")
    public String barrierFreeExRelationPage() {
        return "barrierfree/barrierFreeExRelationPage";
    }
    @RequestMapping("exRelation/internship")
    public String internshipExRelationPage() {
        return "internship/internshipExRelationPage";
    }
    @RequestMapping("exRelation/residence")
    public String residenceExRelationPage() {
        return "residence/residenceExRelationPage";
    }
    @RequestMapping("exRelation/hospital")
    public String exRelationHome() {
        return "hospital/exrelation/exRelationHome";
    }
    @RequestMapping("exRelation/lifeEduStudent")
    public String lifeEduStudentExRelationPage() {
        return "lifeedu/lifeEduStudentExRelationPage";
    }
    @RequestMapping("exRelation/lifeEduInstructor")
    public String lifeEduInstructorExRelationPage() {
        return  "redirect:/exRelation/lifeEduStudent/instructor/myLecturePage";
    }

    @RequestMapping("job")
    public String jobStudentPage() {
        return "job/jobStudentPage";
    }
    @RequestMapping("barrierFree")
    public String barrierFreeStudentPage() {
        return "barrierfree/barrierFreeStudentPage";
    }
    @RequestMapping("internship")
    public String internshipStudentPage() {
        return "internship/internshipStudentPage";
    }
    @RequestMapping("residence")
    public String residenceStudentPage(Model model, HttpServletRequest request) {
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/student/residenceStudentIntro";
    }
    @RequestMapping("hospital")
    public String hospitalStudentPage() {
        return "hospital/student/studentReservation";
    }

    
//    @RequestMapping("sample")
//    public String samplePage() {
//        return "home";
//    }

    @RequestMapping("admin/job")
    public String jobAdminPage() {
        return "job/jobAdminPage";
    }
    @RequestMapping("admin/barrierFree")
    public String barrierFreeAdminPage() {
        return "barrierfree/barrierFreeAdminPage";
    }
    @RequestMapping("admin/internship")
    public String internshipAdminPage() {
        return "internship/internshipAdminPage";
    }
    @RequestMapping("admin/residence")
    public String residenceAdminPage() {
        return "redirect:/admin/residence/manage";
    }
    @RequestMapping("admin/lifeEdu")
    public String lifeEduStudentAdminPage() {
        return "lifeedu/lifeEduAdminPage";
    }


    @RequestMapping("prof/job")
    public String jobProfPage() {
        return  "job/jobProfPage";
    }
    @RequestMapping("prof/barrierFree")
    public String barrierFreeProfPage() {
        return "barrierfree/barrierFreeProfPage";
    }
    @RequestMapping("prof/internship")
    public String internshipProfPage() {
        return "internship/internshipProfPage";
    }
    @RequestMapping("prof/residence")
    public String residenceProfPage() {
        return "residence/residenceProfPage";
    }
    @RequestMapping("prof/lifeEdu")
    public String lifeEduStudentProfPage() {
        return "lifeedu/lifeEduProfPage";
    }

}
