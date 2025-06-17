package com.choongang.univ.portal.auth.controller;

import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.portal.auth.service.*;

import com.choongang.univ.portal.dto.*;

import jakarta.servlet.http.HttpSession;

import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;

import org.springframework.http.*;

import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Value;

import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("api/portal/auth")
@RequiredArgsConstructor
public class MemberAuthRestController {

    private final MemberAuthService memberAuthService;
    private final MemberRegisterService memberRegisterService;
    private final MemberKakaoAuthService memberKakaoAuthService;


    // 외부 관계자
    @RequestMapping("exRelationLoginProcess")
    public Map<String, Object> exRelationLoginProcess(
            @RequestBody ExRelationDto exRelationDtoRequest,
            HttpSession session
    ) {
        ExRelationDto exRelationDto = memberAuthService.loginExRelation(exRelationDtoRequest);
        // 로그인 실패 시 null 반환
        if (exRelationDto == null) {
            return Map.of("result", false);
        } else {
            session.setAttribute("exRelationLoginInfo", exRelationDto);
            System.out.println("exRelationDto = " + exRelationDto);

            if (exRelationDto.getCenter().equals("lifeEduStudent")) {
                LeStudentDto leStudentDto = memberAuthService.leStudentInfoWithExRelLogin(exRelationDto);
                if (leStudentDto != null) {
                    System.out.println("leStudentDto = " + leStudentDto);
                    session.setAttribute("leStudentDto", leStudentDto);
                }
            } else if (exRelationDto.getCenter().equals("lifeEduInstructor")) {
                LeLecturerDto leLecturerDto = memberAuthService.leLecturerInfoWithExRelLogin(exRelationDto);
                if (leLecturerDto != null) {
                    System.out.println("leLecturerDto = " + leLecturerDto);
                    session.setAttribute("leLecturerDto", leLecturerDto);
                }
            }

            return Map.of("result", exRelationDto);
        }
    }


    @RequestMapping("exRelationSessionCheck")
    public Map<String, Object> exRelationSessionCheck(
            HttpSession session
    ) {
        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");

        if (exRelationDto != null) {
            return Map.of("login", true, "exRelationLoginInfo", exRelationDto);
        } else {
            return Map.of("login", false);
        }
    }

    @RequestMapping("exRelationLogout")
    public Map<String, Object> exRelationLogout(
            HttpSession session
    ) {
        session.invalidate();

        return Map.of("result", "success");
    }

    /// ////////////////////////////

    // 관리자 로그인
    @GetMapping("adminIdDuplicateCheck")
    public Map<String, Object> adminIdDuplicateCheck(
            @ModelAttribute AdministrationDto administrationDtoRequest
    ) {
        AdministrationDto administrationDto = memberRegisterService.validateAdminIdDuplicate(administrationDtoRequest);

        if (administrationDto == null) {
            return Map.of("result", true);
        } else {
            return Map.of("result", false);
        }
    }

    @RequestMapping("adminRegisterProcess")
    public Map<String, Object> adminRegisterProcess(
            @ModelAttribute("adminRegRequest") AdministrationDto administrationDtoRequest
    ) {
        memberRegisterService.registerAdmin(administrationDtoRequest);
        administrationDtoRequest.setIdPhotoFile(null);

        return Map.of("result", administrationDtoRequest);
    }

    @RequestMapping("adminLoginProcess")
    public Map<String, Object> adminLoginProcess(
            @RequestBody AdministrationDto administrationDtoRequest,
            HttpSession session
    ) {
        AdministrationDto administrationDto = memberAuthService.loginAdmin(administrationDtoRequest);

        if (administrationDto == null) {
            return Map.of("result", false);
        } else {
            session.setAttribute("adminLoginInfo", administrationDto);
            return Map.of("result", administrationDto);
        }
    }

    @RequestMapping("adminSessionCheck")
    public Map<String, Object> adminSessionCheck(
            HttpSession session
    ) {
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");

        if (administrationDto != null) {
            return Map.of("login", true, "adminLoginInfo", administrationDto);
        } else {
            return Map.of("login", false);
        }
    }

    @PostMapping("adminLogout")
    public Map<String, Object> adminLogout(
            HttpSession session
    ) {
        session.invalidate();

        return Map.of("result", "success");
    }

    /// ////////////////////////////

    // 소속 학과
    @GetMapping("departmentList")
    public Map<String, Object> departmentList() {
        return Map.of("departmentList", memberRegisterService.getDepartmentList());
    }
    /// ////////////////////////////


    // 교수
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

        return Map.of("result", profDtoRequest);
    }

    @RequestMapping("profLoginProcess")
    public Map<String, Object> profLoginProcess(
            @RequestBody ProfessorDto professorDtoRequest,
            HttpSession session
    ) {
        ProfessorDto professorDto = memberAuthService.loginProf(professorDtoRequest);

        if (professorDto == null) {
            return Map.of("result", false);
        } else {
            session.setAttribute("profLoginInfo", professorDto);
            return Map.of("result", professorDto);
        }
    }

    @RequestMapping("profSessionCheck")
    public Map<String, Object> profSessionCheck(
            HttpSession session
    ) {
        ProfessorDto professorDto = (ProfessorDto) session.getAttribute("profLoginInfo");

        if (professorDto != null) {
            return Map.of("login", true, "profLoginInfo", professorDto);
        } else {
            return Map.of("login", false);
        }
    }

    @GetMapping("professorLogout")
    public Map<String, Object> professorLogout(
            HttpSession session
    ) {
        session.invalidate();

        return Map.of("result", "success");
    }
    /// ////////////////////////////



    // 학생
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
        StudentDto studentDto = memberAuthService.loginStdDto(studentDtoRequest);


        if (studentDto == null) {
            return Map.of("result", false);
        } else {

            BfRegisterDisabilityStudentDto bfRegisterDisabilityStudentDto = memberAuthService.bfStdInfoWithStdLogin(studentDto);

            if (bfRegisterDisabilityStudentDto != null) {
                session.setAttribute("bfRegisterDisabilityStudentDto", bfRegisterDisabilityStudentDto);
            } else {
                session.setAttribute("bfRegisterDisabilityStudentDto", null);
            }


            session.setAttribute("studentLoginInfo", studentDto);
            session.setAttribute("kakaoLogin", false);

            return Map.of("result", studentDto);
        }
    }

    @RequestMapping("studentSessionCheck")
    public Map<String, Object> studentSessionCheck(
            HttpSession session
    ) {
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        if (studentDto != null) {
            return Map.of("login", true, "studentDto", studentDto);
        } else {
            return Map.of("login", false);
        }
    }

    @PostMapping("stdRegisterProcess")
    public Map<String, Object> stdRegisterProcess(
            @ModelAttribute StudentDto studentDtoRequest
    ) {
        memberRegisterService.registerStd(studentDtoRequest);
        studentDtoRequest.setIdPhotoFile(null);

        return Map.of("result", studentDtoRequest);
    }


    // 학생 카카오 로그인/로그아웃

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

        // 인가코드 요청 및 리다이렉트(kakao/studentKakaoLogin)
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
        // 인가코드 응답 후 처리
        try {
            StudentDto studentDto = memberKakaoAuthService.loginWithKakao(code);

            // 세션 저장
            session.setAttribute("studentLoginInfo", studentDto);
            session.setAttribute("kakaoLogin", true);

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

    @RequestMapping("studentLogout")
    public ResponseEntity<?> studentLogout(HttpSession session) throws UnsupportedEncodingException {
        Boolean kakaoLogin = (Boolean) session.getAttribute("kakaoLogin");
        if (kakaoLogin) {
            // 카카오 로그인 사용자: 안내페이지로 이동
            String kakaoLogoutUrl = "https://kauth.kakao.com/oauth/logout?client_id=" + clientId
                    + "&logout_redirect_uri=" + URLEncoder.encode("http://localhost:8080/portal/kakao/studentKakaoLogout", StandardCharsets.UTF_8);

            return ResponseEntity.status(HttpStatus.FOUND)
                    .location(URI.create(kakaoLogoutUrl))
                    .build();
        } else {
            // 일반 로그인: 바로 세션 무효화
            session.invalidate();

            String redirectLink = "http://localhost:8080/portal/mainPage";

            return ResponseEntity.status(HttpStatus.FOUND)
                    .location(URI.create(redirectLink))
                    .build();
//            return ResponseEntity.ok(Map.of(
//                    "kakao", false,
//                    "redirectUrl", "/portal/mainPage"
//            ));
        }
    }


}
