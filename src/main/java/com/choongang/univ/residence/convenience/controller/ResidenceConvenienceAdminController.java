package com.choongang.univ.residence.convenience.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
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

    @RequestMapping("list")
    public String showConvenienceList(Model model) {
        List<ResidenceConvenienceDto> list = service.getAllConveniencesWithThumbnail();
        model.addAttribute("facilityList", list);
        model.addAttribute("selectedSection", "listFacility"); // ⭐ 추가
        System.out.println("✅ 시설 수: " + list.size());

        return "residence/convenience/residenceConvenienceAdminPage";
    }

    @RequestMapping("delete")   
    public String deleteConvenience(@RequestParam("id") int id) {
        service.deleteConvenienceById(id);
        return "redirect:/admin/residence/convenience/list";
    }

    @PostMapping("update")
    public String updateFacility(@ModelAttribute ResidenceConvenienceDto dto) {
        service.updateConvenience(dto);
        return "redirect:/admin/residence/convenience/list";
    }

}
