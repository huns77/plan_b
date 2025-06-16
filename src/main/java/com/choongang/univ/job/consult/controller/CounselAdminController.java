package com.choongang.univ.job.consult.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.job.consult.dto.AdminConsultListDto;
import com.choongang.univ.job.consult.dto.CounselRequestSaveDto;
import com.choongang.univ.job.consult.servcie.AdminConsultService;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("job/consult/admin")
public class CounselAdminController {

    @Autowired
    private AdminConsultService adminConsultService;

    @RequestMapping("consultList")
    public String consultList(HttpSession session, Model model){
        List<AdminConsultListDto> consultList = adminConsultService.getAllconsultListForAdmin();
        model.addAttribute("consultList", consultList);
        // List<CounselRequestSaveDto> counselLists = 
        return "job/consult/admin/consultList";
    }
}
