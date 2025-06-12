package com.choongang.univ.residence.rental.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("residence/student/rental")
public class residenceStudentRentalController {

    @RequestMapping("stAllRentalItemList")
    public String stAllRentalItemList(){
        return "residence/rental/stAllRentalItemList";
    }
}
