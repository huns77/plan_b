package com.choongang.univ.job.reserve.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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



}
