package com.choongang.univ.barrierfree.consult.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.barrierfree.consult.dto.CounselorDto;
import com.choongang.univ.barrierfree.consult.dto.RealScheduleDto;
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

    @DeleteMapping("deleteSchedule/{scheduleId}")
    public Map<String, Object> deleteSchedule(@PathVariable("scheduleId") int scheduleId) {
        Map<String, Object> result = new HashMap<>();

        // 🔍 삭제 전에 예약 여부 확인
        if (consultService.isScheduleReserved(scheduleId)) {
            result.put("status", "fail");
            result.put("message", "해당 일정에 예약이 있어 삭제할 수 없습니다.");
            return result;
        }

        int deleted = consultService.deleteSchedule(scheduleId);
        if (deleted > 0) {
            result.put("status", "success");
            result.put("message", "일정이 삭제되었습니다.");
        } else {
            result.put("status", "fail");
            result.put("message", "일정 삭제 실패 (존재하지 않거나 삭제 불가)");
        }
        return result;
    }

    @RequestMapping("updateSchedule")
    public Map<String, Object> updateSchedule(@ModelAttribute RealScheduleDto dto){
        Map<String,Object> map = new HashMap<>();
        consultService.updateRealSchedule(dto);
        map.put("success",true);
        return map;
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

    // 대시보드용
    @GetMapping("/disability-count/{counselorId}")
    public ResponseEntity<List<Map<String, Object>>> getDisabilityCount(@PathVariable("counselorId") int counselorId) {
        List<Map<String, Object>> result = consultService.countDisabilityTypeByCounselor(counselorId);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/monthly-counseling-count/{counselorId}")
    public ResponseEntity<List<Map<String, Object>>> getMonthlyCounselingCount(
            @PathVariable("counselorId") int counselorId) {
        List<Map<String, Object>> result = consultService.countMonthlyCounselingByCounselor(counselorId);
        return ResponseEntity.ok(result);
    }
    // 상담사별 평균 평점
    @GetMapping("/avg-rating")
    public List<Map<String, Object>> getAvgRating() {
        return consultService.getAverageRatings();
    }

    @RequestMapping("summary")
    public Map<String, Integer> getSummaryStats() {
        Map<String, Integer> result = new HashMap<>();
        result.put("total", consultService.countTotalConsulting());
        result.put("noshow", consultService.countNoShowConsulting());
        result.put("cancel", consultService.countCansle());
        result.put("review", consultService.countReviews());
        result.put("success", consultService.countSucess());
        return result;
    }
}
