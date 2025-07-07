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




}
