package com.choongang.univ.hospital.exrelation.controller;

import com.choongang.univ.hospital.dto.HospPTWithStudentDto;
import com.choongang.univ.hospital.exrelation.service.HospExRelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("api/hosp/exrelation")
public class HospExRelRestController {

    private final HospExRelService hospExRelService;

    @GetMapping("waitingPTList")
    public List<HospPTWithStudentDto> showWaitingPTList() {
        return hospExRelService.getWaitingHospPTStudentList();
    }

//    @GetMapping("personalChart")
//    public
}
