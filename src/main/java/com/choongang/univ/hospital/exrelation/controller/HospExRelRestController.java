package com.choongang.univ.hospital.exrelation.controller;

import com.choongang.univ.hospital.dto.HospPtDetailDto;
import com.choongang.univ.hospital.dto.HospPtWithStudentDto;
import com.choongang.univ.hospital.exrelation.service.HospExRelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
 
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/hosp/exrelation")
public class HospExRelRestController {

    private final HospExRelService hospExRelService;

    @GetMapping("/waitingAndTreatPTList")
    public List<HospPtWithStudentDto> showWaitingAndTreatPTList() {
        return hospExRelService.getWaitingAndTreatHospPtStudentList();
    }

    @GetMapping("/waitingPTList")
    public List<HospPtWithStudentDto> showWaitingPTList() {
        return hospExRelService.getWaitingHospPtStudentList();
    }

    @RequestMapping("/personalChart")
    public List<HospPtDetailDto> showPersonalChart(
            @RequestParam("stdId") int stdId
    ) {
        return hospExRelService.getPersonalChart(stdId);
    }

    @GetMapping("/personalSequence")
    public List<HospPtDetailDto> showPersonalSequence(
            @RequestParam(name = "date", defaultValue = "0", required = false) String date
    ) {
        System.out.println("date = " + date);

        if (date.equals("0")) {
            LocalDate today = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            date = today.format(formatter);
        }
//        return hospExRelService.getPersonalSequence("2025-06-17");
        return hospExRelService.getPersonalSequence(date);
//        return List.of();
    }

    @RequestMapping("/enteringPt")
    public Map<String, Object> enteringPt(
            @RequestParam("ptId") int ptId
    ) {
        hospExRelService.enteringPt(ptId);
        return Map.of();
    }

    @RequestMapping("/waitingPt")
    public Map<String, Object> waitingPt(
            @RequestParam("ptId") int ptId
    ) {
        hospExRelService.waitingPt(ptId);
        return Map.of();
    }
}
