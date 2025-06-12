package com.choongang.univ.barrierfree.rental.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.barrierfree.rental.dto.BfRentalEquipmentCategoryDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalEquipmentDto;
import com.choongang.univ.barrierfree.rental.service.BarrierfreeRentalServiceImpl;

@Controller
@RequestMapping("admin/barrierFree")
public class BarrierfreeRentalAdminController {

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

        return "barrierfree/rental/admin/registerEquipment";
    }

    @RequestMapping("registerEquipmentProcess")
    public String completeFormProcess(@ModelAttribute BfRentalEquipmentDto params, @RequestParam("uploadFiles") List<MultipartFile> uploadFiles) {
        Integer categoryId = params.getCategoryId();
        try {
            if(uploadFiles != null){
                for(MultipartFile multipartFile : uploadFiles) {
                    if (multipartFile.isEmpty()) {
                        continue;
                    }
                    barrierfreeRentalService.makePhotoLocation(multipartFile.getBytes(), multipartFile.getOriginalFilename(), categoryId);
                    System.out.println("파일 업로드 시작: " + multipartFile.getOriginalFilename());

                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "redirect:/admin/barrierFree/showPresentPossession";

    }

    // 보조기기 대여관리
    @RequestMapping("rentalHistory")
    public String rentalHistory() {
        return "barrierfree/rental/admin/rentalHistory";
    }


}
