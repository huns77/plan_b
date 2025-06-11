package com.choongang.univ.barrierfree.register.controller;

import java.net.MalformedURLException;
import java.net.http.HttpHeaders;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.web.ServerProperties.Tomcat.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityInfoDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.barrierfree.register.service.BarrierfreeRegisterServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("barrierFree/register")
public class BarrierfreeRegisterController {
    
    @Autowired
    private BarrierfreeRegisterServiceImpl barrierfreeRegisterService;

    // 등록 페이지
    @RequestMapping("barrierFreeRegisterDsPage")
    public String barrierFreeRegisterDsPage(HttpSession session, Model model){
        StudentDto studentLoginInfo = (StudentDto) session.getAttribute("studentLoginInfo");
        model.addAttribute("studentLoginInfo", studentLoginInfo);

        return "barrierFree/register/barrierFreeRegisterDsPage";
    }

    @PostMapping(value = "/registerDisability", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> registerDisability(
        @ModelAttribute BfRegisterDisabilityStudentDto disabilityStudentDto,
        @RequestParam("file") MultipartFile file,
        @RequestPart("disabilityInfoList") List<BfRegisterDisabilityInfoDto> disabilityInfoList
    ) {
        // 파일 저장
        String fileLink = barrierfreeRegisterService.saveDisabilityStudentPdf(file).getFileLink();
        disabilityStudentDto.setFileLink(fileLink);

        // 장애학생 등록
        barrierfreeRegisterService.disabilityStudentRegister(disabilityStudentDto);

        // 장애 상세정보 등록
        for (BfRegisterDisabilityInfoDto infoDto : disabilityInfoList) {
            infoDto.setDsId(disabilityStudentDto.getId());
            barrierfreeRegisterService.disabilityInfoRegister(infoDto);
        }

        return ResponseEntity.ok().body("등록 완료");
    }





}
