package com.choongang.univ.barrierfree.consult.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.barrierfree.consult.dto.CounselorDto;
import com.choongang.univ.barrierfree.consult.service.consultServiceImpl;

@RestController
@RequestMapping("api/counselor")
public class ConsultAdminRestController {
    @Autowired
    consultServiceImpl consultService;

    @RequestMapping("getCounselorList")
    public List<Map<String, Object>> getCounselorList() {
        return consultService.getAllCounselors();
    }

    @RequestMapping("getScheduleAllList")
    public List<Map<String, Object>> getScheduleAllList() {
        return consultService.getAllSchedule();
    }

    // @PathVariable은 URL 경로 안의 값을 변수로 받아오는 방법
    @RequestMapping("getSchedulesByCounselor")
    public List<Map<String, Object>> getSchedulesByCounselor(@RequestParam("counselorId") int counselorId) {
        return consultService.getScheduleByCounselorId(counselorId);
    }

    @RequestMapping("getCounselorName")
    public List<CounselorDto> getCounselorName() {
        return consultService.getNameList();
    }

    @RequestMapping("updateCounselor")
    public Map<String, Object> updateCounselor(@ModelAttribute CounselorDto counselorDto) {
        Map<String, Object> map = new HashMap<>();
        consultService.updateCounselorById(counselorDto);
        map.put("success", true);
        return map;
    }

    @RequestMapping("detail")
    public Map<String, Object> getCounselorDetail(@RequestParam("counselorId") int id) {
        return consultService.getCounselor(id);
    }

    @RequestMapping("getReservationAllList")
    public List<Map<String, Object>> getReservationAllList() {
        return consultService.getAllReservations();
    }

    @RequestMapping("getReservationByCounselor")
    public List<Map<String, Object>> getReservationByCounselor(@RequestParam("counselorId") int counselorId) {
        return consultService.getReservationsByCounselor(counselorId);
    }

    @RequestMapping("updateReservationStatus")
    public Map<String, Object> updateReservationStatus(@RequestParam("reservationId") int reservationId,
            @RequestParam("reservationStatus") String reservationStatus) {
        int result = consultService.updateReservationStatus(reservationId, reservationStatus);
        Map<String, Object> response = new HashMap<>();
        if (result > 0) {
            response.put("status", "success");
            response.put("message", "예약 상태가 업데이트 되었습니다.");
        } else {
            response.put("status", "fail");
            response.put("message", "예약 상태 업데이트 실패");
        }
        return response;
    }

    @RequestMapping("getReservationStatusList")
    public List<Map<String, Object>> getReservationStatusList() {
        return consultService.getReservationStatusList();
    }

    // 후기
    @RequestMapping("getAllReviews")
    public List<Map<String, Object>> getAllReviews() {
        return consultService.getAllReviews();
    }

    @RequestMapping("getReviewsByCounselor")
    public List<Map<String, Object>> getReviewsByCounselor(@RequestParam("counselorId") int counselorId) {
        return consultService.getReviewsByCounselor(counselorId);
    }

    @DeleteMapping("deleteReview/{id}")
    public int deleteReview(@PathVariable("id") int id) {
        return consultService.deleteReview(id);
    }
}
