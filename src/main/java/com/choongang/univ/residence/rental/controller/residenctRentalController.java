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

    @RequestMapping("adminRentalMainPage")  // 관리자 메인 + 전체 물품 목록 나오는 페이지
    public String adminRentalMainPage(){
        return "residence/rental/adminRentalMainPage";
    }
    @RequestMapping("categoryItemListPage")
    public String categoryItemListPage(){
        return "residence/rental/categoryItemListPage";
    }
    @RequestMapping("fixedItemListPage")
    public String fixedItemListPage(){
        return "residence/rental/fixedItemListPage";
    }
    @RequestMapping("lostItemListPage")
    public String lostItemListPage(){
        return "residence/rental/lostItemListPage";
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

        @RequestParam("itemName") String itemName, // 개별물품명
        @RequestParam("description") String description, // 사용설명서
        @RequestParam("timeLimit") int timeLimit, // 이용 제한 시간
        @RequestParam("point") int point, // 대여 포인트
        @RequestParam("quantity") int quantity // 등록 수량
    ){
        residenceRentalItemDTO rentalItemDTO = new residenceRentalItemDTO();

        if(middleCategoryId == null){
            residenceRentalItemDetailedCategoryDTO rentalItemDetailedCategoryDTO = new residenceRentalItemDetailedCategoryDTO();
            rentalItemDetailedCategoryDTO.setCategoryId(bigCategoryId);
            rentalItemDetailedCategoryDTO.setName(middleCategory);

            rentalService.saveMiddleCategory(rentalItemDetailedCategoryDTO);
            rentalItemDTO.setDetailedCategoryId(rentalItemDetailedCategoryDTO.getCategoryId());
        }else{
            rentalItemDTO.setDetailedCategoryId(middleCategoryId);
        }

        rentalItemDTO.setUserGuide(description);
        rentalItemDTO.setUsageLimitHours(timeLimit);
        rentalItemDTO.setRequiredPoint(point);
        rentalItemDTO.setName(itemName);
        // 물품 저장
        for(int i = 0; i<quantity; i++){  // 수량만큼 저장하기
            rentalService.registerRentalItem(rentalItemDTO);
        }

        return "redirect:/residence/rental/adminRentalMainPage";
    }

}
