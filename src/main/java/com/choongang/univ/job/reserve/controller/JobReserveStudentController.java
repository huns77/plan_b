package com.choongang.univ.job.reserve.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.job.reserve.dto.JobBuildingDto;
import com.choongang.univ.job.reserve.dto.JobCollegeDto;
import com.choongang.univ.job.reserve.dto.JobRoomDto;
import com.choongang.univ.job.reserve.service.JobReserveAdminServiceImpl;
import com.choongang.univ.job.reserve.service.JobReserveServiceImpl;

@Controller
@RequestMapping("job/reserve/student")
public class JobReserveStudentController {

    @Autowired
    private JobReserveAdminServiceImpl jobReserveAdminService;

    @Autowired
    private JobReserveServiceImpl jobReserveService;

    // 예약 신청 홈
    @RequestMapping("reserveMainPage")
    public String reserveMainPage(Model model){
        List<JobCollegeDto>collegeList = jobReserveAdminService.getAllColleges();
        model.addAttribute("collegeList", collegeList);
        
        return "job/reserve/student/reserveMainPage";
    }

    // 예약등록 페이지
    @RequestMapping("reservePage")
    public String reservePage(@RequestParam("roomId") int roomId,Model model){
        JobRoomDto jobRoomDto = jobReserveService.getRoomDtoService(roomId);
        int buildingId = jobRoomDto.getBuildingId();
        JobBuildingDto jobBuildingDto = jobReserveService.getBuildingDtoService(buildingId);
        int collegeId = jobBuildingDto.getCollegeId();
        String collegeName = jobReserveService.getCollegeNameService(collegeId);
        List<String> imgList = jobReserveService.getImgLinkService(roomId);
        model.addAttribute("collegeName", collegeName);
        model.addAttribute("jobBuildingDto", jobBuildingDto);
        model.addAttribute("jobRoomDto", jobRoomDto);
        model.addAttribute("imgList", imgList);

        return "job/reserve/student/reservePage";
    }
    
    @RequestMapping("myPage")
    public String myPage(){
        return "job/reserve/student/myPage";
    }
    

    // 예약 등록 페이지  - test용도
    @RequestMapping("bookingPage")
    public String booking(){
        return "job/reserve/student/bookingPage";
    }

    @RequestMapping("reserveSurvey")
    public String reserveSurvey(){
        return "job/reserve/student/reserveSurvey"; 
    }


}
