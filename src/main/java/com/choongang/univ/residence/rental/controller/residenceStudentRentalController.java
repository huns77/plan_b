package com.choongang.univ.residence.rental.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("residence/student/rental")
public class residenceStudentRentalController {

    @RequestMapping("studentRentalMainPage")
    public String studentRentalMainPage(Model model, HttpServletRequest request){
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/studentRentalMainPage";
    }

    @RequestMapping("detailedItemPage")
    public String detailedItemPage(@RequestParam("itemId")int itemId, Model model, HttpServletRequest request){
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/detailedItemPage";
    }

    @RequestMapping("itemCategoryPage")
    public String stCateRentalItemList(Model model, HttpServletRequest request){
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/itemCategoryPage";
    }
    @RequestMapping("myPage")
    public String myPage(Model model, HttpServletRequest request){
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/myPage";
    }
    @RequestMapping("myBookmark")
    public String myBookmark(Model model, HttpServletRequest request){
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/myBookmark";
    }
    @RequestMapping("return")
    public String returnRentalItem(Model model, HttpServletRequest request){
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/returnRentalItem";
    }
}
