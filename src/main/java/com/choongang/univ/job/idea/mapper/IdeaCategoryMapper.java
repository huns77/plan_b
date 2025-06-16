package com.choongang.univ.job.idea.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.job.idea.dto.CategoryItemDto;

@Mapper
public interface IdeaCategoryMapper {

    //카테고리 
    public List<CategoryItemDto> categoryItems();


}
