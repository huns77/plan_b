package com.choongang.univ.job.reserve.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.reserve.dto.JobLectureReserveDto;
import com.choongang.univ.job.reserve.dto.JobReservationViewDto;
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
        int roomId = Integer.parseInt(payload.get("roomId"));  // 🔸 여기에 roomId 담겨 있음        
        LocalDate date = LocalDate.parse(dateString); 
        return jobReserveService.searchDate(roomId, date);
    }


    @PostMapping("/submit")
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
    public List<JobReservationViewDto> myReservation(HttpSession session){
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        return  jobReserveStdService.getStudentViewInfo(studentDto.getId());
    }
        
}
