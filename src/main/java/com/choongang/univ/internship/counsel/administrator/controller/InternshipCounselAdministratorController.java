package com.choongang.univ.internship.counsel.administrator.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.internship.counsel.administrator.service.InternshipCounselAdministratorService;
import com.choongang.univ.internship.counsel.dto.InternshipCounselReportDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselScheduleDto;
import com.choongang.univ.portal.dto.AdministrationDto;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.RequestMethod;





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

        InternshipCounselScheduleDto internshipCounselScheduleDto = new InternshipCounselScheduleDto();
        
        AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
        internshipCounselScheduleDto.setAdministratorId(administrationDto.getId());
        // internshipCounselScheduleDto.setAdministratorId(3);
        
        

        LocalDate now = LocalDate.now();
        // now = now.minusMonths(1);
        LocalDate startDate;
        LocalDate endDate;

       
       
        if(now.getDayOfMonth()< 5 ){
            
            startDate = now.plusMonths(1).withDayOfMonth(1);
            endDate = now.plusMonths(1).with(TemporalAdjusters.lastDayOfMonth());
            
            List<InternshipCounselScheduleDto> counselScheduleList = administratorService.findAdministratorScheduleByAdministratorIdAndStartDateService(administrationDto.getId(),startDate);
            
            
            internshipCounselScheduleDto.setStartDay(startDate);
            internshipCounselScheduleDto.setEndDay(endDate);

            if(counselScheduleList.size()>0){
                administratorService.deleteCounselScheduleService(internshipCounselScheduleDto.getAdministratorId(),startDate);

                for(String e : recurrenceDays){
                for(LocalTime a : recurrenceTimes){
                    internshipCounselScheduleDto.setRecurrenceDay(e);
                    internshipCounselScheduleDto.setRecurrenceTime(a);
                    administratorService.resisterCounselScheduleService(internshipCounselScheduleDto);
                }
                }
            }else{
                for(String e : recurrenceDays){
                for(LocalTime a : recurrenceTimes){
                    internshipCounselScheduleDto.setRecurrenceDay(e);
                    internshipCounselScheduleDto.setRecurrenceTime(a);
                    administratorService.resisterCounselScheduleService(internshipCounselScheduleDto);
                }
                }
            }
    
    
        }else{ //6일부터 이쪽

            startDate = now.plusMonths(2).withDayOfMonth(1);
            endDate = now.plusMonths(2).with(TemporalAdjusters.lastDayOfMonth());

            // startDate = now.plusMonths(1).withDayOfMonth(1);
            // endDate = now.plusMonths(1).with(TemporalAdjusters.lastDayOfMonth());
            
            
            List<InternshipCounselScheduleDto> counselScheduleList = administratorService.findAdministratorScheduleByAdministratorIdAndStartDateService(administrationDto.getId(),startDate);
            // List<InternshipCounselScheduleDto> counselScheduleList = administratorService.findAdministratorScheduleByAdministratorIdAndStartDateService(1,startDate);

            internshipCounselScheduleDto.setStartDay(startDate);
            internshipCounselScheduleDto.setEndDay(endDate);

            
            if(counselScheduleList.size()>0){
                administratorService.deleteCounselScheduleService(internshipCounselScheduleDto.getAdministratorId(),startDate);
                for(String e : recurrenceDays){
                for(LocalTime a : recurrenceTimes){
                    internshipCounselScheduleDto.setRecurrenceDay(e);
                    internshipCounselScheduleDto.setRecurrenceTime(a);
                    administratorService.resisterCounselScheduleService(internshipCounselScheduleDto);
                }
                }
            }else{
                for(String e : recurrenceDays){
                for(LocalTime a : recurrenceTimes){
                    internshipCounselScheduleDto.setRecurrenceDay(e);
                    internshipCounselScheduleDto.setRecurrenceTime(a);
                    administratorService.resisterCounselScheduleService(internshipCounselScheduleDto);
                }
                }
            }
        }
            
        return "redirect:/internship/counsel/admin/consultationSchedulePage";
    }

    @RequestMapping("pendingCounselPage")
    public String pendingCounselPage() {
        return "internship/counsel/administrator/pendingCounselPage";
    }
    
    @RequestMapping("CounselPlacePage")
    public String CounselPlacePage() {
        return "internship/counsel/administrator/CounselPlacePage";
    }

    @RequestMapping("registerCounselPlacePage")
    public String registerCounselPlacePage() {
        return "internship/counsel/administrator/registerCounselPlacePage";
    }

    @RequestMapping("registerCounselPage")
    public String registerCounselPage() {
        return "internship/counsel/administrator/registerCounselPage";
    }

    @RequestMapping("counselingListPage")
    public String counselingListPage() {
        return "internship/counsel/administrator/counselingListPage";
    }
    
     @RequestMapping("counselHome")
    public String counselHome() {
        return "internship/counsel/administrator/counselHome";
    }

    @RequestMapping("reviewPage")
    public String reviewPage() {
        return "internship/counsel/administrator/reviewPage";
    }
    
    @RequestMapping("registerReportPage")
    public String registerReportPage() {
        return "internship/counsel/administrator/registerReportPage";
    }

    @RequestMapping("registerReportProcess")
    public String registerReportProcess(@ModelAttribute InternshipCounselReportDto internshipCounselReportDto, HttpSession session) {
        AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
        internshipCounselReportDto.setAdministratorId(administrationDto.getId());
        administratorService.registerReportService(internshipCounselReportDto);
        return "redirect:/internship/counsel/admin/counselHome";
    }

    @RequestMapping("readReportPage")
    public String readReportPage() {
        return "internship/counsel/administrator/readReportPage";
    }

     @RequestMapping("updateReportPage")
    public String updateReportPage() {
        return "internship/counsel/administrator/updateReportPage";
    }

    @RequestMapping("studentCounselingLogPage")
    public String studentCounselingLogPage() {
        return "internship/counsel/administrator/studentCounselingLogPage";
    }
    
    
  
    
    
 
}
