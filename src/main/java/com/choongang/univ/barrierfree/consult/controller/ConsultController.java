package com.choongang.univ.barrierfree.consult.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.barrierfree.consult.service.consultServiceImpl;

import org.springframework.ui.Model;

@Controller
@RequestMapping("barrierFree")
public class ConsultController {

    @Autowired
    private consultServiceImpl consultService;

    @RequestMapping("counselorListpage")
    public String counselorListpage(Model model){
        model.addAttribute("typeList",consultService.getTypeList());
        return "barrierFree/consult/student/counselorListpage";
    }

    @RequestMapping("counselorDetailPage")
    public String counselorDetailPage(){
        return "barrierFree/consult/student/counselorDetailPage";
    }
}
