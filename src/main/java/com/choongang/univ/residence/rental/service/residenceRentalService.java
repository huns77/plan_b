package com.choongang.univ.residence.rental.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.residence.rental.dto.residenceRentalItemCategoryDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDetailedCategoryDTO;
import com.choongang.univ.residence.rental.mapper.residenceRentalMapper;

@Service
public class residenceRentalService {
    @Autowired
    private residenceRentalMapper residenceRentalMapper;

    public List<residenceRentalItemCategoryDTO> findAllBigCategoryNames(){
        return residenceRentalMapper.findAllBigCategoryNames();
    }

    public void saveMiddleCategory(residenceRentalItemDetailedCategoryDTO rentalItemDetailedCategoryDTO){
        residenceRentalMapper.saveMiddleCategory(rentalItemDetailedCategoryDTO);
    }

    public List<residenceRentalItemDetailedCategoryDTO> findAllMiddleCategoryNames(){
        return residenceRentalMapper.findAllMiddleCategoryNames();
    }
    public List<residenceRentalItemDetailedCategoryDTO> getMiddleCategoryByBigCategoryId(int id){
        return residenceRentalMapper.findMiddleCategoryByBigCategoryId(id);
    }
    
    public void registerRentalItem(residenceRentalItemDTO rentalItemDTO){
        residenceRentalMapper.registerRentalItem(rentalItemDTO);
    }
    public void saveDetailedItem(int id, String name){
        residenceRentalMapper.createDetailedItem(id, name);
    }

    public List<residenceRentalItemDTO> getModelCategoryByMiddleCategoryId(int id){
        return residenceRentalMapper.findModelCategoryByMiddleCategoryId(id);
    }

    // 목록 보여주기 물품 목록
    public List<residenceRentalItemDTO> getAllItemList(){
        return residenceRentalMapper.showAllItemList();
    }
    public int getAllItemQuantityByItemName(String name){
        return residenceRentalMapper.showAllItemQuantityByItemName(name);
    }
    public String getImageByItemId(int id){
        return residenceRentalMapper.showImageByItemId(id);
    }

    // 물품 디테일 페이지
    public Map<String, Object> getItemWithCategoriesByItemId(int id){
        Map<String, Object> map = new HashMap<>();
        residenceRentalItemDTO itemDTO = residenceRentalMapper.findRentalItemDtoByItemId(id);
        String bigCategoryName = residenceRentalMapper.findBigCategoryItemId(id);
        String middleCategoryName = residenceRentalMapper.findMiddleCategoryByItemId(id);
        int itemQ = residenceRentalMapper.showAllItemQuantityByItemName(itemDTO.getName());
        String img = residenceRentalMapper.showImageByItemId(id);
        map.put("itemQ", itemQ);
        map.put("img", img);
        map.put("itemName", itemDTO.getName());
        map.put("userGuide", itemDTO.getUserGuide());
        map.put("createdAt", itemDTO.getCreatedAt());
        map.put("requiredPoint", itemDTO.getRequiredPoint());
        map.put("usageLimitHours", itemDTO.getUsageLimitHours());
        map.put("bigCategoryName", bigCategoryName);
        map.put("middleCategoryName", middleCategoryName);
        return map;
    }

    public List<String> getImgsByitemId(int itemId){
        return residenceRentalMapper.findImgsByitemId(itemId);
    }
}
