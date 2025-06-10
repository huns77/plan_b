package com.choongang.univ.barrierfree.consult.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("admin/barrierFree")
public class ConsultAdminController {

    @RequestMapping("counselorRegister")
    public String counselorRegister(){
        return "barrierFree/consult/counselorRegister";
    }
}
