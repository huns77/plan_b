package com.choongang.univ.barrierfree.consult.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.barrierfree.consult.dto.RealScheduleDto;
import com.choongang.univ.barrierfree.consult.dto.ReviewDto;
import com.choongang.univ.barrierfree.consult.service.consulltGptServiceImpl;
import com.choongang.univ.barrierfree.consult.service.consultServiceImpl;
import com.choongang.univ.barrierfree.consult.service.consultStudentServiceImpl;

@RestController
@RequestMapping("api/disstudent")
public class ConsultRestController {

    @Autowired
    private consultServiceImpl consultService;

    @Autowired
    private consultStudentServiceImpl consultStudentService;
    
    @Autowired
    private consulltGptServiceImpl consultGptService;

    @GetMapping("getCounselorList")
    public List<Map<String, Object>> getCounselorList() {
        return consultService.getAllCounselors();
    }

    @GetMapping("getSchedulesByCounselor")
    public List<Map<String, Object>> getSchedulesByCounselor(@RequestParam("counselorId") int counselorId) {
        return consultStudentService.getScheduleByCounselorId(counselorId);
    }

    @GetMapping("schedule")
    public List<RealScheduleDto> getScheduleByCounselorIdAndDate(
            @RequestParam("counselorId") int counselorId,
            @RequestParam("date") String dateStr) {
        LocalDate date = LocalDate.parse(dateStr);
        return consultStudentService.getScheduleByCounselorIdAndDate(counselorId, date);
    }

    @PostMapping("cancelReservation")
    public ResponseEntity<String> cancelReservation(@RequestParam("id") int reservationId) {
        try {
            consultStudentService.cancelReservation(reservationId);
            return ResponseEntity.ok("상담 취소가 완료되었습니다.");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류가 발생했습니다.");
        }
    }

    @RequestMapping("registerReview")
    public Map<String, Object> registerReview(@ModelAttribute ReviewDto params) {
        Map<String, Object> map = new HashMap<>();
        try {
            // 후기 중복 여부 확인
            boolean exists = consultStudentService.reviewExistsByReservationId(params.getReservationId());
            if (exists) {
                map.put("success", false);
                map.put("message", "이미 해당 예약에 대한 후기가 작성되었습니다.");
                return map;
            }

            // 후기 등록
            consultStudentService.registerReivew(params);
            map.put("success", true);
        } catch (Exception e) {
            map.put("success", false);
            map.put("message", e.getMessage());
        }
        return map;
    }

    // 예약한것은 이제 버튼 처리
    @GetMapping("reservedScheduleIds")
    public List<Integer> getReservedScheduleIds(
            @RequestParam("counselorId") int counselorId,
            @RequestParam("date") String dateStr) {
        LocalDate date = LocalDate.parse(dateStr);
        return consultStudentService.getReservedScheduleIdsByCounselorAndDate(counselorId, date);
    }

    @GetMapping("/consult/gpt/review/{counselorId}")
    public Map<String, Object> getReviewSummary(@PathVariable("counselorId") int counselorId) {
        return consultGptService.reviewByGpt(counselorId);
    }
}