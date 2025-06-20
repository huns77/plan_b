package com.choongang.univ.barrierfree.donation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("barrierFree")
public class DonationController {
    @RequestMapping("donationMain")
    public String donationMain(){
        return "barrierFree/donation/donationMain";
    }
}
