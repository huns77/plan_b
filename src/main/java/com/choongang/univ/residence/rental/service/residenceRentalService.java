package com.choongang.univ.residence.rental.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.residence.rental.dto.residenceRentalItemCategoryDTO;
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
}
