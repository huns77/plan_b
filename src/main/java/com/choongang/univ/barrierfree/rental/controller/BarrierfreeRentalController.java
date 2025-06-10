package com.choongang.univ.barrierfree.rental.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("barrierFree")
public class BarrierfreeRentalController {

    @RequestMapping("myRental")
    public String myRental() {
        return "barrierFree/rental/myRental";
    }
}
