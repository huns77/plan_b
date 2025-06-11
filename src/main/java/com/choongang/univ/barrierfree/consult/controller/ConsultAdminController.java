package com.choongang.univ.barrierfree.consult.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;

import com.choongang.univ.barrierfree.consult.dto.CounselorDto;
import com.choongang.univ.barrierfree.consult.dto.EducationDto;
import com.choongang.univ.barrierfree.consult.dto.ExperienceDto;
import com.choongang.univ.barrierfree.consult.service.consultServiceImpl;



@Controller
@RequestMapping("admin/barrierFree")
public class ConsultAdminController {

    @Autowired
    private consultServiceImpl consultService;

    @RequestMapping("counselorRegister")
    public String counselorRegister(Model model){
        model.addAttribute("typeList",consultService.getTypeList());
        return "barrierFree/consult/counselorRegister";
    }
    @RequestMapping("counselorRegisterProcess")
    public String counselorRegisterProcess(
        @ModelAttribute CounselorDto counselorDto,
        @ModelAttribute EducationDto educationDto,
        @ModelAttribute ExperienceDto experienceDto
    ){
        consultService.registerCounselor(counselorDto, educationDto, experienceDto);
        return "barrierFree/consult/counselorRegister";
    }
}
