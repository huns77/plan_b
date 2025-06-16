package com.choongang.univ.residence.rental.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("residence/student/rental")
public class residenceStudentRentalController {

    @RequestMapping("studentRentalMainPage")
    public String studentRentalMainPage(){
        return "residence/rental/studentRentalMainPage";
    }

    @RequestMapping("detailedItemPage")
    public String detailedItemPage(@RequestParam("itemId")int itemId){
        return "residence/rental/detailedItemPage";
    }

    @RequestMapping("itemCategoryPage")
    public String stCateRentalItemList(){
        return "residence/rental/itemCategoryPage";
    }
    @RequestMapping("myPage")
    public String myPage(){
        return "residence/rental/myPage";
    }
    @RequestMapping("myBookmark")
    public String myBookmark(){
        return "residence/rental/myBookmark";
    }
    @RequestMapping("return")
    public String returnRentalItem(){
        return "residence/rental/returnRentalItem";
    }
}
