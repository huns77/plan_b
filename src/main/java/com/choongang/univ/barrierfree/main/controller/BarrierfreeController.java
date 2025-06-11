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
    @RequestMapping("showPresentPossession")
    public String showPresentPossession() {
        return "barrierFree/rental/showPresentPossession";
    }
    // 기기 대여
        @RequestMapping("everyListForRental")
    public String everyListForRental() {
        return "barrierFree/rental/everyListForRental";
    }
}
