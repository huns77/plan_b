package com.choongang.univ.job.reserve.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.job.reserve.dto.JobCollegeDto;
import com.choongang.univ.job.reserve.service.JobReserveAdminServiceImpl;

@Controller
@RequestMapping("job/reserve/student")
public class JobReserveStudentController {

    @Autowired
    private JobReserveAdminServiceImpl jobReserveAdminService;

    // 예약 신청 홈
    @RequestMapping("reserveMainPage")
    public String reserveMainPage(Model model){
        List<JobCollegeDto>collegeList = jobReserveAdminService.getAllColleges();
        model.addAttribute("collegeList", collegeList);
        
        return "job/reserve/student/reserveMainPage";
    }

    // 예약 등록 페이지 
    @RequestMapping("bookingPage")
    public String booking(){
        return "job/reserve/student/bookingPage";
    }



}
