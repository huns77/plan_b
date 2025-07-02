package com.choongang.univ.barrierfree.rental.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.io.ByteArrayInputStream;
import java.util.UUID;

import net.coobird.thumbnailator.Thumbnails;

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

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("admin/barrierFree")
public class BarrierfreeRentalAdminController {

    @Autowired
    BarrierfreeRentalServiceImpl barrierfreeRentalService;

    private String fileRootPath = "/Users/jinny/uploadFiles"; // 실제 저장 경로로 수정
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
            @RequestParam("uploadFile") MultipartFile uploadFile
    ) {
        try {
            // 1. 먼저 장비 등록
            barrierfreeRentalService.registerEquipment(params);
            Integer newEquipmentId = params.getEquipmentId();

            // 2. 사진 파일이 존재하면 저장
            if (uploadFile != null && !uploadFile.isEmpty()) {
                // 2-1. 저장 경로는 equipmentId 기준 폴더로 저장
                String originalFilename = uploadFile.getOriginalFilename();
                String fileExt = originalFilename.substring(originalFilename.lastIndexOf("."));
                String fileName = System.currentTimeMillis() + "_" + UUID.randomUUID() + fileExt;

                String baseDir = fileRootPath + "/equipment/" + newEquipmentId + "/";
                File dir = new File(baseDir);
                if (!dir.exists()) dir.mkdirs();

                Thumbnails.of(new ByteArrayInputStream(uploadFile.getBytes()))
                          .scale(1.0)
                          .toFile(baseDir + fileName);

                // 3. 상대 경로 저장
                String relativePath = "equipment/" + newEquipmentId + "/" + fileName;
                barrierfreeRentalService.updateEquipmentPhoto(newEquipmentId, relativePath);

                System.out.println("파일 업로드 완료: " + relativePath);
            }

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
        return "barrierfree/rental/admin/equipmentCategory";
    }

    // 기기 상세 페이지
    @RequestMapping("/detailForEquipment")
    public String showDetail(@RequestParam("equipmentId") int equipmentId, Model model, @RequestParam(value = "tab", required = false, defaultValue = "device") String tab) {

        model.addAttribute("tab", tab);

        Map<String, Object> equipment = barrierfreeRentalService.getDetailByEquipmentId(equipmentId);

        if (equipment.isEmpty()) {
            model.addAttribute("errorMsg", "해당 장비 정보를 찾을 수 없습니다.");
            return "barrierfree/rental/admin/errorPage"; // 또는 적당한 경로
        }

        List<Map<String, Object>> reviewList = barrierfreeRentalService.getReviewListByEquipmentId(equipmentId);

        model.addAttribute("equipment", equipment);
        model.addAttribute("reviewList", reviewList);

        System.out.println(reviewList);
        return "barrierfree/rental/admin/detailForEquipment";
    }

    // 보조기기 대여관리
    @RequestMapping("rentalHistory")
    public String rentalHistory(Model model,
        @RequestParam(value = "page", required = false, defaultValue = "1") int page,
        @RequestParam(value = "tab", required = false) String tab

    ) {



        if (tab == null || tab.isBlank()) {
            tab = "rental";
        }
        model.addAttribute("tab", tab); 

        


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

        // 대여 기록


        int totalCount = barrierfreeRentalService.getRentalCount();
        int lastPage = (int) Math.ceil(totalCount/10.0);

        int startPage = ((page - 1) / 5) * 5 + 1;
        int endPage = ((page -1) / 5 + 1) * 5;
        if(endPage > lastPage) {
            endPage = lastPage;
        }
        if(endPage <= 0) {
            endPage = 1;
        }


        List<Map<String, Object>> rentalList = barrierfreeRentalService.getRentalListForSearch(page);
        model.addAttribute("rentalList", rentalList);
        model.addAttribute("currentPage", page);
        model.addAttribute("startPage", startPage);
        model.addAttribute("endPage", endPage);
        model.addAttribute("lastPage", lastPage);
        model.addAttribute("totalCount", totalCount);
    
        model.addAttribute("tab", tab);

        
        return "barrierfree/rental/admin/rentalHistory";
    }

    // 통계
    @RequestMapping("/rentalDashboard")
    public String rentalDashboard() {

        return "barrierfree/rental/admin/rentalDashboard";
    }


}
