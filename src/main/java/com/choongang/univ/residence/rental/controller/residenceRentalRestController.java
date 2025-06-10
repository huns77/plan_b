package com.choongang.univ.residence.rental.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.choongang.univ.residence.rental.dto.residenceRentalItemCategoryDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDetailedCategoryDTO;
import com.choongang.univ.residence.rental.service.residenceRentalService;

@RestController
@RequestMapping("api/residence/rental")
public class residenceRentalRestController {
    @Autowired
    private residenceRentalService residenceRentalService;

    @RequestMapping("bigCategoryList")
    public List<residenceRentalItemCategoryDTO> bigCategoryList(){
        List<residenceRentalItemCategoryDTO> bigCategoryList = residenceRentalService.findAllBigCategoryNames();
        System.out.println(bigCategoryList);
        return bigCategoryList;
    }

    @RequestMapping("middleCategoryList")
    public List<residenceRentalItemDetailedCategoryDTO> middleCategoryList(){
        List<residenceRentalItemDetailedCategoryDTO> middleCategoryList = residenceRentalService.findAllMiddleCategoryNames();
        return middleCategoryList;
    }
}
