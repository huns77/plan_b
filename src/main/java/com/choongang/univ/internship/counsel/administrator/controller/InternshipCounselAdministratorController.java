package com.choongang.univ.internship.counsel.administrator.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.internship.counsel.administrator.service.InternshipCounselAdministratorService;
import com.choongang.univ.internship.counsel.dto.InternshipCounselScheduleDto;
import com.choongang.univ.portal.dto.AdministrationDto;

import jakarta.servlet.http.HttpSession;




@Controller
@RequestMapping("internship/counsel/admin")
public class InternshipCounselAdministratorController{
    @Autowired
    private InternshipCounselAdministratorService administratorService;

    @RequestMapping("consultationSchedulePage")
    public String consultationSchedulePage() {
        return "internship/counsel/administrator/consultationSchedulePage";
    }

    @RequestMapping("resisterCounselScheduleProcess")
    public String resisterCounselScheduleProcess(HttpSession session,@RequestParam(name = "recurrenceDay", required = false) List<String> recurrenceDays,
    @RequestParam(name = "recurrenceTime", required = false) List<LocalTime> recurrenceTimes) {
        LocalDate now = LocalDate.now();
        // now = now.minusMonths(1);
        LocalDate startDate;
        LocalDate endDate;
        // AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
        if(now.getDayOfMonth()< 25 ){
        startDate = now.plusMonths(1).withDayOfMonth(1);
        endDate = now.plusMonths(1).with(TemporalAdjusters.lastDayOfMonth());}
        else{ 
        startDate = now.plusMonths(2).withDayOfMonth(1);
        endDate = now.plusMonths(2).with(TemporalAdjusters.lastDayOfMonth());}
        System.out.println(startDate);
        System.out.println(endDate);
            
        InternshipCounselScheduleDto internshipCounselScheduleDto = new InternshipCounselScheduleDto();
        internshipCounselScheduleDto.setStartDay(startDate);
        internshipCounselScheduleDto.setEndDay(endDate);
        
        // internshipCounselScheduleDto.setAdministratorId(administrationDto.getId());
        // administratorService.findAdministratorScheduleByadministratorIdService(administrationDto.getId());
        List<InternshipCounselScheduleDto> counselScheduleList = administratorService.findAdministratorScheduleByAdministratorIdService(1);
        internshipCounselScheduleDto.setAdministratorId(1);
        if(counselScheduleList.size()>0){
            administratorService.deleteCounselScheduleService(internshipCounselScheduleDto.getAdministratorId());
        }
        
        for(String e : recurrenceDays){
            for(LocalTime a : recurrenceTimes){
                internshipCounselScheduleDto.setRecurrenceDay(e);
                internshipCounselScheduleDto.setRecurrenceTime(a);
                administratorService.resisterCounselScheduleService(internshipCounselScheduleDto);
            }
        }
        return "redirect:/internship/counsel/admin/consultationSchedulePage";
    }

   
    
    
}
