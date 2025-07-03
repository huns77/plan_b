package com.choongang.univ.residence.main.controller;

import com.choongang.univ.residence.main.dto.ResidenceArticleDto;
import com.choongang.univ.residence.main.service.ResidenceArticleServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
@RequestMapping("admin/residence/manage")
public class ResidenceArticleController {
    @Autowired
    private ResidenceArticleServiceImpl articleService;

    @RequestMapping("/articles")
    public String articlesPage(Model model, HttpServletRequest request) {
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/manage/articlePage";
    }

    @RequestMapping("/writeArticleProcess")
    public String writeArticleProcess(Model model, @RequestParam("id") int id, @ModelAttribute ResidenceArticleDto residenceArticleDto) {
        Map<Integer, String> categoryMap = articleService.categoryMap;
        residenceArticleDto.setCategoryId(id);
        articleService.createArticle(residenceArticleDto);

        model.addAttribute("categoryMap", categoryMap);

        return "redirect:/admin/residence/manage/articles";
    }

    
}
