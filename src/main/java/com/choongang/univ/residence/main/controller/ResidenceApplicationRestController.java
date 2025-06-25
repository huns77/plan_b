package com.choongang.univ.residence.main.controller;

import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.residence.main.dto.ResidenceApplicationDto;
import com.choongang.univ.residence.main.dto.ResidenceApplicationScheduleDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomRecruitDto;
import com.choongang.univ.residence.main.dto.search.ResidenceApplicationSearchDto;
import com.choongang.univ.residence.main.service.ResidenceApplicationServiceImpl;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("api/residence/manage")
public class ResidenceApplicationRestController {
    @Autowired
    private ResidenceApplicationServiceImpl applicationService;

    @GetMapping("schedules")
    public Map<String, Object> getSchedules(
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {
        List<ResidenceApplicationScheduleDto> applicationSchedules = applicationService.getApplicationSchedules(page);
        int totalPages = applicationService.countApplicationSchedule();

        return Map.of("result", Map.of(
                "items", applicationSchedules,
                "totalPages", (int) Math.ceil(totalPages / (double) ResidenceApplicationServiceImpl.PAGE_COUNT))
        );
    }

    @PostMapping("schedule")
    public Map<String, Object> postSchedule(
            HttpSession session,
            @RequestBody ResidenceApplicationScheduleDto request) {
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        request.setAdministratorId(administrationDto.getId());

        applicationService.addApplicationSchedule(request);

        return Map.of();
    }

    @DeleteMapping("schedule/{id}")
    public Map<String, Object> deleteSchedule(@PathVariable("id") int id) {
        applicationService.deleteApplicationSchedule(id);

        return Map.of();
    }

    @GetMapping("roomRecruits")
    public Map<String, Object> getRoomRecruits(
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {
        List<Map<String, Object>> applicationRooms = applicationService.getRoomRecruits(page);
        int totalPages = applicationService.countRoomRecruit();

        return Map.of("result", Map.of(
                "items", applicationRooms,
                "totalPages", (int) Math.ceil(totalPages / (double) ResidenceApplicationServiceImpl.PAGE_COUNT)
        ));
    }

    @PostMapping("roomRecruit")
    public Map<String, Object> postRoomRecruit(@RequestBody ResidenceRoomRecruitDto request) {
        applicationService.addRoomRecruit(request);

        return Map.of();
    }

    @DeleteMapping("roomRecruit/{id}")
    public Map<String, Object> deleteRoomRecruit(@PathVariable("id") int id) {
        applicationService.deleteRoomRecruit(id);

        return Map.of();
    }

    @GetMapping("applications")
    public Map<String, Object> getApplications(
            @ModelAttribute ResidenceApplicationSearchDto request,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {

        List<ResidenceApplicationSearchDto> applications = applicationService.getApplications(request, page);
        int totalPages = applicationService.countApplications(request);

        return Map.of("result", Map.of(
                "items", applications,
                "totalPages", (int) Math.ceil(totalPages / (double) ResidenceApplicationServiceImpl.PAGE_COUNT)
        ));
    }

    @GetMapping("application/{id}")
    public Map<String, Object> getApplication(@PathVariable int id) {
        Map<String, Object> application = applicationService.getApplication(id);

        return Map.of("result", application);
    }

    @PutMapping("application/{id}")
    public Map<String, Object> putApplication(
            @PathVariable int id,
            @RequestBody ResidenceApplicationDto request) {
        request.setId(id);
        applicationService.editApplication(request);

        return Map.of();
    }

    @GetMapping("availableRooms")
    public Map<String, Object> getAvailableRooms(
            @RequestParam("applicationScheduleId") int applicationScheduleId,
            @RequestParam("roomTypeId") int roomTypeId) {
        List<Map<String, Object>> rooms = applicationService.getAllRoomByApplicationRoomId(applicationScheduleId, roomTypeId);

        return Map.of("result", rooms);
    }

    @GetMapping("roomRecruitApplications")
    public Map<String, Object> getRoomRecruitApplications(
            @RequestParam("applicationScheduleId") int applicationScheduleId,
            @RequestParam("roomTypeId") int roomTypeId) {
        List<Map<String, Object>> applications = applicationService.getAllRoomRecruitApplication(applicationScheduleId, roomTypeId);

        return Map.of("result", applications);
    }
}
