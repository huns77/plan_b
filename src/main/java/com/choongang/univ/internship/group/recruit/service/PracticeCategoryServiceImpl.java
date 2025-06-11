package com.choongang.univ.internship.group.recruit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.group.recruit.mapper.PracticeCategorySqlMapper;

@Service
public class PracticeCategoryServiceImpl {

    @Autowired
    private PracticeCategorySqlMapper practiceCategoryMapper;

}
