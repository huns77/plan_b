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

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("admin/residence/convenience")
public class ResidenceConvenienceAdminController {

    @Autowired
    ResidenceConvenienceService service;

    @Autowired
    ResidenceConvenienceFileService service2;

    // 🔹 편의시설 등록 페이지
    @GetMapping("register")
    public String showRegisterPage(Model model, HttpServletRequest request) {
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/convenience/residenceConvenienceRegisterFacility";
    }

    // 🔹 편의시설 등록 처리
    @PostMapping("uploadConvenience")
    public String uploadConvenience(@ModelAttribute ResidenceConvenienceDto params,
                                    @RequestParam("imageFile") List<MultipartFile> imageFile,
                                    HttpSession session) {
        AdministrationDto admin = (AdministrationDto) session.getAttribute("adminLoginInfo");
        service.uploadConvenience(admin, params);

        try {
            if (imageFile != null) {
                for (MultipartFile multipartFile : imageFile) {
                    if (!multipartFile.isEmpty()) {
                        service2.saveImage(params.getId(), multipartFile);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "residence/convenience/residenceConvenienceRegisterFacility";
    }

    // 🔹 편의시설 목록
    @GetMapping("list")
    public String showConvenienceList(Model model, HttpServletRequest request) {
        List<ResidenceConvenienceDto> list = service.getAllConveniencesWithThumbnail();
        model.addAttribute("facilityList", list);
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/convenience/residenceConvenienceListFacility";
    }

    // 🔹 편의시설 삭제
    @GetMapping("delete")
    public String deleteConvenience(@RequestParam("id") int id) {
        service.deleteConvenienceById(id);
        return "redirect:/admin/residence/convenience/list";
    }

    // 🔹 편의시설 수정
    @PostMapping("update")
    public String updateFacility(@ModelAttribute ResidenceConvenienceDto dto) {
        service.updateConvenience(dto);
        return "redirect:/admin/residence/convenience/list";
    }

    // 🔹 게시글 등록 페이지
    @GetMapping("write")
    public String showArticleWritePage(Model model, HttpServletRequest request) {
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/convenience/residenceConvenienceRegisterArticle";
    }

    // 🔹 게시글 등록 처리
    @PostMapping("write")
    public String writeArticle(@ModelAttribute ResidenceConvenienceArticleDto articleDto,
                               HttpSession session) {
        AdministrationDto admin = (AdministrationDto) session.getAttribute("adminLoginInfo");
        articleDto.setAdminId(admin.getId());
        service.writeArticle(articleDto);
        return "residence/convenience/residenceConvenienceRegisterArticle";
    }

    // 🔹 내가 쓴 게시글 목록
    @GetMapping("articles")
    public String showAdminArticleList(HttpSession session, Model model, HttpServletRequest request) {
        AdministrationDto admin = (AdministrationDto) session.getAttribute("adminLoginInfo");
        List<ResidenceConvenienceArticleDto> articleList = service.getArticlesByAdminId(admin.getId());
        model.addAttribute("articleList", articleList);
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/convenience/residenceConvenienceArticleList";
    }

}
