package com.choongang.univ.residence.main.controller;

import com.choongang.univ.residence.main.service.ResidenceAssignmentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/residence/manage")
public class ResidenceAssignmentRestController {
    @Autowired
    private ResidenceAssignmentServiceImpl assignmentService;

    @PostMapping("roomAssignment")
    public Map<String, Object> postRoomAssignment(@RequestBody List<Map<String, Object>> request) {
        assignmentService.addRoomAssignment(request);

        return Map.of();
    }

    @GetMapping("roomAssignments")
    public Map<String, Object> getRoomAssignments(
            @RequestParam(value = "year", required = false, defaultValue = "0") int year,
            @RequestParam(value = "term", required = false) String term,
            @RequestParam(value = "scheduleId", required = false, defaultValue = "0") int scheduleId,
            @RequestParam(value = "roomTypeId", required = false, defaultValue = "0") int roomTypeId,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {
        List<Map<String, Object>> assignments = assignmentService.getRoomAssignments(year, term, scheduleId, roomTypeId, page);

        return Map.of("result", assignments);
    }
}
