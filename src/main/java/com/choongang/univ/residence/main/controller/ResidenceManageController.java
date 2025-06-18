package com.choongang.univ.residence.main.controller;

import com.choongang.univ.residence.main.dto.ResidenceApplicationScheduleDto;
import com.choongang.univ.residence.main.dto.ResidenceArticleDto;
import com.choongang.univ.residence.main.dto.ResidenceBuildingDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomTypeDto;
import com.choongang.univ.residence.main.service.ResidenceManageServiceImpl;
import com.choongang.univ.residence.main.service.ResidenceStudentServiceImpl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Slf4j
@Controller
@RequestMapping("admin/residence/manage")
public class ResidenceManageController {

    @Autowired
    private ResidenceManageServiceImpl manageService;

    @Autowired
    private ResidenceStudentServiceImpl studentService;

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

    @RequestMapping("/roomRecruits")
    public String roomRecruitPage(Model model) {
        List<ResidenceApplicationScheduleDto> schedules = manageService.getApplicationSchedules(1);
        List<ResidenceRoomTypeDto> roomTypes = manageService.getRoomTypes("M");

        model.addAttribute("schedules", schedules);
        model.addAttribute("roomTypes", roomTypes);

        return "residence/manage/roomRecruitPage";
    }

    @RequestMapping("/applications")
    public String applicationsPage(Model model) {
        List<Integer> years = manageService.getApplicationScheduleYears();
        List<ResidenceApplicationScheduleDto> schedules = manageService.getApplicationSchedules(1);
        List<ResidenceRoomTypeDto> roomTypes = manageService.getRoomTypes();

        model.addAttribute("years", years);
        model.addAttribute("schedules", schedules);
        model.addAttribute("roomTypes", roomTypes);

        return "residence/manage/applicationPage";
    }

    @RequestMapping("/admissions")
    public String admissionsPage(Model model) {
        List<Integer> years = manageService.getApplicationScheduleYears();
        List<ResidenceApplicationScheduleDto> schedules = manageService.getApplicationSchedules(1);
        List<ResidenceRoomTypeDto> roomTypes = manageService.getRoomTypes();

        model.addAttribute("years", years);
        model.addAttribute("schedules", schedules);
        model.addAttribute("roomTypes", roomTypes);

        return "residence/manage/admissionPage";
    }

    @RequestMapping("/roomAssignments")
    public String roomAssignmentsPage(Model model) {
        List<ResidenceApplicationScheduleDto> schedules = manageService.getApplicationSchedules(1);
        List<ResidenceRoomTypeDto> roomTypes = manageService.getRoomTypes();

        model.addAttribute("schedules", schedules);
        model.addAttribute("roomTypes", roomTypes);

        return "residence/manage/roomAssignmentPage";
    }

    @RequestMapping("/roomAssignmentsStatus")
    public String roomAssignmentsStatusPage(Model model) {
        List<Integer> years = manageService.getApplicationScheduleYears();
        List<ResidenceApplicationScheduleDto> schedules = manageService.getApplicationSchedules(1);
        List<ResidenceRoomTypeDto> roomTypes = manageService.getRoomTypes();

        model.addAttribute("years", years);
        model.addAttribute("schedules", schedules);
        model.addAttribute("roomTypes", roomTypes);

        return "residence/manage/roomAssignmentStatusPage";
    }

    @RequestMapping("/payments")
    public String paymentsPage(Model model) {
        List<Integer> years = manageService.getApplicationScheduleYears();
        List<ResidenceApplicationScheduleDto> schedules = manageService.getApplicationSchedules(1);
        List<ResidenceRoomTypeDto> roomTypes = manageService.getRoomTypes();

        model.addAttribute("years", years);
        model.addAttribute("schedules", schedules);
        model.addAttribute("roomTypes", roomTypes);

        return "residence/manage/paymentPage";
    }

    @RequestMapping("/applicationCancel")
    public String applicationCancelPage(Model model) {
        List<Integer> years = manageService.getApplicationScheduleYears();
        List<ResidenceApplicationScheduleDto> schedules = manageService.getApplicationSchedules(1);
        List<ResidenceRoomTypeDto> roomTypes = manageService.getRoomTypes();

        model.addAttribute("years", years);
        model.addAttribute("schedules", schedules);
        model.addAttribute("roomTypes", roomTypes);

        return "residence/manage/applicationCancelPage";
    }

    @RequestMapping("/spaces")
    public String spacePage() {
        return "residence/manage/spacePage";
    }

    @RequestMapping("/articles")
    public String articlesPage(Model model) {
       
        return "residence/manage/articlePage";
    }
    @RequestMapping("/writeArticleProcess")
    public String writeArticleProcess(Model model, @RequestParam("id") int id, @ModelAttribute ResidenceArticleDto residenceArticleDto) {
        Map<Integer, String> categoryMap = studentService.categoryMap;
        residenceArticleDto.setCategoryId(id);
        manageService.createArticle(residenceArticleDto);

        model.addAttribute("categoryMap", categoryMap);
        return "redirect:/admin/residence/manage/articles";
    }
 
}   