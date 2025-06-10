package com.choongang.univ.internship.counsel.administrator.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.internship.counsel.administrator.service.InternshipCounselAdministratorService;
import com.choongang.univ.internship.counsel.dto.InternshipCounselScheduleDto;


import jakarta.servlet.http.HttpSession;




@RestController
@RequestMapping("api/admin/internship/counsel")
public class InternshipCounselAdministratorRestController {
    @Autowired
    private InternshipCounselAdministratorService administratorService;

    @RequestMapping("findCounselScheduleByAdministratorIdProcess")
    public List<InternshipCounselScheduleDto> findCounselScheduleByAdministratorIdProcess(HttpSession session) {
        // AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
        // List<InternshipCounselScheduleDto> administratorList = administratorService.findAdministratorScheduleByAdministratorIdService(administrationDto.getId());
        List<InternshipCounselScheduleDto> administratorList = administratorService.findAdministratorScheduleByAdministratorIdService(1);
        return administratorList;
    }
    

}
