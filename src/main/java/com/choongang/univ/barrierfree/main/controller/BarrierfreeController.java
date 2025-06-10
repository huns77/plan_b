package com.choongang.univ.barrierfree.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("barrierFree")
public class BarrierfreeController {
    @RequestMapping("centerinform")
    public String centerinform(){
        return "barrierFree/centerinform";
    }
}
