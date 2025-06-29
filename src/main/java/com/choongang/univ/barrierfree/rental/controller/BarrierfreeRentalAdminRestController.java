package com.choongang.univ.barrierfree.rental.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.barrierfree.rental.dto.BfRentalDisabilityTypeRatioDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalMonthlyRentalDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalRentalRecordDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalTopDevicesByRental;
import com.choongang.univ.barrierfree.rental.dto.BfRentalTopStudentsByRental;
import com.choongang.univ.barrierfree.rental.dto.BfRentalYearlyRentalDto;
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

    // 반납 처리
    @PostMapping("/processReturn")
    public ResponseEntity<?> processReturn(@RequestParam("rentalId") int rentalId) {

        // 1. 반납일 업데이트 (공통)
        barrierfreeRentalService.updateReturnedAtDate(rentalId);

        // 2. 대여 정보 다시 조회
        BfRentalRentalRecordDto rental = barrierfreeRentalService.getRentalRecordByRentalId(rentalId);

        if (rental.getReturnedAt() == null) {
            rental.setReturnedAt(LocalDateTime.now());
        }

        // 3. 연체 여부 판단
        LocalDate returnedAt = rental.getReturnedAt().toLocalDate();
        LocalDate endDate = rental.getEndDate().toLocalDate();

        // 4. 연체인 경우 제재 등록
        if (returnedAt.isAfter(endDate)) {
            barrierfreeRentalService.insertPenalty(rentalId);
        }

        // 5. 클라이언트에 응답
        return ResponseEntity.ok().body(Map.of(
            "isOverdue", returnedAt.isAfter(endDate)
        ));
 

    }

    //////// 통계

    // 총 ~~건수: 카드
    @RequestMapping("/getTotalRentalCount")
    public int getTotalRentalCount() {
        return barrierfreeRentalService.getTotalRentalCount();
    }
    @RequestMapping("/getTotalStudentCount")
    public int getTotalStudentCount() {
        return barrierfreeRentalService.getTotalStudentCount();
    } 
    @RequestMapping("/getTotalDeviceCount")
    public int getTotalDeviceCount() {
        return barrierfreeRentalService.getTotalDeviceCount();
    } 
    @RequestMapping("/getTotalOverdueCount")
    public int getTotalOverdueCount() {
        return barrierfreeRentalService.getTotalOverdueCount();
    } 

    // 그래프
    @RequestMapping("/getMonthlyRentalStats")
    public List<BfRentalMonthlyRentalDto> getMonthlyRentalStats() {
        return barrierfreeRentalService.getMonthlyRentalStats();
    }
    @RequestMapping("/getYearlyRentalStats")
    public List<BfRentalYearlyRentalDto> getYearlyRentalStats() {
        return barrierfreeRentalService.getYearlyRentalStats();
    }
    @RequestMapping("/getDisabilityTypeRatio")
    public List<BfRentalDisabilityTypeRatioDto> getDisabilityTypeRatio() {
        return barrierfreeRentalService.getDisabilityTypeRatio();
    }

    // 표
    @RequestMapping("/getTopStudentsByRental")
    public List<BfRentalTopStudentsByRental> getTopStudentsByRental() {
        return barrierfreeRentalService.getTopStudentsByRental();
    }
    @RequestMapping("/getTopDevicesByRental")
    public List<BfRentalTopDevicesByRental> getTopDevicesByRental() {
        return barrierfreeRentalService.getTopDevicesByRental();
    }
}
