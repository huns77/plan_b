package com.choongang.univ.job.reserve.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("job/reserve/admin")
public class JobReserveAdminController {

    // 강의실 등록 
    @RequestMapping("registerPage")
    public String resgisterPage(){
        return "job/reserve/admin/registerPage";
    }

    // 강의실 관리
    // public String 


    // 강의실 정보 수정

    // 강의실 정보 삭제


}
