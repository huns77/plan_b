package com.choongang.univ.internship.counsel.administrator.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.internship.counsel.dto.InternshipCounselScheduleDto;


@Controller
@RequestMapping("admin/internship/counsel")
public class AdministratorController {
    @RequestMapping("consultationSchedulePage")
    public String consultationSchedulePage() {
        return "internship/counsel/administrator/consultationSchedulePage";
    }

    // @RequestMapping("resisterCounselScheduleProcess")
    // public String resisterCounselScheduleProcess(@RequestParam(name = "recurrenceDays", required = false) List<String> recurrenceDays,
    // @RequestParam(name = "recurrenceTimes", required = false) List<String> recurrenceTimes) {
    //     LocalDate now = LocalDate.now();
    //     LocalDate startDate = now.plusMonths(1).withDayOfMonth(1);
    //     LocalDate endDate = now.plusMonths(1).with(TemporalAdjusters.lastDayOfMonth());
    //     InternshipCounselScheduleDto internshipCounselScheduleDto = new InternshipCounselScheduleDto();
    //     internshipCounselScheduleDto.setStartDay(startDate);
    //     internshipCounselScheduleDto.setEndDay(endDate);
    //     for(String e : recurrenceDays){
    //         for(String a : recurrenceTimes){
    //             internshipCounselScheduleDto.setRecurrenceDay(e);
    //             LocalTime b = (LocalTime) a;
    //             internshipCounselScheduleDto.setRecurrenceTime(b);
    //         }
    //     }
    //     return new String();
    // }
    
}
