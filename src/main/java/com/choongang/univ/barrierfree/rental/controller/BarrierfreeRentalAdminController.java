package com.choongang.univ.barrierfree.rental.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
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
    public String completeFormProcess(
            @ModelAttribute BfRentalEquipmentDto params,
            @RequestParam("uploadFiles") List<MultipartFile> uploadFiles
    ) {
        Integer categoryId = params.getCategoryId();

        try {
            if (uploadFiles != null && !uploadFiles.isEmpty()) {
                for (MultipartFile multipartFile : uploadFiles) {
                    if (multipartFile.isEmpty()) continue;

                    // 1. 파일 저장
                    barrierfreeRentalService.makePhotoLocation(multipartFile.getBytes(), multipartFile.getOriginalFilename(), categoryId);

                    // 2. DTO에 사진 이름(or 경로) 넣기
                    params.setPhoto(multipartFile.getOriginalFilename()); // 또는 경로

                    System.out.println("파일 업로드 완료: " + multipartFile.getOriginalFilename());
                    break; // 하나만 저장한다면 break, 여러 개 저장할 거면 리스트로 받아야 함.
                    // 여러장 올릴거면 DTO도 List<String> photoList로 바꾸고, 사진 경로를 다른 테이블에 저장하는 방식으로 확장.
                }
            }

            // 3. 이제 insert
            barrierfreeRentalService.registerEquipment(params);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "redirect:/admin/barrierFree/showPresentPossession";
    }




    // 카테고리별 페이지
    @RequestMapping("/equipmentCategory")
    public String equipmentCategory(@RequestParam("categoryId") int categoryId, Model model) {
        List<Map<String, Object>> equipmentList = barrierfreeRentalService.findByCategoryId(categoryId);
        model.addAttribute("equipmentList", equipmentList);
        System.out.println(equipmentList);
        return "barrierfree/rental/admin/equipmentCategory";
    }

    // 기기 상세 페이지
    @RequestMapping("/detailForEquipment")
    public String showDetail(@RequestParam("equipmentId") int equipmentId, Model model) {

        System.out.println(equipmentId);
        Map<String, Object> equipment = barrierfreeRentalService.getDetailByEquipmentId(equipmentId).get(0);
        List<Map<String, Object>> reviewList = barrierfreeRentalService.getReviewListByEquipmentId(equipmentId);


        model.addAttribute("equipment", equipment);
        model.addAttribute("reviewList", reviewList);

        System.out.println(reviewList);
        return "barrierfree/rental/admin/detailForEquipment";
    }

    // 보조기기 대여관리
    @RequestMapping("rentalHistory")
    public String rentalHistory(Model model) {

        // 대여중인 기기
        List<Map<String, Object>> deviceList = barrierfreeRentalService.getCurrentRentalList();
        LocalDate today = LocalDate.now();

        for (Map<String, Object> item : deviceList) {
            Object endDateObj = item.get("end_date");

            if (endDateObj instanceof java.sql.Date) {
                LocalDate endDate = ((java.sql.Date) endDateObj).toLocalDate();

                if (endDate.isBefore(today)) {
                    item.put("status", "연체");
                } else {
                    item.put("status", "대여중");
                }
            } else {
                item.put("status", "날짜없음");
            }
        }
        model.addAttribute("deviceList", deviceList);

        // 대여중인 학생
        List<Map<String, Object>> rentStudentList = barrierfreeRentalService.getCurrentRentalStudentList();
            for (Map<String, Object> student : rentStudentList) {
                Object startDateObj = student.get("start_date");
                Object endDateObj = student.get("end_date");

                if (startDateObj instanceof java.sql.Date) {
                    student.put("start_date", ((java.sql.Date) startDateObj).toLocalDate());
                }
                if (endDateObj instanceof java.sql.Date) {
                    student.put("end_date", ((java.sql.Date) endDateObj).toLocalDate());
                }
        }

        model.addAttribute("rentStudentList", rentStudentList);


        // 대여 제한 내역
        List<Map<String, Object>> penaltyList = barrierfreeRentalService.getPenaltyList();
        model.addAttribute("penaltyList", penaltyList);

        return "barrierfree/rental/admin/rentalHistory";
    }

    // 실제 반납일 update
    @PostMapping("/rental/updateReturnedAt/{id}")
    public String updateReturnedAt(@PathVariable("id") int rentalId) {
        barrierfreeRentalService.updateReturnedAtDate(rentalId);
        return "redirect:/admin/barrierFree/rentalHistory";
    }



}
