package com.choongang.univ.residence.rental.service;

import java.util.List;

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
}
