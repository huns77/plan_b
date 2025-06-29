package com.choongang.univ.job.reserve.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.choongang.univ.job.reserve.dto.JobLectureReserveDto;
import com.choongang.univ.job.reserve.dto.JobReservationViewDto;
import com.choongang.univ.job.reserve.dto.JobStudentInfoDto;
import com.choongang.univ.job.reserve.dto.ReservationCheckDto;
import com.choongang.univ.job.reserve.service.JobReserveServiceImpl;
import com.choongang.univ.job.reserve.service.JobReserveStdServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("api/job/reserve/student")
public class JobReserveStudentRestController {

    @Autowired
    private JobReserveServiceImpl jobReserveService;

    @Autowired
    private JobReserveStdServiceImpl jobReserveStdService;

    @PostMapping("clickedDate")
    public List<String> getReservedTimesByDate(@RequestBody Map<String, String> payload) {
        String dateString = payload.get("date");
        int roomId = Integer.parseInt(payload.get("roomId")); // 🔸 여기에 roomId 담겨 있음
        LocalDate date = LocalDate.parse(dateString);
        return jobReserveService.searchDate(roomId, date);
    }

    @PostMapping("clickedDateAndStd")
    public List<JobReservationViewDto> clickedDateAndStd(@RequestBody Map<String, String> payload,
            HttpSession session) {
        String dateString = payload.get("date");
        LocalDate date = LocalDate.parse(dateString);
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");
        int a = student.getId();
        List<JobReservationViewDto> list = jobReserveStdService.getReservationInfoByDateServoce(a, date);
        return list;
    }

    // 0630
    @GetMapping("byMonth")
    public ResponseEntity<List<JobReservationViewDto>> getUserReservationsByMonth(
            @RequestParam("startDate") String startDate,
            @RequestParam("endDate") String endDate,
            HttpSession session) {

        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");
        if (student == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        int userId = student.getId();
        List<JobReservationViewDto> list = jobReserveStdService.getByMonthAndUser(userId, startDate, endDate);
        return ResponseEntity.ok(list);
    }

    // 예약일 , 방번호 , 학생id 기반 예약정보가 있는지만 확인
    @PostMapping("hasReservation")
    public Map<String, Boolean> hasReservation(@RequestBody ReservationCheckDto dto, HttpSession session) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");
        dto.setStudentId(student.getId());

        boolean exists = jobReserveService.hasUserReservation(dto);
        return Map.of("exists", exists);
    }

    @PostMapping("submit")
    public ResponseEntity<?> reserve(@RequestBody Map<String, Object> request, HttpSession session) {
        String dateStr = (String) request.get("date");
        int roomId = Integer.parseInt(request.get("roomId").toString());
        StudentDto dto = (StudentDto) session.getAttribute("studentLoginInfo");
        int studentId = dto.getId();
        int qty = Integer.parseInt(request.get("qty").toString());
        List<String> times = (List<String>) request.get("times");

        List<JobLectureReserveDto> reservationList = new ArrayList<>();
        for (String timeStr : times) {
            JobLectureReserveDto dtoObj = new JobLectureReserveDto();
            dtoObj.setRoomId(roomId);
            dtoObj.setStudentId(studentId);
            dtoObj.setReserveDate(LocalDate.parse(dateStr));
            dtoObj.setReserveTime(LocalTime.parse(timeStr));
            dtoObj.setIsCancel("N");
            dtoObj.setHumanCount(qty);
            reservationList.add(dtoObj);
        }

        jobReserveService.insertBatch(reservationList);

        return ResponseEntity.ok(Map.of("result", "ok"));
    }

    @RequestMapping("sessionCheck")
    public Map<String, Object> sessionCheck(HttpSession session) {
        StudentDto dto = (StudentDto) session.getAttribute("studentLoginInfo");
        return (dto != null)
                ? Map.of("login", true)
                : Map.of("login", false);
    }

    @RequestMapping("myReservation")
    public List<JobReservationViewDto> myReservation(HttpSession session) {
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        return jobReserveStdService.getStudentViewInfo(studentDto.getId());
    }

    @GetMapping("nearest")
    public ResponseEntity<JobReservationViewDto> getNearestReservation(HttpSession session) {
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        JobReservationViewDto dto = jobReserveStdService.getNearestReservation(studentDto.getId());

        if (dto == null) {
            return ResponseEntity.noContent().build(); // 204 No Content
        }

        return ResponseEntity.ok(dto); // 200 OK + JSON
    }

    @GetMapping("getDateList")
    public List<LocalDate> getReservedDates(HttpSession session) {
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        return jobReserveStdService.getReservedDatesForStudentService(studentDto.getId());
    }

    @GetMapping("studentDetail")
    public Map<String, Object> studentDetail(@RequestParam("reserveId") int reserveId) {

        JobReservationViewDto reservation = jobReserveStdService.getReservation(reserveId);
        if (reservation == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "예약 정보를 찾을 수 없습니다.");
        }
        JobStudentInfoDto studentDto = jobReserveStdService.getStudentInfoService(reservation.getStudentId());

        Map<String, Object> map = new HashMap<>();
        System.out.println(studentDto);
        System.out.println(reservation);
        map.put("studentDto", studentDto);
        map.put("reservation", reservation);
        return map;
    }

}
