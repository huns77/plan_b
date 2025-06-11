package com.choongang.univ.residence.rental.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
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
    @RequestMapping("studentRentalMainPage")
    public String studentRentalMainPage(){
        return "residence/rental/studentRentalMainPage";
    }
    @RequestMapping("residenceRegisterRentalItemPage")
    public String residenceRegisterRentalItemPage(){
        return "residence/rental/residenceRegisterRentalItemPage";
    }

    @RequestMapping("saveItemProcess")
    public String saveItemProcess(
        @RequestParam("bigCategoryId") int bigCategoryId, // 대분류 id

        @RequestParam(value = "middleCategoryId", required = false) Integer middleCategoryId, // 중분류id (셀렉트)
        @RequestParam(value = "middleCategory", required = false) String middleCategory,  // 중분류 name (input) - 새로 저장

        @RequestParam(value = "smallCategoryId", required = false) Integer smallCategoryId, // 모델명 id (셀렉트)
        @RequestParam(value = "smallCategory", required = false) String smallCategory,  // 모델명 name (input) - 새로 저장

        @RequestParam("itemName") String itemName, // 개별물품명
        @RequestParam("description") String description, // 사용설명서
        @RequestParam("timeLimit") int timeLimit, // 이용 제한 시간
        @RequestParam("point") int point // 대여 포인트
    ){
        residenceRentalItemDTO rentalItemDTO = new residenceRentalItemDTO();

        if(middleCategory != null && !middleCategory.isBlank()){
            residenceRentalItemDetailedCategoryDTO rentalItemDetailedCategoryDTO = new residenceRentalItemDetailedCategoryDTO();
            rentalItemDetailedCategoryDTO.setCategoryId(bigCategoryId);
            rentalItemDetailedCategoryDTO.setName(middleCategory);
            rentalService.saveMiddleCategory(rentalItemDetailedCategoryDTO);
            //
            middleCategoryId = rentalItemDetailedCategoryDTO.getId();
            rentalItemDTO.setDetailedCategoryId(middleCategoryId);
        }
        if(smallCategory != null){
            rentalItemDTO.setName(smallCategory);
        }
        rentalItemDTO.setUserGuide(description);
        rentalItemDTO.setUsageLimitHours(timeLimit);
        rentalItemDTO.setRequiredPoint(point);
        // 물품 저장
        rentalService.registerRentalItem(rentalItemDTO);

        // 개별 물품명 저장
        int rentalItemId = rentalItemDTO.getId();
        rentalService.saveDetailedItem(rentalItemId, itemName);

        return "residence/rental/adminRentalMainPage";
    }

}
