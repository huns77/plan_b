package com.choongang.univ.internship.group.recruit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.choongang.univ.internship.group.recruit.service.GroupServiceImpl;
import com.choongang.univ.internship.group.recruit.service.RecruitCommentServiceImpl;

@Controller
public class RecruitCommentController {
    
    @Autowired
    private GroupServiceImpl groupService;

    @Autowired
    private RecruitCommentServiceImpl recruitCommentService;

}
