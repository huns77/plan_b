package com.choongang.univ.internship.isp.exrelation.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.io.Resource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
import com.choongang.univ.internship.isp.exrelation.service.ExRelationServiceImpl;
import com.choongang.univ.internship.isp.exrelation.service.InternshipServiceImpl;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.GetMapping;


@RequestMapping("internship/isp/exrelation")
@Controller
public class ExRelationController {
    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;


    @Autowired
    private ExRelationServiceImpl exRelationService;
    @Autowired
    private InternshipServiceImpl internshipService;

    // ////////////// 페이지 이동 ///////////////////
    @RequestMapping("internshipRegister")
    public String internshipRegister(HttpSession session, Model model){

        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");

        if (exRelationDto == null) {
            return "portal/auth/login/exRelationLoginPage";  // 세션에 로그인 정보 없음
        }

        InternshipExRelationDto internshipExRelationDto = exRelationService.getMyExRelationInfo(exRelationDto.getId());
        model.addAttribute("exRelationInfo", internshipExRelationDto);
        model.addAttribute("exRelationLoginInfo", exRelationDto);

        List<String> departmentNameList = internshipService.departmentNameList();
        model.addAttribute("departmentNameList", departmentNameList);

        return "internship/isp/exrelation/internshipRegister";
    }

    // 업체 정보 등록 페이지
    @RequestMapping("registerInfoPage")
    public String registerInfoPage(HttpSession session, Model model){
        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");

        if (exRelationDto == null) {
            return "portal/auth/login/exRelationLoginPage";  // 세션에 로그인 정보 없음
        }

        InternshipExRelationDto internshipExRelationDto = exRelationService.getMyExRelationInfo(exRelationDto.getId());
        model.addAttribute("exRelationInfo", internshipExRelationDto);
        model.addAttribute("exRelationLoginInfo", exRelationDto);

        if (internshipExRelationDto == null) {
            return "internship/isp/exrelation/registerInfoPage";  // 정보가 아직 등록되지 않은 경우
        } else {
            return "redirect:/internship/isp/exrelation/myInfoPage?id=" + exRelationDto.getId();
        }
    }

    @RequestMapping("myInfoPage")
    public String myInfoPage(HttpSession session, Model model){
        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");

        if (exRelationDto == null) {
            return "portal/auth/login/exRelationLoginPage";  // 세션에 로그인 정보 없음
        }

        InternshipExRelationDto internshipExRelationDto = exRelationService.getMyExRelationInfo(exRelationDto.getId());
        model.addAttribute("internshipExRelationDto", internshipExRelationDto);
        model.addAttribute("exRelationLoginInfo", exRelationDto);

        return "internship/isp/exrelation/myInfoPage";
    }


    // 실습모집현황 페이지
    @RequestMapping("internshipManagement")
    public String internshipManagement(HttpSession session, Model model){

        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");

        if (exRelationDto == null) {
            return "portal/auth/login/exRelationLoginPage";  // 세션에 로그인 정보 없음
        }

        InternshipExRelationDto internshipExRelationDto = exRelationService.getMyExRelationInfo(exRelationDto.getId());
        model.addAttribute("exRelationInfo", internshipExRelationDto);
        model.addAttribute("exRelationLoginInfo", exRelationDto);
    
        List<Map<String, Object>> recruitList = internshipService.getMyRecruit(exRelationDto.getId());
        model.addAttribute("recruitList", recruitList);

        return "internship/isp/exrelation/internshipManagement";
    }

    @RequestMapping("detailInternshipInfo")
    public String detailInternshipInfo(
        HttpSession session,
        Model model,
        @RequestParam("recruitId") int recruitId
        ){

        List<Map<String, Object>> recruitList = internshipService.getRecruitDtoAndStudentList(recruitId);
        model.addAttribute("recruitList", recruitList);

        List<Map<String, Object>> studentList = internshipService.getStudentListAndDepartmentDto(recruitId);
        model.addAttribute("studentList", studentList);

        return "internship/isp/exrelation/detailInternshipInfo";
    }

    // 정보 수정 페이지 이동
    @RequestMapping("updateInfoPage")
    public String updateInfoPage(HttpSession session, Model model){

        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");

        if (exRelationDto == null) {
            return "portal/auth/login/exRelationLoginPage";  // 세션에 로그인 정보 없음
        }

        InternshipExRelationDto internshipExRelationDto = exRelationService.getMyExRelationInfo(exRelationDto.getId());
        model.addAttribute("exRelationInfo", internshipExRelationDto);
        model.addAttribute("exRelationLoginInfo", exRelationDto);

        return "internship/isp/exrelation/updateInfoPage";
    }


    // //////////////////// 프로세스 /////////////////////////

    // 로그아웃
    @RequestMapping("logoutProcess")
    public String logoutProcess(HttpSession session){
        session.invalidate();
        return "portal/auth/login/exRelationLoginPage";
    }

    // admin 로그아웃
    @RequestMapping("adminLogoutProcess")
    public String adminLogoutProcess(HttpSession session){
        session.invalidate();
        return "portal/auth/login/adminLoginPage";
    }

    // 정보 등록
    @RequestMapping("registerInfoProcess")
    public String registerInfoProcess(
            @ModelAttribute InternshipExRelationDto internshipExRelationDto,
            @RequestParam("logoImageFile") MultipartFile logoImageFile) throws IOException {

        // 파일 저장 처리
        if (logoImageFile != null && !logoImageFile.isEmpty()) {
            String save = fileRootPath;
            File dir = new File(save);
            if (!dir.exists()) dir.mkdirs();

            String fileName = UUID.randomUUID() + "_" + logoImageFile.getOriginalFilename();
            String savePath = save + "/" + fileName;

            logoImageFile.transferTo(new File(savePath));

            // 경로를 DTO에 저장
            internshipExRelationDto.setLogoImage(fileName);
        }

        exRelationService.registerExRelationInfo(internshipExRelationDto);
        return "redirect:/internship/isp/exrelation/registerInfoPage";
    }

    // 정보 수정
    @RequestMapping("updateInfoProcess")
    public String updateInfoProcess(
        HttpSession session, 
        @ModelAttribute InternshipExRelationDto internshipExRelationDto,
        @RequestParam("logoImageFile") MultipartFile logoImageFile) throws IOException {

        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");

        // 파일 저장 처리
        if (logoImageFile != null && !logoImageFile.isEmpty()) {
            String save = fileRootPath;
            File dir = new File(save);
            if (!dir.exists()) dir.mkdirs();

            String fileName = UUID.randomUUID() + "_" + logoImageFile.getOriginalFilename();
            String savePath = save + "/" + fileName;

            logoImageFile.transferTo(new File(savePath));

            // 경로를 DTO에 저장
            internshipExRelationDto.setLogoImage(fileName);
        }

        exRelationService.updateMyExRelationInfo(internshipExRelationDto);
        return "redirect:/internship/isp/exrelation/myInfoPage?id=" + exRelationDto.getId();
    }

        // 이미지 관련
        @GetMapping("/{filename:.+}")
        @ResponseBody
        public ResponseEntity<Resource> serveImage(@PathVariable String filename) throws IOException {
            File file = new File("C:/uploadFiles/" + filename);

            if (!file.exists() || !file.isFile()) {
                return ResponseEntity.notFound().build();
            }

            Resource resource = new FileSystemResource(file);
            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_TYPE, Files.probeContentType(file.toPath())); // MIME 타입 자동 설정

            return new ResponseEntity<>(resource, headers, HttpStatus.OK);
        }

        // 학생 점수매기기
        @RequestMapping("inputInternScoreProcess")
        public String inputInternScoreProcess(
            @RequestParam("recruitId") int recruitId,
            @RequestParam("internshipStudentId") int internshipStudentId,
            @RequestParam("score") int score
        ){
            internshipService.inputInternScore(internshipStudentId, score);
            return "redirect:/internship/isp/exrelation/detailInternshipInfo?recruitId=" + recruitId;
        }
    



}
