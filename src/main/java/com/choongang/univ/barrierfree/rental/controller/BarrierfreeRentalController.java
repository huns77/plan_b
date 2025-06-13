package com.choongang.univ.barrierfree.rental.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.barrierfree.rental.service.BarrierfreeRentalServiceImpl;

@Controller
@RequestMapping("barrierFree")
public class BarrierfreeRentalController {

    @Autowired
    private BarrierfreeRentalServiceImpl barrierfreeRentalService;


    // 모든 기기 보유 현황
    @RequestMapping("showPresentPossession")
    public String showPresentPossession(org.springframework.ui.Model model) {
        List<Map<String, Object>> groupedList = barrierfreeRentalService.getGroupedEquipmentListByCategory();
        model.addAttribute("groupedList", groupedList);
        return "barrierFree/rental/showPresentPossession"; // html 파일
    }

    // 기기 대여 메인페이지
    @RequestMapping("everyListForRental")
    public String everyListForRental() {
        return "barrierFree/rental/everyListForRental";
    }

    // 기기(카테고리)별 페이지
    @RequestMapping("categoryDetail")
    public String categoryDetail(@RequestParam("categoryId") int categoryId, Model model) {
        List<Map<String, Object>> equipmentList = barrierfreeRentalService.findByCategoryId(categoryId);
        model.addAttribute("equipmentList", equipmentList);
        System.out.println(equipmentList);
        return "barrierFree/rental/categoryDetail";
    }
    

    @RequestMapping("myRental")
    public String myRental() {
        return "barrierFree/rental/myRental";
    }
}
