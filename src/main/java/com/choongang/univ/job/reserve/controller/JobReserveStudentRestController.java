package com.choongang.univ.job.reserve.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.reserve.dto.JobLectureReserveDto;
import com.choongang.univ.job.reserve.service.JobReserveServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("api/job/reserve/student")
public class JobReserveStudentRestController {

    @Autowired
    private JobReserveServiceImpl jobReserveService;

    // @RequestMapping("clickedDate")
    // public List<String> getReservedTimesByDate(@RequestBody Map<String, String> payload //,@RequestParam("roomId") int roomId 방정보 받을때 다시 풀기
    // ) {
    //     String dateString = payload.get("date");
    //     LocalDate date = LocalDate.parse(dateString); 

    //     int a = 1; // 임시 방번호 나중에 수정 하기 !!!
    //     List<String> reserveLists =   jobReserveService.searchDate(a, date);

    //     return reserveLists; 
    // }
    @PostMapping("clickedDate")
    public List<String> getReservedTimesByDate(@RequestBody Map<String, String> payload) {
        String dateString = payload.get("date");
        int roomId = Integer.parseInt(payload.get("roomId"));  // 🔸 여기에 roomId 담겨 있음
System.out.println(dateString+","+roomId);
        LocalDate date = LocalDate.parse(dateString); 
        return jobReserveService.searchDate(roomId, date);
    }

    // @PostMapping("/submit")
    // public ResponseEntity<?> reserve(@RequestBody Map<String, Object> request,HttpSession session) {
    //     String dateStr = (String) request.get("date");
    //     int roomId = Integer.parseInt(request.get("roomId").toString());
    //     StudentDto dto = (StudentDto) session.getAttribute("studentLoginInfo");
    //     int studentId = dto.getId();
    //     List<String> times = (List<String>) request.get("times");

    //     // 사용자 정보는 세션 or 인증 객체에서
    //     // int studentId = getLoggedInStudentId();

    //     List<Map<String, Object>> reservationList = new ArrayList<>();
    //     for (String time : times) {
    //         Map<String, Object> row = new HashMap<>();
    //         row.put("date", dateStr);
    //         row.put("time", time);
    //         row.put("studentId", studentId);
    //         row.put("roomId", roomId);
    //         reservationList.add(row);
    //     }

    //     jobReserveService.insertBatch(reservationList);

    //     return ResponseEntity.ok(Map.of("result", "ok"));
    // }

    @PostMapping("/submit")
    public ResponseEntity<?> reserve(@RequestBody Map<String, Object> request, HttpSession session) {
        String dateStr = (String) request.get("date");
        int roomId = Integer.parseInt(request.get("roomId").toString());
        StudentDto dto = (StudentDto) session.getAttribute("studentLoginInfo");
        int studentId = dto.getId();        
        List<String> times = (List<String>) request.get("times");

        List<JobLectureReserveDto> reservationList = new ArrayList<>();
        for (String timeStr : times) {
            JobLectureReserveDto dtoObj = new JobLectureReserveDto();
            dtoObj.setRoomId(roomId);
            dtoObj.setStudentId(studentId);
            dtoObj.setReserveDate(LocalDate.parse(dateStr));
            dtoObj.setReserveTime(LocalTime.parse(timeStr));
            dtoObj.setIsCancel("N");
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
        
}
