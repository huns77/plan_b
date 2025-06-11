package com.choongang.univ.barrierfree.consult.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;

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
}
