package com.choongang.univ.internship.isp.student.controller;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.choongang.univ.internship.isp.dto.*;
import com.choongang.univ.internship.isp.student.service.IspStudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.internship.isp.student.service.IspApplicationServiceImpl;
import com.choongang.univ.portal.dto.ExRelationDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RequestMapping("internship/isp/student")
@Controller
public class IspApplicationController {
    @Autowired
    private IspApplicationServiceImpl ispApplicationService;

    // //////////////////////////////// 페이지 /////////////////////////////////////

    // 실습 현황 페이지
    @RequestMapping("myInternshipStatus")
    public String myInternshipStatus(HttpSession session, Model model){
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/internship/isp/student/myInternshipStatus";  // 세션에 로그인 정보 없음
        }

        // 내 신청
        List<Map<String, Object>> myApplyListInfo = ispApplicationService.getMyApplyListInfo(studentDto.getId());
        model.addAttribute("myApplyListInfo", myApplyListInfo);

        // 만족도 평가 했는지?
//        int count = ispStudentService.getInternshipEvaluationCount(studentDto.getId(), myApplyListInfo.get(''));

        return "/internship/isp/student/myInternshipStatus";
    }

    // 작성한 신청서 확인 페이지
    @RequestMapping("detailStudentApplicationInfo")
    public String detailStudentApplicationInfo(
        HttpSession session,
        Model model,
        @RequestParam("studentApplicationId") int studentApplicationId){
        
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if (studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/internship/isp/student/internshipApplication";  // 세션에 로그인 정보 없음
        }
        
        model.addAttribute("studentDto", studentDto);

        String major = ispApplicationService.getStudentMajor(studentDto.getId());
        model.addAttribute("major", major);

        List<Map<String, Object>> studentApplicationData = ispApplicationService.getStudentApplicationInfoAllData(studentApplicationId);
        model.addAttribute("studentApplicationData", studentApplicationData);

        System.out.println("studentApplicationData = " + studentApplicationData);
        
        return "/internship/isp/student/detailStudentApplicationInfo";
    }


    // 신청서 수정 페이지
    @RequestMapping("updateApplication")
    public String updateApplication(
        HttpSession session,
        Model model,
        @RequestParam("id") int studentApplicationId){
        
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if (studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/internship/isp/student/internshipApplication";  // 세션에 로그인 정보 없음
        }
        
        model.addAttribute("studentDto", studentDto);

        String major = ispApplicationService.getStudentMajor(studentDto.getId());
        model.addAttribute("major", major);

        List<Map<String, Object>> studentApplicationData = ispApplicationService.getStudentApplicationInfoAllData(studentApplicationId);
        model.addAttribute("studentApplicationData", studentApplicationData);

        model.addAttribute("studentApplicationId", studentApplicationId);
        

        return "/internship/isp/student/updateApplication";
    }








    // //////////////////////////////// 프로세스 /////////////////////////////////////

    // 신청서 저장 프로세스
    @RequestMapping("createApplicationProcess")
    public String createApplicationProcess(
        HttpSession session,
        Model model,
        @ModelAttribute IspApplicationFormWrapper formWrapper
    ){

        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if (studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/internship/isp/student/registerApplication";  // 세션에 로그인 정보 없음
        }
        
        model.addAttribute("studentDto", studentDto);

        // 리스트가 null일 경우 빈 리스트로 초기화
        List<IspCertificationDto> certList = Optional.ofNullable(formWrapper.getIspCertificationDtos()).orElse(Collections.emptyList());
        List<IspLanguageDto> langList = Optional.ofNullable(formWrapper.getIspLanguageDtos()).orElse(Collections.emptyList());

        // 필터링
        List<IspCertificationDto> filteredCerts = certList.stream()
            .filter(dto ->
                dto.getCertificateName() != null && !dto.getCertificateName().isBlank() &&
                dto.getCertiPassDate() != null &&
                dto.getOrganizationName() != null && !dto.getOrganizationName().isBlank()
            )
            .collect(Collectors.toList());

        List<IspLanguageDto> filteredLangs = langList.stream()
            .filter(dto ->
                dto.getLanguageName() != null && !dto.getLanguageName().isBlank() &&
                dto.getExamName() != null && !dto.getExamName().isBlank() &&
                dto.getLangPassDate() != null &&
                dto.getScore() != null && !dto.getScore().isBlank()
            )
            .collect(Collectors.toList());

        ispApplicationService.createApplicationAllData(
            formWrapper.getIspStudentApplicationDto(), 
            filteredCerts,
            filteredLangs);

        // ispApplicationService.createApplicationAllData(
        //     formWrapper.getIspStudentApplicationDto(), 
        //     formWrapper.getIspCertificationDtos(),
        //     formWrapper.getIspLanguageDtos());

        return "redirect:/internship/isp/student/applicationManagement";
    }

    // 신청서 수정 프로세스
    @RequestMapping("updateStudentApplicationProcess")
    public String updateStudentApplicationProcess(
        HttpSession session,
        Model model,
        @ModelAttribute IspApplicationFormWrapper formWrapper){

        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/internship/isp/student/internshipApplication";
        }

        int studentApplicationId = formWrapper.getIspStudentApplicationDto().getId();
        
        // 어학 필터링 (null-safe)
        List<IspLanguageDto> filteredLanguageList = Optional.ofNullable(formWrapper.getIspLanguageDtos())
            .orElse(Collections.emptyList())
            .stream()
            .filter(dto ->
                dto.getLanguageName() != null && !dto.getLanguageName().isBlank() &&
                dto.getExamName() != null && !dto.getExamName().isBlank() &&
                dto.getLangPassDate() != null &&
                dto.getScore() != null && !dto.getScore().isBlank()
            )
            .toList();

        // 자격증 필터링 (null-safe)
        List<IspCertificationDto> filteredCertList = Optional.ofNullable(formWrapper.getIspCertificationDtos())
            .orElse(Collections.emptyList())
            .stream()
            .filter(dto ->
                dto.getCertificateName() != null && !dto.getCertificateName().isBlank() &&
                dto.getCertiPassDate() != null &&
                dto.getOrganizationName() != null && !dto.getOrganizationName().isBlank()
            )
            .toList();

        // 저장
        ispApplicationService.updateStudentApplicationAllData(
            studentApplicationId,
            formWrapper.getIspStudentApplicationDto(),
            filteredCertList,
            filteredLanguageList
        );

        System.out.println("🔍 전달된 id: " + studentApplicationId);
        System.out.println("🔍 전달된 title: " + formWrapper.getIspStudentApplicationDto().getTitle());
        System.out.println("🔍 전달된 info.id: " + formWrapper.getIspStudentApplicationDto().getId());

        return "redirect:/internship/isp/student/applicationManagement";
    }
    

}
