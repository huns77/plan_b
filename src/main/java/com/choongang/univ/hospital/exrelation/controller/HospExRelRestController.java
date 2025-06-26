package com.choongang.univ.hospital.exrelation.controller;

import com.choongang.univ.hospital.dto.*;
import com.choongang.univ.hospital.exrelation.service.HospExRelService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("api/hosp/exrelation")
public class HospExRelRestController {

    private final HospExRelService hospExRelService;
    private final ObjectMapper objectMapper;

    @GetMapping("waitingAndTreatPTList")
    public List<HospPtWithStudentDto> showWaitingAndTreatPTList() {
        return hospExRelService.getWaitingAndTreatHospPtStudentList();
    }

//    @PostMapping("/treatFinProcess")
//    public Map<String , Object> treatFinProcess(
//            @RequestBody  ) {
//
//        return Map.of();
//    }

    @GetMapping("reservationList")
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

    @GetMapping("registerList")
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

    @PostMapping("/reservationPtComing")
    public ResponseEntity<Map<String,Object>> reservationPtComing(
            @RequestBody HospPtRequestDto hospPtRequestDto
    ) {
        System.out.println("hospPtDto = " + hospPtRequestDto);

        hospExRelService.reservationToPt(hospPtRequestDto);

        return ResponseEntity.ok(Map.of(
                "status", "ok",
                "data", hospPtRequestDto
        ));
    }


//    @GetMapping("/waitingPTList")
//    public List<HospPtWithStudentDto> showWaitingPTList() {
//        return hospExRelService.getWaitingHospPtStudentList();
//    }

    @RequestMapping("personalChart")
    public List<HospPtDetailDto> showPersonalChart(
            @RequestParam("stdId") int stdId
    ) {
        return hospExRelService.getPersonalChart(stdId);
    }

    @GetMapping("personalSequence")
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

    @PostMapping("registerPatient")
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


    @RequestMapping("enteringPt")
    public Map<String, Object> enteringPt(
            @RequestParam("ptId") int ptId
    ) {
        hospExRelService.enteringPt(ptId);
        return Map.of();
    }

    @RequestMapping("waitingPt")
    public Map<String, Object> waitingPt(
            @RequestParam("ptId") int ptId
    ) {
        hospExRelService.waitingPt(ptId);
        return Map.of();
    }

    @PatchMapping("printRx")
    public Map<String, Object> printRx(
            @RequestBody HospRxDto hospRxDto
    ) {
//        log.info(String.valueOf(hospRxDto));
        hospExRelService.printRx(hospRxDto);

        return Map.of();
    }

    @GetMapping("disease")
    public List<HospDiseaseDto> diseaseList() {
        return hospExRelService.getDiseaseList();
    }

    @GetMapping("medicine")
    public List<HospMedicineDto> medicineList() {
        return hospExRelService.getMedicineList();
    }

    @PostMapping(
            path = "submitChart",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public Map<Object, Object> submitChart(
            @RequestParam Long ptId,
            @RequestParam String symptom,
            @RequestParam String treatEx,
            @RequestParam String history,
            @RequestParam String medicine,
            @RequestParam String exam,
            @RequestParam String judge,
            @RequestParam String dx,
            @RequestParam String followPlan,
            @RequestParam String guide,
            @RequestParam String comment,
            @RequestParam String diagnoses,      // JSON 으로 직렬화된 문자열
            @RequestParam String prescriptions,  // JSON 으로 직렬화된 문자열
            @RequestPart(value = "photos", required = false) List<MultipartFile> photos
    ) throws Exception {
        // 1) JSON 파싱
        List<HospDiseaseDto> hospDiseaseDtoList = objectMapper.readValue(
                diagnoses, new TypeReference<List<HospDiseaseDto>>() {
                }
        );
        for (HospDiseaseDto di : hospDiseaseDtoList) {
            System.out.println("di = " + di);
        }

        List<HospRxMeRequestDto> hospRxMeRequestDtoList = objectMapper.readValue(
                prescriptions, new TypeReference<List<HospRxMeRequestDto>>() {
                }
        );
        for (HospRxMeRequestDto rx : hospRxMeRequestDtoList) {
            System.out.println("rx = " + rx);
        }

        // 2) 전체 요청 DTO에 세팅
        HospChartRequestDto dto = new HospChartRequestDto();
        dto.setPtId(ptId);
        dto.setSymptom(symptom);
        dto.setTreatEx(treatEx);
        dto.setHistory(history);
        dto.setMedicine(medicine);
        dto.setExam(exam);
        dto.setJudge(judge);
        dto.setDx(dx);
        dto.setFollowPlan(followPlan);
        dto.setGuide(guide);
        dto.setComment(comment);
        dto.setHospDiseaseDtoList(hospDiseaseDtoList);
        dto.setHospRxMeRequestDtoList(hospRxMeRequestDtoList);

        System.out.println("dto = " + dto);

        for (MultipartFile mu : photos) {
            System.out.println("mu = " + mu);
        }

        // 3) 서비스 호출 (DB 저장, 파일 처리 등)
//        chartService.saveChart(dto, photos);

//        return ResponseEntity.ok().body(Map.of("success", true));
        return Map.of();
    }

}
