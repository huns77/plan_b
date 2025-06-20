package com.choongang.univ.hospital.exrelation.controller;

import com.choongang.univ.hospital.dto.*;
import com.choongang.univ.hospital.exrelation.service.HospExRelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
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

//    @PostMapping("/treatFinProcess")
//    public Map<String , Object> treatFinProcess(
//            @RequestBody  ) {
//
//        return Map.of();
//    }

    @GetMapping("/reservationList")
    public List<HospResWithStudentDto> showReservationList(
            @RequestParam(name = "date", defaultValue = "0", required = false) String date
    ) {
//        System.out.println("date = " + date);

        if (date.equals("0")) {
            LocalDate today = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            date = today.format(formatter);
        }

        return hospExRelService.getReservationList(date);
    }

    @GetMapping("/registerList")
    public List<HospRegWithStudentDto> showRegisterList(
            @RequestParam(name = "date", defaultValue = "0", required = false) String date
    ) {
        if (date.equals("0")) {
            LocalDate today = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            date = today.format(formatter);
        }
        return hospExRelService.getRegisterList(date);
    }


//    @GetMapping("/waitingPTList")
//    public List<HospPtWithStudentDto> showWaitingPTList() {
//        return hospExRelService.getWaitingHospPtStudentList();
//    }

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
//        System.out.println("date = " + date);

        if (date.equals("0")) {
            LocalDate today = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            date = today.format(formatter);
        }
        return hospExRelService.getPersonalSequence(date);
    }

    @PostMapping("/registerPatient")
    public Map<String, Object> registerPatient(
            @RequestBody HospRegRequestDto hospRegRequestDto
    ) {
        try {
            hospExRelService.registerPatient(hospRegRequestDto);
        } catch (NullPointerException error) {
            log.warn(String.valueOf(error));
            return Map.of("result", false);
        }
        return Map.of("result", true);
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

    @PatchMapping("/printRx")
    public Map<String, Object> printRx(
            @RequestBody HospRxDto hospRxDto
    ) {
//        log.info(String.valueOf(hospRxDto));
        hospExRelService.printRx(hospRxDto);

        return Map.of();
    }


}
