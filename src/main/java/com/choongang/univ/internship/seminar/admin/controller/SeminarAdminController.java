package com.choongang.univ.internship.seminar.admin.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.portal.dto.AdministrationDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("internship/seminar/admin")
public class SeminarAdminController {

    @RequestMapping("seminarApprovalPage")
    public String seminarApprovalPage(HttpSession session){
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            return "redirect:/portal/adminLoginPage";
        }
        return "internship/seminar/admin/seminarApprovalList";
    }
    @RequestMapping("seminarRoomPage")
    public String seminarRoomPage(HttpSession session){
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            return "redirect:/portal/adminLoginPage";
        }
        return "internship/seminar/admin/seminarRoomList";
    }
    @RequestMapping("addSeminarRoom")
    public String addSeminarRoom(HttpSession session){
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            return "redirect:/portal/adminLoginPage";
        }
        return "internship/seminar/admin/addSeminarRoom";
    }
    @RequestMapping("attendedManager")
    public String attendedManager(HttpSession session){
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            return "redirect:/portal/adminLoginPage";
        }
        return "internship/seminar/admin/attendedManager";
        
    }
    @RequestMapping("seminarStatsAdmin")
    public String seminarStatsAdmin(HttpSession session){
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            return "redirect:/portal/adminLoginPage";
        }
        return "internship/seminar/admin/seminarStatsAdmin";
    }
    @RequestMapping("seminarUpdateApprovalPage")
    public String seminarUpdateApprovalList(HttpSession session){
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            return "redirect:/portal/adminLoginPage";
        }
        return "internship/seminar/admin/seminarUpdateApprovalList";
    }
}
