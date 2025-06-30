package com.choongang.univ.hospital.std.controller;

import com.choongang.univ.hospital.dto.HospPtWithStudentDto;
import com.choongang.univ.hospital.dto.HospResDetailDto;
import com.choongang.univ.hospital.dto.HospResRequestDto;
import com.choongang.univ.hospital.std.service.HospStdService;
import com.choongang.univ.portal.dto.StudentDto;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/hosp/std")
public class HospStdRestController {

    private final HospStdService hospStdService;

    private static final String SESSION_ATTR = "studentLoginInfo";

    @GetMapping("/reservationList")
    public List<HospResDetailDto> reservationList() {
        return hospStdService.getReservationListForStudent();
    }

    @GetMapping("/loginInfo")
    public ResponseEntity<StudentDto> loginInfo(HttpSession session) {
        StudentDto login = (StudentDto) session.getAttribute(SESSION_ATTR);
        if (login == null) {
            // 로그인 정보가 없으면 401
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        // 로그인 정보가 있으면 200 + 본인 정보
        return ResponseEntity.ok(login);
    }

    @GetMapping("/reservationCheck")
    public List<HospResDetailDto> reservationCheck(
            HttpSession session
    ) {
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        return hospStdService.getStudentReservation(studentDto.getId());
    }

    @RequestMapping("/cancelReservation")
    public Map<String, Object> cancelReservation(
            @RequestParam("id") int id
    ) {
        hospStdService.removeStudentReservation(id);
        return Map.of("result", "success");
    }

    @GetMapping("/studentChart")
    public List<HospPtWithStudentDto> studentChart(
            HttpSession session
    ) {
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        if (studentDto == null) {
            return List.of();
        }
//        return hospStdService.getStudentChart(studentDto.getId());
        return hospStdService.getStudentChart(studentDto.getId());
    }

    @PostMapping("/reserve")
    public Map<String , Object> reserve(
            HttpSession session,
            @RequestBody HospResRequestDto hospResRequestDto
    ) {
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        hospResRequestDto.setStdId(studentDto.getId());

        hospStdService.reservationStudent(hospResRequestDto);

        return Map.of("result", "success");
    }
}
