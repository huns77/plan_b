package com.choongang.univ.lifeedu.edu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.service.LeEduInstructorServiceImpl;

@RestController
@RequestMapping("api/exRelation/lifeEduStudent/instructor")
public class RestEduInstructorController {

    @Autowired
    private LeEduInstructorServiceImpl leEduInstructorServiceImpl;

    @GetMapping("getAllLectureSectionList")
    public List<LeLectureSectionDto> getAllLectureSectionList (
        @RequestParam int lecturerId
        ) {
        return leEduInstructorServiceImpl.getAllLectureSectionList(lecturerId);
    }
    
    @GetMapping("getAllLectureList")
    public List<LeLectureDto> getAllLectureList(
        @RequestParam int lecturerId
        ) {
        return leEduInstructorServiceImpl.getAllLectureList(lecturerId);
    }
}
