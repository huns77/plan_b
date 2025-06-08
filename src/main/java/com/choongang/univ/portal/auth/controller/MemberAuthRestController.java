package com.choongang.univ.portal.auth.controller;

import com.choongang.univ.portal.auth.service.*;

import com.choongang.univ.portal.dto.*;

import jakarta.servlet.http.HttpSession;

import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;

import org.springframework.http.*;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Value;

import java.net.URI;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("api/portal/auth")
@RequiredArgsConstructor
public class MemberAuthRestController {

    private final MemberAuthService memberAuthService;
    private final MemberRegisterService memberRegisterService;
    private final MemberKakaoAuthService memberKakaoAuthService;

    @RequestMapping("exRelationLoginProcess")
    public Map<String, Object> exRelationLoginProcess(
            @RequestBody ExRelationDto exRelationDtoRequest,
            HttpSession session
    ) {
        ExRelationDto exRelationDto = memberAuthService.loginExRelation(exRelationDtoRequest);

        if (exRelationDto == null) {
            return Map.of("result", false);
        } else {
            session.setAttribute("exRelationLoginInfo", exRelationDto);
            return Map.of("result", exRelationDto);
        }
    }

    @GetMapping("adminIdDuplicateCheck")
    public Map<String, Object> adminIdDuplicateCheck(
            @ModelAttribute AdminDto adminDtoRequest
    ) {
        AdminDto adminDto = memberRegisterService.validateAdminIdDuplicate(adminDtoRequest);

        if (adminDto == null) {
            return Map.of("result", true);
        } else {
            return Map.of("result", false);
        }
    }

    @RequestMapping("adminRegisterProcess")
    public Map<String, Object> adminRegisterProcess(
            @ModelAttribute("adminRegRequest") AdminDto adminDtoRequest
    ) {
        memberRegisterService.registerAdmin(adminDtoRequest);
        adminDtoRequest.setIdPhotoFile(null);

        return Map.of("result", adminDtoRequest);
    }

    @RequestMapping("adminLoginProcess")
    public Map<String, Object> adminLoginProcess(
            @RequestBody AdminDto adminDtoRequest,
            HttpSession session
    ) {
        log.info(String.valueOf(adminDtoRequest));

        AdminDto adminDto = memberAuthService.loginAdmin(adminDtoRequest);

        if (adminDto == null) {
            return Map.of("result", false);
        } else {
            session.setAttribute("adminLoginInfo", adminDto);
            return Map.of("result", adminDto);
        }
    }

    @GetMapping("stdIdDuplicateCheck")
    public Map<String, Object> stdIdDuplicateCheck(
            @ModelAttribute StudentDto stdDtoRequest
    ) {
        StudentDto stdDto = memberRegisterService.validateStdIdDuplicate(stdDtoRequest);

        if (stdDto == null) {
            return Map.of("result", true);
        } else {
            return Map.of("result", false);
        }
    }


    @RequestMapping("studentLoginProcess")
    public Map<String, Object> studentLoginProcess(
            @RequestBody StudentDto studentDtoRequest,
            HttpSession session
    ) {
        log.info("studentLoginProcess");
        log.info(String.valueOf(studentDtoRequest));
        StudentDto studentDto = memberAuthService.loginStdDto(studentDtoRequest);
        log.info(String.valueOf(studentDto));

        if (studentDto == null) {
            return Map.of("result", false);
        } else {
            session.setAttribute("studentLoginInfo", studentDto);
            Object object = session.getAttribute("studentLoginInfo");
            return Map.of("result", studentDto);
        }
    }

    @RequestMapping("studentSessionCheck")
    public Map<String, Object> studentSessionCheck(
            HttpSession session
    ) {
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        if (studentDto != null) {
            return Map.of("login", true, "user", studentDto);
        } else {
            return Map.of("login", false);
        }

    }

    @PostMapping("stdRegisterProcess")
    public Map<String, Object> stdRegisterProcess(
            @ModelAttribute StudentDto studentDtoRequest
    ) {
        log.info(String.valueOf(studentDtoRequest));
        memberRegisterService.registerStd(studentDtoRequest);
        studentDtoRequest.setIdPhotoFile(null);

        log.info(String.valueOf(studentDtoRequest));

//        return Map.of();
        return Map.of("result", studentDtoRequest);
    }

    @PostMapping("studentLogout")
    public Map<String, Object> studentLogout(HttpSession session) {
        session.invalidate(); // 세션 삭제
        return Map.of("result", true);
    }

    @GetMapping("departmentList")
    public Map<String, Object> departmentList() {
        return Map.of("departmentList", memberRegisterService.getDepartmentList());
    }

    @GetMapping("profIdDuplicateCheck")
    public Map<String, Object> profIdDuplicateCheck(
            @ModelAttribute ProfessorDto profDtoRequest
    ) {
        ProfessorDto profDto = memberRegisterService.validateProfIdDuplicate(profDtoRequest);

        if (profDto == null) {
            return Map.of("result", true);
        } else {
            return Map.of("result", false);
        }
    }

    @PostMapping("profRegisterProcess")
    public Map<String, Object> profRegisterProcess(
            @ModelAttribute("profRegRequest") ProfessorDto profDtoRequest
    ) {

        memberRegisterService.registerProf(profDtoRequest);
        profDtoRequest.setIdPhotoFile(null);
//
        return Map.of("result", profDtoRequest);
    }



    @Value("${kakao.client.id}")
    private String clientId;

    @Value("${kakao.redirect.uri}")
    private String redirectUri;

    /**
     * 1. 클라이언트를 카카오 로그인 페이지로 리디렉트
     */
    @GetMapping("/kakao/redirect")
    public ResponseEntity<Void> redirectToKakao() {
        String kakaoAuthUrl = "https://kauth.kakao.com/oauth/authorize?response_type=code"
                + "&client_id=" + clientId
                + "&redirect_uri=" + redirectUri;
        return ResponseEntity.status(HttpStatus.FOUND)
                .header(HttpHeaders.LOCATION, kakaoAuthUrl)
                .build();
    }

    /**
     * 2. 카카오 로그인 콜백 URL (리디렉트 URI와 일치해야 함)
     * 3. 로그인에 성공하면 세션에 학생 정보 저장
     */
    @GetMapping("/kakao/studentKakaoLogin")
    public ResponseEntity<?> kakaoLoginCallback(@RequestParam("code") String code,
                                                HttpSession session) {
        try {
            StudentDto studentDto = memberKakaoAuthService.loginWithKakao(code);

            // 세션 저장
            session.setAttribute("studentLoginInfo", studentDto);

            // ✅ 최종 페이지로 리다이렉트
            URI redirectUri = URI.create("/portal/mainPage");
            return ResponseEntity.status(HttpStatus.FOUND)
                    .location(redirectUri)
                    .build();

        } catch (IllegalArgumentException e) {
            log.warn("카카오 로그인 실패: {}", e.getMessage());
            URI failRedirect = URI.create("/portal/studentLoginPage"); // 실패 시 이동할 페이지
            return ResponseEntity.status(HttpStatus.FOUND).location(failRedirect).build();

        } catch (Exception e) {
            log.error("카카오 로그인 처리 중 서버 오류", e);
            URI errorRedirect = URI.create("/portal/studentLoginPage"); // 서버 오류 시 이동할 페이지
            return ResponseEntity.status(HttpStatus.FOUND).location(errorRedirect).build();
        }
    }

}
