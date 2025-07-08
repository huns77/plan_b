package com.choongang.univ.portal.auth.controller;

import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.portal.auth.mapper.MemberAuthSqlMapper;
import com.choongang.univ.portal.auth.service.*;

import com.choongang.univ.portal.dto.*;

import jakarta.servlet.http.HttpSession;

import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;

import org.springframework.http.*;

import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;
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
    private final MemberAuthSqlMapper memberAuthSqlMapper;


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

            System.out.println("getCenter: " + exRelationDto.getCenter());

            if (exRelationDto.getCenter().equals("lifeEduStudent")) {
                LeStudentDto leStudentDto = memberAuthService.leStudentInfoWithExRelLogin(exRelationDto);
                if (leStudentDto != null) {
                    session.setAttribute("leStudentLoginInfo", leStudentDto);
                }
            } else if (exRelationDto.getCenter().equals("lifeEduInstructor")) {
                LeLecturerDto leLecturerDto = memberAuthService.leLecturerInfoWithExRelLogin(exRelationDto);
                if (leLecturerDto != null) {
                    session.setAttribute("leLecturerLoginInfo", leLecturerDto);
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

//    @RequestMapping("studentSessionCheck")
//    public Map<String, Object> studentSessionCheck(
//            HttpSession session
//    ) {
//        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
//
//        if (studentDto != null) {
//            return Map.of("login", true, "studentDto", studentDto);
//        } else {
//            return Map.of("login", false);
//        }
//    }


    // 기존: @RequestMapping("studentSessionCheck")
    @GetMapping("studentSessionCheck")
    public Map<String,Object> studentSessionCheck(HttpSession session) {
        StudentDto std = (StudentDto) session.getAttribute("studentLoginInfo");
        if (std != null) {
            boolean hasKakao = std.getKakaoId() != null;  // ★ 추가
            return Map.of(
                    "login",     true,
                    "studentDto", std,
                    "hasKakao",  hasKakao              // ★ 추가
            );
        }
        return Map.of("login", false);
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
//
//    @Value("${kakao.client.id}")
//    private String clientId;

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
//    @GetMapping("/kakao/studentKakaoLogin")
//    public ResponseEntity<?> kakaoLoginCallback(@RequestParam("code") String code,
//                                                HttpSession session) {
//        // 인가코드 응답 후 처리
//        try {
//            StudentDto studentDto = memberKakaoAuthService.loginWithKakao(code);
//
//            // 세션 저장
//            session.setAttribute("studentLoginInfo", studentDto);
//            session.setAttribute("kakaoLogin", true);
//
//            // ✅ 최종 페이지로 리다이렉트
////            URI redirectUri = URI.create("/portal/mainPage");
//            URI redirectUri = URI.create("/");
//            return ResponseEntity.status(HttpStatus.FOUND)
//                    .location(redirectUri)
//                    .build();
//
//        } catch (IllegalArgumentException e) {
//            log.warn("카카오 로그인 실패: {}", e.getMessage());
//            URI failRedirect = URI.create("/portal/studentLoginPage"); // 실패 시 이동할 페이지
//            return ResponseEntity.status(HttpStatus.FOUND).location(failRedirect).build();
//
//        } catch (Exception e) {
//            log.error("카카오 로그인 처리 중 서버 오류", e);
//            URI errorRedirect = URI.create("/portal/studentLoginPage"); // 서버 오류 시 이동할 페이지
//            return ResponseEntity.status(HttpStatus.FOUND).location(errorRedirect).build();
//        }
//    }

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

//            String redirectLink = "http://localhost:8080/portal/mainPage";
            String redirectLink = "http://localhost:8080/";

            return ResponseEntity.status(HttpStatus.FOUND)
                    .location(URI.create(redirectLink))
                    .build();
//            return ResponseEntity.ok(Map.of(
//                    "kakao", false,
//                    "redirectUrl", "/portal/mainPage"
//            ));
        }
    }
//
//    @Value("${kakao.redirect.login-uri}")
//    private String redirectLoginUri;
//
//    @Value("${kakao.redirect.connect-uri}")
//    private String redirectConnectUri;
//
//    /** mode 에 따라 login or connect URI 를 골라 OAuth URL 생성 */
//    private String kakaoAuthUrlFor(String mode) {
//        String redirectUri = "login".equals(mode)
//                ? redirectConnectUri
//                : redirectLoginUri;
//        // URL 인코딩
//        String encodedRedirect = URLEncoder.encode(redirectUri, StandardCharsets.UTF_8);
//        return "https://kauth.kakao.com/oauth/authorize"
//                + "?client_id="    + clientId
//                + "&redirect_uri=" + encodedRedirect
//                + "&response_type=code";
//    }
//
//    // 로그인용 리다이렉트
//    @GetMapping("kakao/login")
//    public ResponseEntity<Void> redirectKakaoLogin() {
//        // 기존 /v2/oauth/authorize?client_id=…&redirect_uri=/api/portal/auth/kakao/login/callback
//        URI kakaoAuthUri = URI.create(kakaoAuthUrlFor("login"));
//        return ResponseEntity.status(HttpStatus.FOUND)
//                .location(kakaoAuthUri)
//                .build();
//    }
//    // 연결용 리다이렉트 (상단바에서 사용)
//    @GetMapping("kakao/connect")
//    public ResponseEntity<Void> redirectKakaoConnect() {
//        URI kakaoAuthUri = URI.create(kakaoAuthUrlFor("connect"));
//        return ResponseEntity.status(HttpStatus.FOUND)
//                .location(kakaoAuthUri)
//                .build();
//    }
//
//
//    // ② 카카오 로그인 콜백: kakao_id 로 매칭된 학생이면 세션 생성
//    @GetMapping("kakao/login/callback")
//    public ResponseEntity<Void> kakaoLoginCallback(@RequestParam String code,
//                                                   HttpSession session)
//            throws IOException, InterruptedException {
//        StudentDto std = memberKakaoAuthService.loginWithKakao(code);
//        if (std == null) {
//            // 연결된 계정이 없으면 로그인 페이지로
//            return ResponseEntity.status(HttpStatus.FOUND)
//                    .location(URI.create("/portal/studentLoginPage?error=no_account"))
//                    .build();
//        }
//        session.setAttribute("studentLoginInfo", std);
//        return ResponseEntity.status(HttpStatus.FOUND)
//                .location(URI.create("/"))
//                .build();
//    }
//
//    // ③ 카카오 연결 콜백: 세션 학생에 kakao_id 저장
//    @GetMapping("kakao/connect/callback")
//    public ResponseEntity<Void> kakaoConnectCallback(@RequestParam String code,
//                                                     HttpSession session)
//            throws IOException, InterruptedException, IOException {
//        StudentDto std = (StudentDto) session.getAttribute("studentLoginInfo");
//        if (std == null) {
//            return ResponseEntity.status(HttpStatus.FOUND)
//                    .location(URI.create("/portal/studentLoginPage"))
//                    .build();
//        }
//        memberKakaoAuthService.connectKakao(std.getId(), code);
//        // 세션 DTO 갱신
//        std.setKakaoId(memberAuthSqlMapper.findKakaoIdByStudentNo(std.getStudentNo()));
//        session.setAttribute("studentLoginInfo", std);
//        return ResponseEntity.status(HttpStatus.FOUND)
//                .location(URI.create("/"))
//                .build();
//    }



    // 기존 로그인용 프로퍼티
    @Value("${kakao.client.id}")
    private String clientId;

    @Value("${kakao.redirect.login-uri}")
    private String redirectLoginUri;

    // 신규: 연결용 콜백 URI
    @Value("${kakao.redirect.connect-uri}")
    private String redirectConnectUri;


    /** ─── 1) “카카오 연결” 을 위한 인가 코드 요청 ─── */
    @GetMapping("/kakao/connect")
    public ResponseEntity<Void> redirectKakaoConnect() {
        log.info("redirectKakaoConnect");
        String kakaoAuthUrl = "https://kauth.kakao.com/oauth/authorize"
                + "?response_type=code"
                + "&client_id="    + clientId
                + "&redirect_uri=" + URLEncoder.encode(redirectConnectUri, StandardCharsets.UTF_8);
        return ResponseEntity.status(HttpStatus.FOUND)
                .header(HttpHeaders.LOCATION, kakaoAuthUrl)
                .build();
    }

    /** ─── 2) “카카오 연결” 콜백: 세션 학생에게 kakao_id 저장 ─── */
    @GetMapping("/kakao/connect/callback")
    public ResponseEntity<Void> kakaoConnectCallback(@RequestParam("code") String code,
                                                     HttpSession session)
            throws IOException, InterruptedException {
        log.info("kakaoConnectCallback");
        log.info("code: {}", code);
        StudentDto std = (StudentDto) session.getAttribute("studentLoginInfo");
        if (std == null) {
            // 세션이 없으면, 일반 로그인 페이지로
            return ResponseEntity.status(HttpStatus.FOUND)
                    .location(URI.create("/portal/studentLoginPage"))
                    .build();
        }
        // 토큰→userinfo→kakaoId 추출 후 DB 저장
        memberKakaoAuthService.connectKakao(std.getId(), code);

        // 세션 DTO 갱신
        String newKakao = memberAuthSqlMapper
                .findKakaoIdByStudentNo(std.getStudentNo());
        std.setKakaoId(newKakao);
        session.setAttribute("studentLoginInfo", std);

        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create("/"))
                .build();
    }

    /** ─── 기존 로그인용 인가 코드 요청 ─── */
    @GetMapping("/kakao/login")
    public ResponseEntity<Void> redirectKakaoLogin() {
        String kakaoAuthUrl = "https://kauth.kakao.com/oauth/authorize"
                + "?response_type=code"
                + "&client_id="    + clientId
                + "&redirect_uri=" + URLEncoder.encode(redirectLoginUri, StandardCharsets.UTF_8);
        return ResponseEntity.status(HttpStatus.FOUND)
                .header(HttpHeaders.LOCATION, kakaoAuthUrl)
                .build();
    }

    /** ─── 기존 로그인 콜백: kakao_id 로 회원 조회 ─── */
    @GetMapping("/kakao/login/callback")
    public ResponseEntity<Void> kakaoLoginCallback(@RequestParam("code") String code,
                                                   HttpSession session)
            throws IOException, InterruptedException {
        StudentDto std = memberKakaoAuthService.loginWithKakao(code);
        if (std == null) {
            // 연결된 계정이 없으면 에러 페이지
            return ResponseEntity.status(HttpStatus.FOUND)
                    .location(URI.create("/portal/studentLoginPage?error=no_account"))
                    .build();
        }
        session.setAttribute("studentLoginInfo", std);
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create("/"))
                .build();
    }

    @Value("${kakao.logout-redirect-uri}")
    private String kakaoLogoutRedirectUri;

    /** 2.2) 카카오 로그아웃 페이지로 리다이렉트 */
    @GetMapping("/kakao/logout")
    public ResponseEntity<Void> studentKakaoLogout(HttpSession session) throws UnsupportedEncodingException {
        // 1) 서비스 세션 무효화
        session.invalidate();

        // 2) 카카오 로그아웃 화면으로 이동
        //    사용자가 “서비스 연결만 해제” vs “카카오 전체 로그아웃” 선택 가능
        String kakaoLogoutUrl = UriComponentsBuilder
                .fromHttpUrl("https://kauth.kakao.com/oauth/logout")
                .queryParam("client_id", clientId)
                .queryParam("logout_redirect_uri", URLEncoder.encode(kakaoLogoutRedirectUri, "UTF-8"))
                .build()
                .toUriString();

        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(kakaoLogoutUrl))
                .build();
    }

    /** 일반 서비스 로그아웃: 세션 무효화 */
    @PostMapping("/logout")
    public ResponseEntity<Void> serviceLogout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.ok().build();
    }

}
