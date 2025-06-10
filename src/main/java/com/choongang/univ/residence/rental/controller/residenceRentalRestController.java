package com.choongang.univ.residence.rental.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.residence.rental.service.residenceRentalService;

@Controller
@RequestMapping("api/residence/rental")
public class residenceRentalRestController {
    @Autowired
    private residenceRentalService residenceRentalService;

    @RequestMapping("bigCategoryList")
    public List<String> residenceRegisterRentalItemPage(){
        List<String> bigCategoryList = residenceRentalService.findAllBigCategoryNames();
        return bigCategoryList;
    }
}
