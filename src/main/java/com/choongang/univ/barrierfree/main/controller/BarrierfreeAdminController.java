package com.choongang.univ.barrierfree.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.barrierfree.rental.dto.BfRentalEquipmentCategoryDto;
import com.choongang.univ.barrierfree.rental.service.BarrierfreeRentalServiceImpl;

@Controller
@RequestMapping("admin/barrierFree")
public class BarrierfreeAdminController {
    @Autowired
    BarrierfreeRentalServiceImpl barrierfreeRentalService;
    // 보조기기 현황
    @RequestMapping("showPresentPossession")
    public String showPresentPossession() {
        return "barrierfree/rental/admin/showPresentPossession";
    }

    // 보조기기 등록 페이지
    @RequestMapping("registerEquipment")
    public String registerEquipment(Model model) {
        List<BfRentalEquipmentCategoryDto> categories = barrierfreeRentalService.findAllCategories();
        model.addAttribute("categories", categories);
        System.out.println("🟢 registerEquipment() 들어옴!");

        return "barrierfree/rental/admin/registerEquipment";
    }

    // @RequestMapping("registerEquipmentProcess")
    // public String completeFormProcess() {

    // }

    // 보조기기 대여관리
    @RequestMapping("rentalHistory")
    public String rentalHistory() {
        return "barrierfree/rental/admin/rentalHistory";
    }
}
