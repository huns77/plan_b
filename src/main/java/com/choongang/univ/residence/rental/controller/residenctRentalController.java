package com.choongang.univ.residence.rental.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.residence.rental.dto.residenceRentalItemDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDetailedCategoryDTO;
import com.choongang.univ.residence.rental.service.residenceRentalService;

@Controller
@RequestMapping("residence/rental")
public class residenctRentalController {
    @Autowired residenceRentalService rentalService;

    @RequestMapping("adminRentalMainPage")
    public String adminRentalMainPage(){
        return "residence/rental/adminRentalMainPage";
    }
    @RequestMapping("residenceRegisterRentalItemPage")
    public String residenceRegisterRentalItemPage(){
        return "residence/rental/residenceRegisterRentalItemPage";
    }

    @RequestMapping("saveItemProcess")
    public String saveItemProcess(
        @RequestParam(value = "middleCategoryInput", required = false) String middleCategoryInput,
        @RequestParam(value = "smallCategoryInput", required = false) String smallCategoryInput,
        @RequestParam("bigCategoryId") int bigCategoryId

    ){
        if(middleCategoryInput != null){
            residenceRentalItemDetailedCategoryDTO rentalItemDetailedCategoryDTO = new residenceRentalItemDetailedCategoryDTO();
            rentalItemDetailedCategoryDTO.setCategoryId(bigCategoryId);
            rentalItemDetailedCategoryDTO.setName(smallCategoryInput);
            rentalService.saveMiddleCategory(rentalItemDetailedCategoryDTO);
        }

        return "residence/rental/adminMainPage";
    }

}
