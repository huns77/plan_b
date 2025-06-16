package com.choongang.univ.job.consult.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.job.consult.dto.CounselRequestSaveDto;
import com.choongang.univ.portal.dto.ExRelationDto;

import ch.qos.logback.core.model.Model;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("job/consult/admin")
public class CounselAdminController {

    @RequestMapping("consultList")
    public String consultList(HttpSession session, Model model){
        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");
        System.out.println(exRelationDto);
        if(exRelationDto == null){
            return "redirect:/portal/studentLoginPage"; //임시로 학생페이지 해놓음.. 관리자로 수정해야함
        }
        // List<CounselRequestSaveDto> counselLists = 
        return "job/consult/admin/consultList";
    }
}
