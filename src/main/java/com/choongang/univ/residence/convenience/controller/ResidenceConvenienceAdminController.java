package com.choongang.univ.residence.convenience.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.residence.convenience.dto.ResidenceConvenienceDto;
import com.choongang.univ.residence.convenience.service.ResidenceConvenienceService;
import com.choongang.univ.residence.convenience.service.ResidenceConvenienceFileService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("admin/residence/convenience")
public class ResidenceConvenienceAdminController {

    @Autowired
    ResidenceConvenienceService service;

    @Autowired
    ResidenceConvenienceFileService service2;

    @RequestMapping("residenceConvenienceAdminPage")
    public String residenceConvenienceAdminPage() {
        return "residence/convenience/residenceConvenienceAdminPage";
    }

    @RequestMapping("residenceConvenienceUserPage1")
    public String residenceConvenienceUserPage1() {
        return "residence/convenience/residenceConvenienceUserPage1";
    }

    @RequestMapping("uploadConvenience")
    public String uploadConvenience(@ModelAttribute ResidenceConvenienceDto params,
                                    @RequestParam("imageFile") List<MultipartFile> imageFile,
                                    HttpSession session) {
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        service.uploadConvenience(administrationDto, params);

        try {
            if (imageFile != null) {
                for (MultipartFile multipartFile : imageFile) {
                    if (!multipartFile.isEmpty()) {
                        service2.saveImage(params.getId(),multipartFile);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "residence/convenience/residenceConvenienceAdminPage";
    }
}
