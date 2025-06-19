package com.choongang.univ.residence.main.controller;

import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.residence.main.dto.*;
import com.choongang.univ.residence.main.dto.search.ResidenceApplicationCancelSearchDto;
import com.choongang.univ.residence.main.service.ResidenceManageServiceImpl;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("api/residence/manage")
public class ResidenceManageRestController {
    @Autowired
    private ResidenceManageServiceImpl manageService;

    @GetMapping("buildings")
    public Map<String, Object> getBuildings(
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {
        List<ResidenceBuildingDto> buildings = manageService.getBuildings(page);

        return Map.of("result", buildings);
    }

    @PostMapping("building")
    public Map<String, Object> postBuilding(
            HttpSession session,
            @RequestBody ResidenceBuildingDto request) {
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");

        request.setAdministratorId(administrationDto.getId());
        manageService.addBuilding(request);

        return Map.of();
    }

    @GetMapping("rooms")
    public Map<String, Object> getRooms(@RequestParam("buildingId") int buildingId) {
        List<Map<String, Object>> rooms = manageService.getRooms(buildingId);
        Map<Integer, List<Map<String, Object>>> roomsByFloor = new HashMap<>();

        for (Map<String, Object> room : rooms) {
            int floor = (int) room.get("floors");
            roomsByFloor.computeIfAbsent(floor, k -> new ArrayList<>()).add(room);
        }

        return Map.of("result", roomsByFloor);
    }

    @PutMapping("rooms")
    public Map<String, Object> putRoomsType(@RequestBody Map<String, Object> request) {
        int roomTypeId = (int) request.get("roomTypeId");
        List<Integer> roomIdList = (List<Integer>) request.get("roomIdList");

        manageService.setRoomsType(roomTypeId, roomIdList);

        return Map.of();
    }

    @GetMapping("roomTypes")
    public Map<String, Object> getRoomTypes(@RequestParam(value = "gender", required = false) String gender) {
        List<ResidenceRoomTypeDto> roomTypes = manageService.getRoomTypes(gender);
        return Map.of("result", roomTypes);
    }

    @GetMapping("schedules")
    public Map<String, Object> getSchedules(
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {
        List<ResidenceApplicationScheduleDto> applicationSchedules = manageService.getApplicationSchedules(page);

        return Map.of("result", applicationSchedules);
    }

    @PostMapping("schedule")
    public Map<String, Object> postSchedule(
            HttpSession session,
            @RequestBody ResidenceApplicationScheduleDto request) {
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        request.setAdministratorId(administrationDto.getId());

        manageService.addApplicationSchedule(request);

        return Map.of();
    }

    @DeleteMapping("schedule/{id}")
    public Map<String, Object> deleteSchedule(@PathVariable("id") int id) {
        manageService.deleteApplicationSchedule(id);

        return Map.of();
    }

    @GetMapping("roomRecruits")
    public Map<String, Object> getRoomRecruits() {
        List<Map<String, Object>> applicationRooms = manageService.getRoomRecruits();

        return Map.of("result", applicationRooms);
    }

    @PostMapping("roomRecruit")
    public Map<String, Object> postRoomRecruit(@RequestBody ResidenceRoomRecruitDto request) {
        manageService.addRoomRecruit(request);

        return Map.of();
    }

    @DeleteMapping("roomRecruit/{id}")
    public Map<String, Object> deleteRoomRecruit(@PathVariable("id") int id) {
        manageService.deleteRoomRecruit(id);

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
        List<Map<String, Object>> applications = manageService.getApplications(
                year, term, scheduleId, roomTypeId, applicationStatus, page);

        return Map.of("result", applications);
    }

    @GetMapping("application/{id}")
    public Map<String, Object> getApplication(@PathVariable int id) {
        Map<String, Object> application = manageService.getApplication(id);

        return Map.of("result", application);
    }

    @PutMapping("application/{id}")
    public Map<String, Object> putApplication(
            @PathVariable int id,
            @RequestBody ResidenceApplicationDto request) {
        request.setId(id);
        manageService.editApplication(request);

        return Map.of();
    }

    @GetMapping("availableRooms")
    public Map<String, Object> getAvailableRooms(
            @RequestParam("applicationScheduleId") int applicationScheduleId,
            @RequestParam("roomTypeId") int roomTypeId) {
        List<Map<String, Object>> rooms = manageService.getAllRoomByApplicationRoomId(applicationScheduleId, roomTypeId);

        return Map.of("result", rooms);
    }

    @GetMapping("roomRecruitApplications")
    public Map<String, Object> getRoomRecruitApplications(
            @RequestParam("applicationScheduleId") int applicationScheduleId,
            @RequestParam("roomTypeId") int roomTypeId) {
        List<Map<String, Object>> applications = manageService.getAllRoomRecruitApplication(applicationScheduleId, roomTypeId);

        return Map.of("result", applications);
    }

    @PostMapping("roomAssignment")
    public Map<String, Object> postRoomAssignment(@RequestBody List<Map<String, Object>> request) {
        manageService.addRoomAssignment(request);

        return Map.of();
    }

    @GetMapping("roomAssignments")
    public Map<String, Object> getRoomAssignments(
            @RequestParam(value = "year", required = false, defaultValue = "0") int year,
            @RequestParam(value = "term", required = false) String term,
            @RequestParam(value = "scheduleId", required = false, defaultValue = "0") int scheduleId,
            @RequestParam(value = "roomTypeId", required = false, defaultValue = "0") int roomTypeId,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {
        List<Map<String, Object>> assignments = manageService.getRoomAssignments(year, term, scheduleId, roomTypeId, page);

        return Map.of("result", assignments);
    }

    @GetMapping("payments")
    public Map<String, Object> getPayments(
            @RequestParam(value = "year", required = false, defaultValue = "0") int year,
            @RequestParam(value = "term", required = false) String term,
            @RequestParam(value = "scheduleId", required = false, defaultValue = "0") int scheduleId,
            @RequestParam(value = "roomTypeId", required = false, defaultValue = "0") int roomTypeId,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {

        List<Map<String, Object>> payments = manageService.getPayments(year, term, scheduleId, roomTypeId, page);

        return Map.of("result", payments);
    }

    @PutMapping("payments")
    public Map<String, Object> putPayments(@RequestBody List<ResidencePaymentHistoryDto> request) {
        manageService.completePaymentAndRegisterStudent(request);

        return Map.of();
    }

    @GetMapping("applicationCancels")
    public Map<String, Object> getApplicationCancels(
            @ModelAttribute ResidenceApplicationCancelSearchDto request,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {
        List<Map<String, Object>> cancels = manageService.getApplicationCancels(request, page);
        int totalPages = manageService.countApplicationCancels(request);

        return Map.of("result", Map.of(
                "items", cancels,
                "totalPages", Math.ceil(totalPages / 10.0)
        ));
    }

    // 사용자 입장에선 post가 맞지만 관리자 입장에선 put?
    @PutMapping("applicationCancel")
    public Map<String, Object> putApplicationCancel(@RequestBody List<ResidenceApplicationCancelDto> request) {
        manageService.doApplicationCancels(request);

        return Map.of();
    }
}
