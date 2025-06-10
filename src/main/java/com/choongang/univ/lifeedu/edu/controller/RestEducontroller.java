package com.choongang.univ.lifeedu.edu.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.lifeedu.edu.service.LeEduStudentServiceImpl;

@RestController
@RequestMapping("api/exRelation/lifeEduStudent")
public class RestEducontroller {

    @Autowired
    private LeEduStudentServiceImpl leEduStudentService;

    @RequestMapping("getLectureInProgressList")
    public List<Map<String, Object>> getLectureInProgressList(@RequestParam("studentId") int studentId) {
        List<Map<String, Object>> lectureInProgressList = leEduStudentService.getLectureInProgressList(studentId);
        
        return lectureInProgressList;
    }

    @RequestMapping("getLectureWaitingList")
    public List<Map<String, Object>> getLectureWaitingList(@RequestParam("studentId") int studentId) {
        List<Map<String, Object>> lectureWaitingList = leEduStudentService.getLectureWaitingList(studentId);
        
        return lectureWaitingList;
    }

    @RequestMapping("getLectureCompletedList")
    public List<Map<String, Object>> getLectureCompletedList(@RequestParam("studentId") int studentId) {
        List<Map<String, Object>> lectureCompletedList = leEduStudentService.getLectureCompletedList(studentId);
        
        return lectureCompletedList;
    }

    @RequestMapping("getLectureApplyList")
    public List<Map<String, Object>> getLectureApplyList() {
        List<Map<String, Object>> lectureApplyData = leEduStudentService.getLectureApplyList();

        return lectureApplyData;
    }
}
