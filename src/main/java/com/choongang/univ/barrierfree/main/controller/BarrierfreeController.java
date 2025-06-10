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

    // 기기 보유현황
    @RequestMapping("presentPossession")
    public String presentPossession() {
        return "barrierFree/rental/presentPossession";
    }
    // 기기 대여
        @RequestMapping("rentalService")
    public String rentalService() {
        return "barrierFree/rental/rentalService";
    }
}
