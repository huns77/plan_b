package com.choongang.univ.internship.group.recruit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.internship.group.dto.PracticeCategoryDto;
import com.choongang.univ.internship.group.recruit.service.PracticeCategoryServiceImpl;

@Controller
public class PracticeCategoryController {

    @Autowired
    private PracticeCategoryServiceImpl practiceCategoryService;

@RequestMapping("showRecruitWritePage")
public String showRecruitWritePage(Model model) {
    List<PracticeCategoryDto> practiceCategoryList = practiceCategoryService.getAllCategory();
    model.addAttribute("practiceCategoryList", practiceCategoryList);
    model.addAttribute("isEdit", false);
    return "internship/group/recruit/writeRecruitArticlePage";
    }
}
