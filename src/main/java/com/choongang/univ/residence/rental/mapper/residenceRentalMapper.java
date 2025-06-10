package com.choongang.univ.residence.rental.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface residenceRentalMapper {
    public List<String> findAllBigCategoryNames();
}
