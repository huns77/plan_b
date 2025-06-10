package com.choongang.univ.residence.rental.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import com.choongang.univ.residence.rental.dto.residenceRentalItemCategoryDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDetailedCategoryDTO;

@Mapper
public interface residenceRentalMapper {
    // 대분류 리스트 불러오기
    public List<residenceRentalItemCategoryDTO> findAllBigCategoryNames();

    // 중분류 저장
    public void saveMiddleCategory(residenceRentalItemDetailedCategoryDTO rentalItemDetailedCategoryDTO);

    // 중분류 리스트 불러오기
    public List<residenceRentalItemDetailedCategoryDTO> findAllMiddleCategoryNames();
}
