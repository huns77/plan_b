package com.choongang.univ.job.reserve.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("job/reserve/student")
public class JobReserveStudentController {

    // 예약 신청 홈
    @RequestMapping("reserveMainPage")
    public String reserveMainPage(){
        return "job/reserve/student/reserveMainPage";
    }

    // 예약 등록 페이지 
    @RequestMapping("bookingPage")
    public String booking(){
        return "job/reserve/student/bookingPage";
    }



}
