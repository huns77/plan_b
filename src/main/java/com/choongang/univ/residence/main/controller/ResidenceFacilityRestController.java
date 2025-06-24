package com.choongang.univ.residence.main.controller;

import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.residence.main.dto.ResidenceBuildingDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomTypeDto;
import com.choongang.univ.residence.main.service.ResidenceFacilityServiceImpl;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/residence/manage")
public class ResidenceFacilityRestController {
    @Autowired
    private ResidenceFacilityServiceImpl facilityService;

    @GetMapping("buildings")
    public Map<String, Object> getBuildings(
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {
        List<ResidenceBuildingDto> buildings = facilityService.getBuildings(page);
        int totalPages = facilityService.countBuildings();

        return Map.of("result", Map.of(
                "items", buildings,
                "totalPages", (int) Math.ceil(totalPages / (double) ResidenceFacilityServiceImpl.PAGE_COUNT)
        ));
    }

    @PostMapping("building")
    public Map<String, Object> postBuilding(
            HttpSession session,
            @RequestPart("request") ResidenceBuildingDto request,
            @RequestPart("uploadFiles") List<MultipartFile> uploadFiles) {
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");

        request.setAdministratorId(administrationDto.getId());
        facilityService.addBuilding(request, uploadFiles);

        return Map.of();
    }

    @GetMapping("rooms")
    public Map<String, Object> getRooms(@RequestParam("buildingId") int buildingId) {
        List<Map<String, Object>> rooms = facilityService.getRooms(buildingId);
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

        facilityService.setRoomsType(roomTypeId, roomIdList);

        return Map.of();
    }

    @GetMapping("roomTypes")
    public Map<String, Object> getRoomTypes(@RequestParam(value = "gender", required = false) String gender) {
        List<ResidenceRoomTypeDto> roomTypes = facilityService.getRoomTypes(gender);
        return Map.of("result", roomTypes);
    }
}
