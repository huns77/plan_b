package com.choongang.univ.barrierfree.register.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.barrierfree.register.service.BarrierfreeRegisterServiceImpl;

@Controller
@RequestMapping("barrierFree/register")
public class BarrierfreeRegisterController {
    
    @Autowired
    private BarrierfreeRegisterServiceImpl barrierfreeRegisterService;

    // 등록 페이지
    @RequestMapping("barrierFreeRegisterDsPage")
    public String barrierFreeRegisterDsPage(){
        return "barrierFree/register/barrierFreeRegisterDsPage";
    }

    // 어디에 나오는거지?

}
