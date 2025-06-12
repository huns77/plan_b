package com.choongang.univ.job.reserve.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.reserve.service.JobReserveServiceImpl;

@RestController
@RequestMapping("api/job/reserve/student")
public class JobReserveStudentRestController {

    @Autowired
    private JobReserveServiceImpl jobReserveServiceImpl;

    @RequestMapping("clickedDate")
    public Map<String, Object> handleClickedDate(@RequestBody Map<String, String> payload) {
        String dateString = payload.get("date");
        LocalDate date = LocalDate.parse(dateString); 

        int a = 1; // 임시 방번호 나중에 수정 하기 !!!
        jobReserveServiceImpl.searchDate(a, date);

        System.out.println("사용자가 클릭한 날짜: " + date);
        Map<String,Object> map = new HashMap<>();
        map.put("result","success");
        return map;
    }


}
