package com.choongang.univ.barrierfree.consult.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.barrierfree.consult.dto.RealScheduleDto;
import com.choongang.univ.barrierfree.consult.service.consultServiceImpl;
import com.choongang.univ.barrierfree.consult.service.consultStudentServiceImpl;

@RestController
@RequestMapping("api/disstudent")
public class ConsultRestController {

    @Autowired
    private consultServiceImpl consultService;

    @Autowired
    private consultStudentServiceImpl consultStudentService;

    @GetMapping("getCounselorList")
    public List<Map<String, Object>> getCounselorList() {
        return consultService.getAllCounselors();
    }

    @GetMapping("getSchedulesByCounselor")
    public List<Map<String, Object>> getSchedulesByCounselor(@RequestParam("counselorId") int counselorId) {
        return consultStudentService.getScheduleByCounselorId(counselorId);
    }

    @GetMapping("schedule")
    public List<RealScheduleDto> getScheduleByCounselorIdAndDate(
        @RequestParam("counselorId") int counselorId,
        @RequestParam("date") String dateStr
    ) {
        LocalDate date = LocalDate.parse(dateStr); 
        return consultStudentService.getScheduleByCounselorIdAndDate(counselorId, date);
    }
}