package com.choongang.univ.internship.group.recruit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.choongang.univ.internship.group.recruit.service.PracticeCategoryServiceImpl;

@Controller
public class PracticeCategoryController {

    @Autowired
    private GroupController groupController;

    @Autowired
    private PracticeCategoryServiceImpl practiceCategoryService;

}
