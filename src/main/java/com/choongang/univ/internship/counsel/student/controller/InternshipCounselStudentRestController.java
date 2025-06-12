package com.choongang.univ.internship.counsel.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.internship.counsel.administrator.service.InternshipCounselAdministratorService;
import com.choongang.univ.internship.counsel.dto.InternshipCounselScheduleDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselTimeDto;


@RestController
@RequestMapping("api/internship/counsel/student")
public class InternshipCounselStudentRestController {

    @Autowired
    InternshipCounselAdministratorService internshipCounselAdministratorService;
    
    @RequestMapping("availableAllTimeProcess")
    public List<InternshipCounselTimeDto> availableAllTimeProcess() {
        List<InternshipCounselTimeDto> internshipCounselTimeList = internshipCounselAdministratorService.availableAllTimeService();
        
        return internshipCounselTimeList;
    }
    
}
