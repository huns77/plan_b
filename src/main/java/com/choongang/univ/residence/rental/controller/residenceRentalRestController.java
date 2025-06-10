package com.choongang.univ.residence.rental.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RequestMapping("residence/rental")
public class residenceRentalRestController {
    @RequestMapping("adminRentalMainPage")
    public String adminRentalMainPage(){
        return "residence/rental/adminRentalMainPage";
    }
    @RequestMapping("residenceRegisterRentalItemPage")
    public String residenceRegisterRentalItemPage(){
        return "residence/rental/residenceRegisterRentalItemPage";
    }
}
