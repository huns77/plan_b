package com.choongang.univ.internship.isp.professor.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.internship.isp.dto.IspProfessorStudentScoreDto;
import com.choongang.univ.internship.isp.professor.service.IspProfessorServiceImpl;
import com.choongang.univ.portal.dto.ProfessorDto;

import jakarta.servlet.http.HttpSession;


@RestController
@RequestMapping("api/internship/isp/professor")
public class RestIspProfessorController {
    @Autowired
    private IspProfessorServiceImpl ispProfessorService;

    
    @PostMapping("/inputGradeProcess")
    @ResponseBody
    public Map<String, Object> inputGradeProcess(@RequestBody List<IspProfessorStudentScoreDto> dtoList, HttpSession session) {
        ProfessorDto prof = (ProfessorDto) session.getAttribute("profLoginInfo");

        for (IspProfessorStudentScoreDto dto : dtoList) {
            dto.setProfessorId(prof.getId());
            ispProfessorService.insertGrade(dto);
        }

        return Map.of("result", "success");
    }

    @RequestMapping("studentList")
    public Map<String, Object> studentList (@RequestParam("recruitId") int recruitId){
        Map<String, Object> map = new HashMap<>();
        List<Map<String, Object>> list = ispProfessorService.getStudentList(recruitId);
        map.put("result", list);
        return map;
    }

}
