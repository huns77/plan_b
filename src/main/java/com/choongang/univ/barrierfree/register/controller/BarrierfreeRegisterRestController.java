package com.choongang.univ.barrierfree.register.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.barrierfree.register.service.BarrierfreeRegisterServiceImpl;

@RestController
@RequestMapping("api/barrierFree/register")
public class BarrierfreeRegisterRestController {

    @Autowired
    private BarrierfreeRegisterServiceImpl barrierfreeRegisterService;

    @PostMapping("/uploadDisabilityStudentPdf")
    public String uploadPdf(@RequestParam("file") MultipartFile file) {
        BfRegisterDisabilityStudentDto dto = barrierfreeRegisterService.saveDisabilityStudentPdf(file);
        return dto.getFileLink();
    }

}
