package com.choongang.univ.residence.main.controller;

import com.choongang.univ.residence.main.dto.search.ResidenceRoomAssignmentSearchDto;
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
            @ModelAttribute ResidenceRoomAssignmentSearchDto request,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {
        List<ResidenceRoomAssignmentSearchDto> assignments = assignmentService.getRoomAssignments(request, page);
        int totalPages = assignmentService.countRoomAssignments(request);
        
        return Map.of("result", Map.of(
                "items", assignments,
                "totalPages", (int) Math.ceil(totalPages / (double) ResidenceAssignmentServiceImpl.PAGE_COUNT)
        ));
    }
}
