package com.choongang.univ.hospital.std.controller;

import com.choongang.univ.hospital.dto.HospResDetailDto;
import com.choongang.univ.hospital.std.service.HospStdService;
import com.choongang.univ.portal.dto.StudentDto;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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

        return hospStdService.getStudentReservation(2);
    }

    @RequestMapping("/cancelReservation")
    public Map<String, Object> cancelReservation(
            @RequestParam("id") int id
    ) {
        hospStdService.removeStudentReservation(id);
        return Map.of("result", "success");
    }
}
