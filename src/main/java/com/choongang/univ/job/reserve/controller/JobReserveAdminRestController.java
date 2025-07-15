package com.choongang.univ.job.reserve.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.reserve.dto.DailyAmountDto;
import com.choongang.univ.job.reserve.dto.DailyCountDto;
import com.choongang.univ.job.reserve.dto.DailyReserveStatsDto;
import com.choongang.univ.job.reserve.dto.HourlyVacancyDto;
import com.choongang.univ.job.reserve.dto.JobBuildingDto;
import com.choongang.univ.job.reserve.dto.JobReservationViewDto;
import com.choongang.univ.job.reserve.dto.JobRoomDto;
import com.choongang.univ.job.reserve.dto.JobRoomFullDto;
import com.choongang.univ.job.reserve.dto.VacancyRateDto;
import com.choongang.univ.job.reserve.dto.WeeklyVacancyRateDto;
import com.choongang.univ.job.reserve.service.JobReserveAdminServiceImpl;
import com.choongang.univ.job.reserve.service.JobReserveStdServiceImpl;
import com.choongang.univ.job.reserve.service.StatisticServiceImpl;

@RestController
@RequestMapping("api/job/reserve/admin")
public class JobReserveAdminRestController {

    @Autowired
    private StatisticServiceImpl statisticService;

    @Autowired
    private JobReserveAdminServiceImpl jobReserveAdminService;

    @Autowired
    private JobReserveStdServiceImpl jobReserveStdService;

    @GetMapping("dailyStats")
    public List<DailyReserveStatsDto> getDailyStats() {
        return statisticService.getProcessedDailyReservationStats();
    }

    @GetMapping("weeklyVacancyRate")
    public ResponseEntity<List<WeeklyVacancyRateDto>> getWeeklyVacancyRates() {
        List<WeeklyVacancyRateDto> list = statisticService.getWeeklyVacancyRates();
        return ResponseEntity.ok(list);
    }

    @GetMapping("vacancyHourRate")
    public ResponseEntity<List<HourlyVacancyDto>> getHourlyVacancyRate() {
        return ResponseEntity.ok(statisticService.getHourlyVacancyRates());
    }

    @GetMapping("vacancyRate")
    public ResponseEntity<List<VacancyRateDto>> getVacancyRates() {
        List<VacancyRateDto> list = statisticService.getVacancyRates();
        return ResponseEntity.ok(list);
    }

    @GetMapping("dailyAmount")
    public ResponseEntity<List<DailyAmountDto>> getDailyAmounts() {
        List<DailyAmountDto> list = statisticService.getDailyAmounts(); // 최근 30일
        return ResponseEntity.ok(list);
    }

    @GetMapping("dailyCount")
    public ResponseEntity<List<DailyCountDto>> getDailyStatics() {
        List<DailyCountDto> list = statisticService.getDailyStatics(); // 최근 30일
        return ResponseEntity.ok(list);
    }

    // 단과대 선택 기반으로 학교 건물리스트 가져오기
    @RequestMapping("getBuildings")
    public List<JobBuildingDto> getBuildingsByCollege(@RequestParam("collegeId") int collegeId) {
        return jobReserveAdminService.getBuildingsByCollege(collegeId);
    }

    // 건물명으로 강의실리스트 가져오기
    @RequestMapping("getRooms")
    public List<JobRoomDto> getRoomsByBuilding(@RequestParam("buildingId") int buildingId) {
        return jobReserveAdminService.getRoomsByBuildingService(buildingId);
    }

    // 리스트 가져오는 용도 ( 검색필터 사용시)
    @RequestMapping("selectList")
    public List<Map<String, Object>> selectList(
            @RequestParam(value = "collegeId", required = false) String collegeId,
            @RequestParam(value = "buildingId", required = false) String buildingId,
            @RequestParam(value = "roomId", required = false) String roomId,
            @RequestParam(value = "status", required = false) String status) {
        Map<String, Object> params = new HashMap<>();
        if (collegeId != null && !collegeId.isEmpty())
            params.put("collegeId", collegeId);
        if (buildingId != null && !buildingId.isEmpty())
            params.put("buildingId", buildingId);
        if (roomId != null && !roomId.isEmpty())
            params.put("roomId", roomId);
        if (status != null && !status.isEmpty())
            params.put("status", status);

        List<Map<String, Object>> list = jobReserveAdminService.getFilteredRooms(params);
        return list;
    }

    // jobReserveAdminSErviceIMpl getFilterimgRooms
    @GetMapping("getFilterRoomList")
    public Map<String, Object> getFilterRoomList(
            @RequestParam(value = "collegeId", required = false) String collegeId,
            @RequestParam(value = "buildingId", required = false) String buildingId,
            @RequestParam(value = "roomId", required = false) String roomId,
            @RequestParam(value = "status", required = false) String status) {
        Map<String, Object> params = new HashMap<>();
        if (collegeId != null && !collegeId.isEmpty())
            params.put("collegeId", collegeId);
        if (buildingId != null && !buildingId.isEmpty())
            params.put("buildingId", buildingId);
        if (roomId != null && !roomId.isEmpty())
            params.put("roomId", roomId);
        if (status != null && !status.isEmpty())
            params.put("status", status);
        List<JobRoomFullDto> list = jobReserveAdminService.getFilterimgRooms(params);

        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        result.put("result", "success");

        return result;

    }

    @GetMapping("getRoomFullList")
    public Map<String, Object> getRoomFullList() {
        List<JobRoomFullDto> allRooms = jobReserveAdminService.getRoomFullDtoList();

        Map<String, Object> result = new HashMap<>();
        result.put("list", allRooms);
        result.put("total", allRooms.size());
        System.out.println("리스트 크기: " + (allRooms != null ? allRooms.size() : "null"));
        return result;
    }

    // 기본 listRendering
    @RequestMapping("getList")
    public Map<String, Object> getList(
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "size", defaultValue = "12") int size) {
        // 전체 데이터
        List<Map<String, Object>> allRooms = jobReserveAdminService.getRooms();

        // 전체 개수
        int total = allRooms.size();

        // 페이징 계산
        int start = (page - 1) * size;
        int end = Math.min(start + size, total);

        // 현재 페이지에 보여줄 리스트 추출
        List<Map<String, Object>> pagedRooms = allRooms.subList(start, end);

        // 응답 데이터 구성
        Map<String, Object> result = new HashMap<>();
        result.put("list", pagedRooms);
        result.put("total", total); // ← 페이지 수 계산용

        return result;
    }

    @GetMapping("paymentByMonth")
    public Map<String, Object> getMonthlyPayment(
            @RequestParam("startDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @RequestParam("endDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate) {

        int total = jobReserveAdminService.getTotalPaymentBetween(startDate, endDate);

        return Map.of("totalPayment", total); // JS에서 data.totalPayment로 받음
    }

    /* 예약취소 관련 로직 */
    // 학생의 예약취소
    @PostMapping("cancelPlease")
    public Map<String, Object> cancelPlease(@RequestBody Map<String, Object> data) {
        int reservationId = Integer.parseInt(String.valueOf(data.get("id")));
        // 예약id 받아오고
        jobReserveAdminService.cancelReservationService(reservationId);
        // 받아온 id 기반 service의 cancelReservationService 로 작동시키기
        Map<String, Object> map = new HashMap<>();
        map.put("result", "success");

        return map;
    }

    // 관리자의 예약 승인
    @PostMapping("cancelApprove")
    public Map<String, Object> cancelApprove(@RequestBody Map<String, Object> data) {
        int reservationId = Integer.parseInt(String.valueOf(data.get("id")));
        // 예약id 받아오고
        jobReserveAdminService.cancelReservationGrantService(reservationId);
        // 받아온 id 기반 service의 cancelReservationService 로 작동시키기
        Map<String, Object> map = new HashMap<>();
        map.put("result", "success");

        return map;
    }

    // 예약자의 전체리스트 가져오기
    @GetMapping("getReserverInfo")
    public List<JobReservationViewDto> getReserverInfo() {
        List<JobReservationViewDto> viewList = jobReserveStdService.getViewInfo();
        return viewList;
    }

    @DeleteMapping("delete/{roomId}")
    @ResponseBody
    public ResponseEntity<?> deleteRoom(@PathVariable("roomId") int roomId) {
        jobReserveAdminService.deleteRoomWithCascade(roomId);
        return ResponseEntity.ok().build();
    }

    //
}
