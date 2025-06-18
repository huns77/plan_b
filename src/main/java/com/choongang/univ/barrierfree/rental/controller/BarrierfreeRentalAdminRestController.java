package com.choongang.univ.barrierfree.rental.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.barrierfree.rental.service.BarrierfreeRentalServiceImpl;

@RestController
@RequestMapping("/api/admin/barrierFree")
public class BarrierfreeRentalAdminRestController {

    @Autowired
    private BarrierfreeRentalServiceImpl barrierfreeRentalService;

    @RequestMapping("/getEquipmentByDisabledId")
    public List<Map<String, Object>> getEquipmentByDisabledId(@RequestParam("disabledId") int disabledId) {
        if (disabledId == 0) {
            // 전체 목록 가져오기
            return barrierfreeRentalService.getAllEquipments();
        } else {
            // 특정 장애유형만 가져오기
            return barrierfreeRentalService.getEquipmentsByDisabledType(disabledId);
        }    
    }

    // 연체 여부 판단 및 누적 제재 횟수 응답
    // @RequestMapping("/checkPenalty")
    // public Map<String, Object> checkPenalty(@RequestParam("rentalId") int rentalId) {
    //     return barrierfreeRentalService.checkPenaltyStatus(rentalId);
    // }



}
