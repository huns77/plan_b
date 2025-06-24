package com.choongang.univ.residence.main.controller;

import com.choongang.univ.residence.main.dto.ResidenceApplicationScheduleDto;
import com.choongang.univ.residence.main.dto.ResidenceBuildingDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomTypeDto;
import com.choongang.univ.residence.main.dto.ResidenceSpaceDto;
import com.choongang.univ.residence.main.service.ResidenceApplicationServiceImpl;
import com.choongang.univ.residence.main.service.ResidenceFacilityServiceImpl;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Slf4j
@Controller
@RequestMapping("admin/residence/manage")
public class ResidenceManageController {
    @Autowired
    private ResidenceFacilityServiceImpl facilityService;

    @Autowired
    private ResidenceApplicationServiceImpl applicationService;

    @RequestMapping("")
    public String mainPage(Model model, HttpServletRequest request) {
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/manage/mainPage";
    }

    @RequestMapping("/buildingRegister")
    public String buildingRegisterPage(Model model, HttpServletRequest request) {
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/manage/buildingRegisterPage";
    }

    @RequestMapping("/buildings")
    public String buildingsPage(Model model, HttpServletRequest request) {
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/manage/buildingPage";
    }

    @RequestMapping("/rooms")
    public String roomsPage(Model model, HttpServletRequest request) {

        List<ResidenceBuildingDto> buildings = facilityService.getBuildings();
        List<ResidenceRoomTypeDto> roomTypes = facilityService.getRoomTypes();

        model.addAttribute("buildings", buildings);
        model.addAttribute("roomTypes", roomTypes);
        model.addAttribute("currentUri", request.getRequestURI());

        return "residence/manage/roomPage";
    }

    @RequestMapping("/schedules")
    public String schedulesPage(Model model, HttpServletRequest request) {
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/manage/schedulePage";
    }

    @RequestMapping("/roomRecruits")
    public String roomRecruitPage(Model model, HttpServletRequest request) {
        List<ResidenceApplicationScheduleDto> schedules = applicationService.getApplicationSchedules(1);
        List<ResidenceRoomTypeDto> roomTypes = facilityService.getRoomTypes("M");

        model.addAttribute("schedules", schedules);
        model.addAttribute("roomTypes", roomTypes);
        model.addAttribute("currentUri", request.getRequestURI());

        return "residence/manage/roomRecruitPage";
    }

    @RequestMapping("/applications")
    public String applicationsPage(Model model, HttpServletRequest request) {
        List<Integer> years = applicationService.getApplicationScheduleYears();
        List<ResidenceApplicationScheduleDto> schedules = applicationService.getApplicationSchedules(1);
        List<ResidenceRoomTypeDto> roomTypes = facilityService.getRoomTypes();

        model.addAttribute("years", years);
        model.addAttribute("schedules", schedules);
        model.addAttribute("roomTypes", roomTypes);
        model.addAttribute("currentUri", request.getRequestURI());

        return "residence/manage/applicationPage";
    }

    @RequestMapping("/admissions")
    public String admissionsPage(Model model, HttpServletRequest request) {
        List<Integer> years = applicationService.getApplicationScheduleYears();
        List<ResidenceApplicationScheduleDto> schedules = applicationService.getApplicationSchedules(1);
        List<ResidenceRoomTypeDto> roomTypes = facilityService.getRoomTypes();

        model.addAttribute("years", years);
        model.addAttribute("schedules", schedules);
        model.addAttribute("roomTypes", roomTypes);
        model.addAttribute("currentUri", request.getRequestURI());

        return "residence/manage/admissionPage";
    }

    @RequestMapping("/roomAssignments")
    public String roomAssignmentsPage(Model model, HttpServletRequest request) {
        List<ResidenceApplicationScheduleDto> schedules = applicationService.getApplicationSchedules(1);
        List<ResidenceRoomTypeDto> roomTypes = facilityService.getRoomTypes();

        model.addAttribute("schedules", schedules);
        model.addAttribute("roomTypes", roomTypes);
        model.addAttribute("currentUri", request.getRequestURI());

        return "residence/manage/roomAssignmentPage";
    }

    @RequestMapping("/roomAssignmentsStatus")
    public String roomAssignmentsStatusPage(Model model, HttpServletRequest request) {
        List<Integer> years = applicationService.getApplicationScheduleYears();
        List<ResidenceApplicationScheduleDto> schedules = applicationService.getApplicationSchedules(1);
        List<ResidenceBuildingDto> buildings = facilityService.getBuildings(1);
        List<ResidenceRoomTypeDto> roomTypes = facilityService.getRoomTypes();

        model.addAttribute("years", years);
        model.addAttribute("schedules", schedules);
        model.addAttribute("buildings", buildings);
        model.addAttribute("roomTypes", roomTypes);
        model.addAttribute("currentUri", request.getRequestURI());

        return "residence/manage/roomAssignmentStatusPage";
    }

    @RequestMapping("/payments")
    public String paymentsPage(Model model, HttpServletRequest request) {
        List<Integer> years = applicationService.getApplicationScheduleYears();
        List<ResidenceApplicationScheduleDto> schedules = applicationService.getApplicationSchedules(1);
        List<ResidenceRoomTypeDto> roomTypes = facilityService.getRoomTypes();

        model.addAttribute("years", years);
        model.addAttribute("schedules", schedules);
        model.addAttribute("roomTypes", roomTypes);
        model.addAttribute("currentUri", request.getRequestURI());

        return "residence/manage/paymentPage";
    }

    @RequestMapping("/applicationCancel")
    public String applicationCancelPage(Model model, HttpServletRequest request) {
        List<Integer> years = applicationService.getApplicationScheduleYears();
        List<ResidenceApplicationScheduleDto> schedules = applicationService.getApplicationSchedules(1);
        List<ResidenceRoomTypeDto> roomTypes = facilityService.getRoomTypes();

        model.addAttribute("years", years);
        model.addAttribute("schedules", schedules);
        model.addAttribute("roomTypes", roomTypes);
        model.addAttribute("currentUri", request.getRequestURI());

        return "residence/manage/applicationCancelPage";
    }

    @RequestMapping("/spaces")
    public String spacePage(Model model, HttpServletRequest request) {
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/manage/spacePage";
    }
    @RequestMapping("/writeSpaceProcess")
    public String writeSpaceProcess(@ModelAttribute ResidenceSpaceDto residenceSpaceDto){
        facilityService.createSpace(residenceSpaceDto);
        return "redirect:/admin/residence/manage/spaces";
    }

    
}   