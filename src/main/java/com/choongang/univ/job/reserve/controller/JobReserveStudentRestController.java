package com.choongang.univ.job.reserve.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.reserve.dto.JobLectureReserveDto;
import com.choongang.univ.job.reserve.service.JobReserveServiceImpl;

@RestController
@RequestMapping("api/job/reserve/student")
public class JobReserveStudentRestController {

    @Autowired
    private JobReserveServiceImpl jobReserveService;

    @RequestMapping("clickedDate")
    public List<String> getReservedTimesByDate(@RequestBody Map<String, String> payload //,@RequestParam("roomId") int roomId 방정보 받을때 다시 풀기
    ) {
        String dateString = payload.get("date");
        LocalDate date = LocalDate.parse(dateString); 

        int a = 1; // 임시 방번호 나중에 수정 하기 !!!
        List<String> reserveLists =   jobReserveService.searchDate(a, date);

        return reserveLists; 
    }

        // @RequestMapping("/submit")
        // public Map<String, Object> submit(@RequestBody Map<String, List<String>> requestMap) {
        //     jobReserveService.register(requestMap);

        //     Map<String, Object> result = new HashMap<>();
        //     result.put("result", "success");
        //     return result;
        // }

// @RequestMapping("/submit")
// public Map<String, Object> submit(@RequestBody Map<String, Object> requestMap) {
//     // date는 String, times는 List<String>으로 각각 처리
//     String date = (String) requestMap.get("date");
//     List<String> times = (List<String>) requestMap.get("times");
    
//     // 검증
//     if (date == null || times == null || times.isEmpty()) {
//         Map<String, Object> errorResult = new HashMap<>();
//         errorResult.put("result", "error");
//         errorResult.put("message", "날짜와 시간을 모두 선택해주세요.");
//         return errorResult;
//     }
    
//     // 서비스 호출 (파라미터 수정 필요)
//     jobReserveService.register(date, times);
    
//     Map<String, Object> result = new HashMap<>();
//     result.put("result", "success");
//     return result;
// }


    @PostMapping("/submit")
    public ResponseEntity<?> reserve(@RequestBody Map<String, Object> request) {
        String dateStr = (String) request.get("date");
        // int roomId = Integer.parseInt(request.get("roomId").toString());

        List<String> times = (List<String>) request.get("times");

        // 사용자 정보는 세션 or 인증 객체에서
        // int studentId = getLoggedInStudentId();

        List<Map<String, Object>> reservationList = new ArrayList<>();
        for (String time : times) {
            Map<String, Object> row = new HashMap<>();
            row.put("date", dateStr);
            row.put("time", time);
            // row.put("studentId", studentId);
            // row.put("roomId", roomId);
            reservationList.add(row);
        }

        jobReserveService.insertBatch(reservationList);

        return ResponseEntity.ok(Map.of("result", "ok"));
    }

        
}
