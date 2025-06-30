package com.choongang.univ.residence.main.controller;

import com.choongang.univ.residence.main.dto.ResidenceStatsDto;
import com.choongang.univ.residence.main.service.ResidenceStatsServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/residence/manage")
public class ResidenceStatsRestController {
    @Autowired
    private ResidenceStatsServiceImpl residenceStatsService;

    @GetMapping("/stats")
    public Map<String, Object> getStats(@RequestParam(name = "scheduleId", required = false) Integer scheduleId) {
        ResidenceStatsDto stats = residenceStatsService.getAllStats(scheduleId);
        return Map.of("result", stats);
    }

    @GetMapping("/allSchedules")
    public Map<String, Object> getAllApplicationSchedules() {
        List<Map<String, Object>> schedules = residenceStatsService.getAllApplicationSchedules();
        return Map.of("result", schedules);
    }
}