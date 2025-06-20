package com.choongang.univ.residence.main.controller;

import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.residence.main.dto.ResidenceApplicationDto;
import com.choongang.univ.residence.main.dto.ResidenceApplicationScheduleDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomRecruitDto;
import com.choongang.univ.residence.main.service.ResidenceApplicationServiceImpl;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/residence/manage")
public class ResidenceApplicationRestController {
    @Autowired
    private ResidenceApplicationServiceImpl applicationService;

    @GetMapping("schedules")
    public Map<String, Object> getSchedules(
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {
        List<ResidenceApplicationScheduleDto> applicationSchedules = applicationService.getApplicationSchedules(page);

        return Map.of("result", applicationSchedules);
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
    public Map<String, Object> getRoomRecruits() {
        List<Map<String, Object>> applicationRooms = applicationService.getRoomRecruits();

        return Map.of("result", applicationRooms);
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
            @RequestParam(value = "year", required = false, defaultValue = "0") int year,
            @RequestParam(value = "term", required = false) String term,
            @RequestParam(value = "scheduleId", required = false, defaultValue = "0") int scheduleId,
            @RequestParam(value = "roomTypeId", required = false, defaultValue = "0") int roomTypeId,
            @RequestParam(value = "applicationStatus", required = false) String applicationStatus,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {
        List<Map<String, Object>> applications = applicationService.getApplications(
                year, term, scheduleId, roomTypeId, applicationStatus, page);

        return Map.of("result", applications);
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
