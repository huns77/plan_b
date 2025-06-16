package com.choongang.univ.residence.rental.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.choongang.univ.residence.rental.dto.residenceRentalItemCategoryDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDTO;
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

    @RequestMapping("middleCategoryListByBigCategory")
    public List<residenceRentalItemDetailedCategoryDTO> middleCategoryListByBigCategory(@RequestParam("id")int id){
        return residenceRentalService.getMiddleCategoryByBigCategoryId(id);
    }
    @RequestMapping("modelCategoryListByMiddleCategory")
    public List<residenceRentalItemDTO> modelCategoryListByMiddleCategory(@RequestParam("id")int id){
        List<residenceRentalItemDTO> rentalItemDTOList = residenceRentalService.getModelCategoryByMiddleCategoryId(id);
        return rentalItemDTOList;
    }

    @RequestMapping("renderAllItemList")
    public List<Map<String, Object>> renderAllItemList(){
        List<Map<String, Object>> mapList = new ArrayList<>();
        return mapList;
    }

    @RequestMapping("renderItemListInAdminMain")
    public List<Map<String, Object>> renderItemListInAdminMain(){
        List<Map<String, Object>> list = new ArrayList<>();
        List<residenceRentalItemDTO> allItemList = residenceRentalService.getAllItemList();
        for(residenceRentalItemDTO i : allItemList){
            System.out.println(i);
            residenceRentalItemCategoryDTO bigCateDto = residenceRentalService.getCategoryByDetailedCateId(i.getDetailedCategoryId());
            Map<String, Object> map = new HashMap<>();
            map.put("bigCate", bigCateDto.getName());  // 대분류 이름
            residenceRentalItemDetailedCategoryDTO detailCateDto = residenceRentalService.getDetailCateDtoByDetailedCateId(i.getDetailedCategoryId());
            map.put("detailCate", detailCateDto.getName());
            int itemCount = residenceRentalService.getRegisterCountByItemName(i.getName());
            map.put("itemCount", itemCount);
            map.put("itemDto", i);
            list.add(map);
        }
        return list;
    }

    // 작은표 리스트
    @RequestMapping("renderItemInfo")
    public List<residenceRentalItemDTO> renderItemInfo(@RequestParam("name")String name){
        List<residenceRentalItemDTO> itemList = residenceRentalService.getlItemDtoListByItemName(name);
        return itemList;
    }
}
