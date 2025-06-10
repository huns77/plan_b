package com.choongang.univ.residence.rental.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.residence.rental.dto.residenceRentalItemCategoryDTO;

@Mapper
public interface residenceRentalMapper {
    public List<residenceRentalItemCategoryDTO> findAllBigCategoryNames();
}
