package com.choongang.univ.lifeedu.edu.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.edu.service.LeEduAdminServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("api/exRelation/lifeEduStudent/admin")
public class RestEduAdminController {

    @Autowired
    private LeEduAdminServiceImpl leEduAdminServiceImpl;


    @GetMapping("getAllStudentList")
    public List<LeStudentDto> getAllStudentList() {
        return leEduAdminServiceImpl.getAllStudentList();
    }
    
}
