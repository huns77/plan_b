package com.choongang.univ.residence.main.controller;

import com.choongang.univ.residence.main.dto.ResidenceApplicationDto;
import com.choongang.univ.residence.main.dto.ResidenceApplicationScheduleDto;
import com.choongang.univ.residence.main.dto.ResidenceBuildingDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomTypeDto;
import com.choongang.univ.residence.main.service.ResidenceManageServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Slf4j
@Controller
@RequestMapping("admin/residence/manage")
public class ResidenceManageController {
    @Autowired
    private ResidenceManageServiceImpl manageService;

    @RequestMapping("")
    public String mainPage() {
        return "residence/manage/mainPage";
    }

    @RequestMapping("/buildings")
    public String buildingsPage() {
        return "residence/manage/buildingPage";
    }

    @RequestMapping("/rooms")
    public String roomsPage(
            Model model,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {

        List<ResidenceBuildingDto> buildings = manageService.getBuildings(page);
        List<ResidenceRoomTypeDto> roomTypes = manageService.getRoomTypes();

        model.addAttribute("buildings", buildings);
        model.addAttribute("roomTypes", roomTypes);

        return "residence/manage/roomPage";
    }

    @RequestMapping("/schedules")
    public String schedulesPage() {
        return "residence/manage/schedulePage";
    }

    @RequestMapping("/roomApplications")
    public String roomApplicationsPage(Model model) {
        List<ResidenceApplicationScheduleDto> schedules = manageService.getApplicationSchedules(1);
        List<ResidenceRoomTypeDto> roomTypes = manageService.getRoomTypes();

        model.addAttribute("schedules", schedules);
        model.addAttribute("roomTypes", roomTypes);

        return "residence/manage/roomApplicationPage";
    }

    @RequestMapping("/applications")
    public String applicationsPage(Model model) {
        List<ResidenceApplicationScheduleDto> schedules = manageService.getApplicationSchedules(1);
        List<ResidenceRoomTypeDto> roomTypes = manageService.getRoomTypes();

        model.addAttribute("schedules", schedules);
        model.addAttribute("roomTypes", roomTypes);

        return "residence/manage/applicationPage";
    }

    @RequestMapping("/admissions")
    public String admissionsPage(Model model) {
        
        return "residence/manage/admissionPage";
    }

    @RequestMapping("/roomAssignments")
    public String roomAssignmentsPage() {
        return "residence/manage/assignRoomPage";
    }

    @RequestMapping("/roomAssignmentsStatus")
    public String roomAssignmentsStatusPage() {
        return "residence/manage/assignRoomStatusPage";
    }

    @RequestMapping("/payments")
    public String paymentsPage() {
        return "residence/manage/paymentPage";
    }

    @RequestMapping("/cancelApplication")
    public String cancelApplicationPage() {
        return "residence/manage/cancelApplicationPage";
    }
}