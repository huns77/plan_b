package com.choongang.univ.internship.group.recruit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.group.dto.PracticeCategoryDto;
import com.choongang.univ.internship.group.recruit.mapper.PracticeCategorySqlMapper;

@Service
public class PracticeCategoryServiceImpl {

    @Autowired
    private PracticeCategorySqlMapper practiceCategoryMapper;

    public List<PracticeCategoryDto> getAllCategory() {
        return practiceCategoryMapper.findAll();
    }

    public String getCategoryTypeById(int id) {
        return practiceCategoryMapper.findCategoryTypeById(id);
    }

    

}
