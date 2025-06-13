package com.choongang.univ.internship.seminar.student.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.student.service.SeminarListStudentService;

@RestController
@RequestMapping("/api/student")
public class SeminarStudentRestController {

    @Autowired
    private SeminarListStudentService seminarListStudentService;

    @GetMapping("getSeminarList")
    public List<Map<String, Object>> getSeminarList() {
    List<Map<String, Object>> list = seminarListStudentService.getSeminarListWithCategory();
        return list;
    }
}
