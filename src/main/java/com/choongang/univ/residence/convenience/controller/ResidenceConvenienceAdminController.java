package com.choongang.univ.residence.convenience.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.residence.convenience.dto.ResidenceConvenienceArticleDto;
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
    public String showConvenienceList(Model model,HttpSession session) {
        List<ResidenceConvenienceDto> list = service.getAllConveniencesWithThumbnail();
        model.addAttribute("facilityList", list);
        model.addAttribute("selectedSection", "listFacility"); // ⭐ 추가
        AdministrationDto adminDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (adminDto != null) {
            List<ResidenceConvenienceArticleDto> articleList = service.getArticlesByAdminId(adminDto.getId());
            model.addAttribute("articleList", articleList);
        }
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

    @PostMapping("write")
    public String writeArticle(@ModelAttribute ResidenceConvenienceArticleDto articleDto,
                            HttpSession session) {
        AdministrationDto admin = (AdministrationDto) session.getAttribute("adminLoginInfo");
        articleDto.setAdminId(admin.getId()); // 세션에서 관리자 ID 설정

        service.writeArticle(articleDto); // 저장
        return "redirect:/admin/residence/convenience/list"; // 등록 후 목록으로 리디렉션 (페이지 없으면 적당히 수정)
    }

    @GetMapping("article-list")
public String showAdminArticleList(HttpSession session, Model model) {
    AdministrationDto adminDto = (AdministrationDto) session.getAttribute("adminLoginInfo");

    int adminId = adminDto.getId();
    List<ResidenceConvenienceArticleDto> articleList = service.getArticlesByAdminId(adminId);
    model.addAttribute("articleList", articleList);

    // 여기가 중요
    model.addAttribute("selectedSection", "myArticleList");

    return "residence/convenience/residenceConvenienceAdminPage";
}

}
