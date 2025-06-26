package com.choongang.univ.internship.group.recruit.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.internship.group.dto.PracticeCategoryDto;

@Mapper
public interface PracticeCategorySqlMapper {

    //카테고리 찾기
    public List<PracticeCategoryDto> findAll(); 

    //카테고리 문자열 변환
    public String findCategoryTypeById(int id);

}
