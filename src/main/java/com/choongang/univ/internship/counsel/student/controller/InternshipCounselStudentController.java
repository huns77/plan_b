package com.choongang.univ.internship.counsel.student.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("internship/counsel/student")
public class InternshipCounselStudentController {
    @RequestMapping("consultationRequestPage")
    public String consultationRequestPage() {
        return "internship/counsel/student/consultationRequestPage";
    }
}
