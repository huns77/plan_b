package com.choongang.univ.job.idea.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.idea.dto.CategoryItemDto;
import com.choongang.univ.job.idea.mapper.IdeaCategoryMapper;


@Service
public class CategoryServiceImpl {

    
    @Autowired
    private IdeaCategoryMapper ideaCategoryMapper;

    // 카테고리 
    public List<CategoryItemDto> categoryItemDtosList() {
    // System.out.println(ideaCategoryMapper.categoryItems());
        return ideaCategoryMapper.categoryItems();
    }
}
