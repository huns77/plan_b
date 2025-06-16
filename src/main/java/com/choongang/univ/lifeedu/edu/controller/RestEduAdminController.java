package com.choongang.univ.lifeedu.edu.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureTimeDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.edu.service.LeEduAdminServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("api/exRelation/lifeEduStudent/admin")
public class RestEduAdminController {

    @Autowired
    private LeEduAdminServiceImpl leEduAdminServiceImpl;


    @GetMapping("getAllStudentList")
    public List<LeStudentDto> getAllStudentList() {
        return leEduAdminServiceImpl.getAllStudentList();
    }

    @GetMapping("getAllLecturerList")
    public List<LeLecturerDto> getAllLecturerList() {
        return leEduAdminServiceImpl.getAllLecturerList();
    }

    @GetMapping("getAllLectureList")
    public List<LeLectureDto> getAllLectureList() {
        return leEduAdminServiceImpl.getAllLectureList();
    }
    
    @PostMapping("registerStudentProcess")
    public ResponseEntity<String> registerStudentProcess(@RequestBody LeStudentDto student) {
        String studentAccountName = leEduAdminServiceImpl.registerStudent(student);
        return ResponseEntity.ok(studentAccountName);
    }
    
    @PostMapping("registerLecturerProcess")
    public void registerLecturerProcess(@RequestBody LeLecturerDto leLecturerDto) {
        leEduAdminServiceImpl.registerLecturer(leLecturerDto);
        return;
    }
    
    @PostMapping("registerLectureProcess")
    public ResponseEntity<LeLectureDto> registerLectureProcess(@RequestBody LeLectureDto leLectureDto) {
        LeLectureDto savedLecture = leEduAdminServiceImpl.registerLecture(leLectureDto);
        return ResponseEntity.ok(savedLecture);
    }

    @GetMapping("getAllLectureSectionListByLectureId")
    public List<LeLectureSectionDto> getAllLectureSectionListByLectureId(int lectureId) {
        return leEduAdminServiceImpl.getAllLectureSectionListByLectureId(lectureId);
    }

    @PostMapping("registerLectureSectionProcess")
    public ResponseEntity<LeLectureSectionDto> registerLectureSectionProcess(
            @RequestBody LeLectureSectionDto leLectureSectionDto
        ) {
        LeLectureSectionDto savedSection = leEduAdminServiceImpl.registerLectureSection(leLectureSectionDto);
        return ResponseEntity.ok(savedSection);
    }

    @GetMapping("getLectureTimeListBySectionId")
    public List<LeLectureTimeDto> getLeLectureTimeListBySectionId(
            @RequestParam int sectionId
        ) {
        return leEduAdminServiceImpl.getLectureTimeListBySectionId(sectionId);
    }

    @PostMapping("registerLectureTimeProcess")
    public void registerLectureTimeProcess(
            @RequestBody LeLectureTimeDto lectureTimeDto
        ) {
        leEduAdminServiceImpl.registerLectureTime(lectureTimeDto);
        return;
    }
    
}
