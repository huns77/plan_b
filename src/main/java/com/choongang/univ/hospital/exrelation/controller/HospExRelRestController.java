package com.choongang.univ.hospital.exrelation.controller;

import com.choongang.univ.hospital.dto.*;
import com.choongang.univ.hospital.exrelation.service.HospExRelService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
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
    public ResponseEntity<Map<String, Object>> reservationPtComing(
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
        System.out.println("hospRegRequestDto = " + hospRegRequestDto);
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
        log.info(String.valueOf(hospRxDto));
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
            @RequestParam int ptId,
            @RequestParam(required = false) String symptom,
            @RequestParam(required = false) String treatEx,
            @RequestParam(required = false) String history,
            @RequestParam(required = false) String medication,
            @RequestParam(required = false) String exam,
            @RequestParam(required = false) String judge,
            @RequestParam(required = false) String dx,
            @RequestParam(required = false) String followPlan,
            @RequestParam(required = false) String guide,
            @RequestParam(required = false) String comment,
            @RequestParam(value = "diagnoses", required = false) String diagnosesJson,
            @RequestParam(value = "prescriptions", required = false) String prescriptionsJson,
            @RequestPart(value = "photos", required = false) List<MultipartFile> photos
    ) throws Exception {

        // — 1) JSON 파싱 (null 이거나 빈 문자열이면 빈 리스트)
        List<HospDiseaseDto> hospDiseaseDtoList = Collections.emptyList();
        if (diagnosesJson != null && !diagnosesJson.isBlank()) {
            hospDiseaseDtoList = objectMapper.readValue(
                    diagnosesJson, new TypeReference<List<HospDiseaseDto>>() {
                    }
            );
        }
        for (HospDiseaseDto di : hospDiseaseDtoList) {
            System.out.println("di = " + di);
        }

        List<HospRxMeRequestDto> hospRxMeRequestDtoList = Collections.emptyList();
        if (prescriptionsJson != null && !prescriptionsJson.isBlank()) {
            hospRxMeRequestDtoList = objectMapper.readValue(
                    prescriptionsJson, new TypeReference<List<HospRxMeRequestDto>>() {
                    }
            );
        }
        for (HospRxMeRequestDto rx : hospRxMeRequestDtoList) {
            System.out.println("rxme = " + rx);
        }

        // — 2) 요청 DTO 구성
        HospChartRequestDto dto = new HospChartRequestDto();
        dto.setPtId(ptId);
        dto.setSymptom(symptom);
        dto.setTreatEx(treatEx);
        dto.setHistory(history);
        dto.setMedication(medication);
        dto.setExam(exam);
        dto.setJudge(judge);
        dto.setDx(dx);
        dto.setFollowPlan(followPlan);
        dto.setGuide(guide);
        dto.setComment(comment);
        dto.setHospDiseaseDtoList(hospDiseaseDtoList);
        dto.setHospRxMeRequestDtoList(hospRxMeRequestDtoList);

        System.out.println("dto = " + dto);

        // — 3) 사진 처리 (photos == null 이면 스킵)
        if (photos != null && !photos.isEmpty()) {
            for (MultipartFile mu : photos) {
                // 예: 파일 저장 로직
                // String savedPath = fileService.store(mu);
                System.out.println("photo = " + mu.getOriginalFilename());
            }
        }

        hospExRelService.postChart(hospDiseaseDtoList,
                hospRxMeRequestDtoList ,dto, photos);

        // ... 나머지 비즈니스 로직 ...

        return Map.of("status", "OK");
    }

//    @PostMapping(
//            path = "submitChart",
//            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
//    )
//    public Map<Object, Object> submitChart(
//            @RequestParam Long ptId,
//            @RequestParam String symptom,
//            @RequestParam String treatEx,
//            @RequestParam String history,
//            @RequestParam String medicine,
//            @RequestParam String exam,
//            @RequestParam String judge,
//            @RequestParam String dx,
//            @RequestParam String followPlan,
//            @RequestParam String guide,
//            @RequestParam String comment,
//            @RequestParam String diagnoses,      // JSON 으로 직렬화된 문자열
//            @RequestParam String prescriptions,  // JSON 으로 직렬화된 문자열
//            @RequestPart(value = "photos", required = false) List<MultipartFile> photos
//    ) throws Exception {
//        // 1) JSON 파싱
//        List<HospDiseaseDto> hospDiseaseDtoList = objectMapper.readValue(
//                diagnoses, new TypeReference<List<HospDiseaseDto>>() {
//                }
//        );
//        for (HospDiseaseDto di : hospDiseaseDtoList) {
//            System.out.println("di = " + di);
//        }
//
//        List<HospRxMeRequestDto> hospRxMeRequestDtoList = objectMapper.readValue(
//                prescriptions, new TypeReference<List<HospRxMeRequestDto>>() {
//                }
//        );
//        for (HospRxMeRequestDto rx : hospRxMeRequestDtoList) {
//            System.out.println("rx = " + rx);
//        }
//
//        // 2) 전체 요청 DTO에 세팅
//        HospChartRequestDto dto = new HospChartRequestDto();
//        dto.setPtId(ptId);
//        dto.setSymptom(symptom);
//        dto.setTreatEx(treatEx);
//        dto.setHistory(history);
//        dto.setMedicine(medicine);
//        dto.setExam(exam);
//        dto.setJudge(judge);
//        dto.setDx(dx);
//        dto.setFollowPlan(followPlan);
//        dto.setGuide(guide);
//        dto.setComment(comment);
//        dto.setHospDiseaseDtoList(hospDiseaseDtoList);
//        dto.setHospRxMeRequestDtoList(hospRxMeRequestDtoList);
//
//        System.out.println("dto = " + dto);
//
//        for (MultipartFile mu : photos) {
//            System.out.println("mu = " + mu);
//        }
//
//        return Map.of();
//    }

    @GetMapping("showAlreadyRegisteredReservationDateTime")
    public List<String> showAlreadyRegisteredReservationDateTime(@RequestParam String date) {
        // 예: 2025-07-03
        return hospExRelService.getReservationDateTime(date).stream()
                .map(dto -> dto.getTime().toString().substring(0, 5)) // "HH:mm:ss" → "HH:mm"
                .toList();
    }

    @PostMapping("registerReservationDateTime")
    public ResponseEntity<?> registerReservationDateTime(
            @RequestBody List<HospResTimeDto> requestList) {

        List<HospResTimeDto> failedList = hospExRelService.registerReservationDateTime(requestList);

        if (failedList.isEmpty()) {
            return ResponseEntity.ok("success");
        } else {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(failedList);
        }
    }

    @PostMapping("/cancelReservationTime")
    public ResponseEntity<Void> cancelReservationTime(@RequestBody List<HospResTimeDto> dtoList) {
        if (dtoList == null || dtoList.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        hospExRelService.cancelReservationTimes(dtoList);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/cancelReservation/{id}")
    public ResponseEntity<Void> cancelReservation(@PathVariable int id) {
        hospExRelService.cancelReservationById(id);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/enterReservation")
    public ResponseEntity<Void> enterReservation(@RequestBody HospResDto dto) {
        hospExRelService.enterReservation(dto);
        return ResponseEntity.ok().build();
    }
}
