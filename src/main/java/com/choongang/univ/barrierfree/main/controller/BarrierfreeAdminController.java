package com.choongang.univ.barrierfree.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("admin/barrierFree")
public class BarrierfreeAdminController {
    // 보조기기 현황
    @RequestMapping("showPresentPossession")
    public String showPresentPossession() {
        return "barrierFree/rental/admin/showPresentPossession";
    }

    // 보조기기 등록
    @RequestMapping("registerEquipment")
    public String registerEquipment() {
        return "barrierFree/rental/admin/registerEquipment";
    }

    // 보조기기 대여관리
    @RequestMapping("rentalHistory")
    public String rentalHistory() {
        return "barrierFree/rental/admin/rentalHistory";
    }
}
