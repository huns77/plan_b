package com.choongang.univ.internship.counsel.student.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMethod;




@Controller
@RequestMapping("internship/counsel/student")
public class InternshipCounselStudentController {
    
    @RequestMapping("consultationRequestPage")
    public String consultationRequestPage() {
        return "internship/counsel/student/consultationRequestPage";
    }

    @RequestMapping("applicationStatusPage")
    public String applicationStatusPage() {
        return "internship/counsel/student/applicationStatusPage";
    }

    
    
    @RequestMapping("consultationResultPage")
    public String consultationResultPage() {
        return "internship/counsel/student/consultationResultPage";
    }

    @RequestMapping("updateCounselPage")
    public String updateCounselPage() {
        return "internship/counsel/student/updateCounselPage";
    }
    
    
}
