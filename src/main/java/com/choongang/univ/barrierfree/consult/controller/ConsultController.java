package com.choongang.univ.barrierfree.consult.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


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
    public String counselorDetailPage(Model model,@RequestParam("id") int id){
        Map<String,Object> counselorData = consultService.getCounselor(id);
        
        model.addAttribute("counselorData", counselorData);
        return "barrierFree/consult/student/counselorDetailPage";
    }

    @RequestMapping("reservationFormPage")
    public String reservationFormPage(@RequestParam("counselorId") int counselorId,Model model){
        Map<String,Object> counselorData = consultService.getCounselor(counselorId);
        model.addAttribute("counselorData", counselorData);
        return "barrierFree/consult/student/reservationFormPage";
    }

    @RequestMapping("reservationStatusPage")
    public String reservationStatusPage(){
        return "barrierFree/consult/student/reservationStatusPage";
    }

    @RequestMapping("reservationSucess")
    public String reservationSucesss(){
        return "barrierFree/consult/student/reservationSucess";
    }
}
