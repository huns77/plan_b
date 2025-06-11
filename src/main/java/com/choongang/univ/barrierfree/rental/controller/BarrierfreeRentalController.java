package com.choongang.univ.barrierfree.rental.controller;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.barrierfree.rental.service.BarrierfreeRentalServiceImpl;

import ch.qos.logback.core.model.Model;

@Controller
@RequestMapping("barrierFree")
public class BarrierfreeRentalController {

    @Autowired
    private BarrierfreeRentalServiceImpl barrierfreeRentalService;



    // 기기 보유현황
    // @RequestMapping("showPresentPossession")
    // public String showPresentPossession(Model model) {
    //     List<Map<String, Object>> list = barrierfreeRentalService.getAllEquipmentList();
    //     model.addAttribute("equipmentList", list);
    //     System.out.println(list);
    //     return "barrierFree/rental/showPresentPossession";
    // }

    @RequestMapping("showPresentPossession")
    public String showPresentPossession(org.springframework.ui.Model model) {
        List<Map<String, Object>> groupedList = barrierfreeRentalService.getGroupedEquipmentListByCategory();
        model.addAttribute("groupedList", groupedList);
        return "barrierFree/rental/showPresentPossession"; // html 파일
    }


    // 기기 대여
    @RequestMapping("everyListForRental")
    public String everyListForRental() {
        
        return "barrierFree/rental/everyListForRental";
    }


    @RequestMapping("myRental")
    public String myRental() {
        return "barrierFree/rental/myRental";
    }
}
