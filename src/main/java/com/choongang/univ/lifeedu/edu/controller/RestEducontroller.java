package com.choongang.univ.lifeedu.edu.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.lifeedu.edu.dto.LePaymentDto;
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

    @RequestMapping("showRefundInfo")
    public Map<String, Object> showRefundInfo(@RequestParam("paymentId") int paymentId) {
        Map<String, Object> map = new HashMap<>();

        map.put("result", "success");
        
        return map;
    }

    @RequestMapping("showBillDetail")
    public Map<String, Object> showBillDetail(@RequestParam("paymentId") int paymentId) {
        Map<String, Object> lePaymentData = leEduStudentService.getPaymentData(paymentId);

        return lePaymentData;
    }

    @RequestMapping("getUnpaidList")
    public List<Map<String, Object>> getUnpaidList(
        @RequestParam("studentId") int studentId) {

            List<Map<String, Object>> getUnpaidData = leEduStudentService.getUnpaidListByStudentId(studentId);

            return getUnpaidData;
    }

    @RequestMapping("getPaidList")
    public List<Map<String, Object>> getPaidList(
        @RequestParam("studentId") int studentId) {

            List<Map<String, Object>> getPaidData = leEduStudentService.getPaidListByStudentId(studentId);

            return getPaidData;
    }
}
