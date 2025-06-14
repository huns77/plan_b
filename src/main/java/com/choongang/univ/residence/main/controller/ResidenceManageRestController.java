package com.choongang.univ.residence.main.controller;

import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.residence.main.dto.ResidenceApplicationDto;
import com.choongang.univ.residence.main.dto.ResidenceApplicationRoomDto;
import com.choongang.univ.residence.main.dto.ResidenceApplicationScheduleDto;
import com.choongang.univ.residence.main.dto.ResidenceBuildingDto;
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

    @GetMapping("applicationRooms")
    public Map<String, Object> getApplicationRooms() {
        List<Map<String, Object>> applicationRooms = manageService.getApplicationRooms();

        return Map.of("result", applicationRooms);
    }

    @PostMapping("applicationRoom")
    public Map<String, Object> postApplicationRoom(@RequestBody ResidenceApplicationRoomDto request) {
        manageService.addApplicationRoom(request);

        return Map.of();
    }

    @DeleteMapping("applicationRoom/{id}")
    public Map<String, Object> deleteApplicationRoom(@PathVariable("id") int id) {
        manageService.deleteApplicationRoom(id);

        return Map.of();
    }

    @GetMapping("applications")
    public Map<String, Object> getApplications(
            @RequestParam(value = "year", required = false, defaultValue = "0") int year,
            @RequestParam(value = "term", required = false) String term,
            @RequestParam(value = "roomTypeId", required = false, defaultValue = "0") int roomTypeId,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {
        List<Map<String, Object>> applications = manageService.getApplications(year, term, roomTypeId, page);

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
}
