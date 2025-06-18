package com.choongang.univ.barrierfree.consult.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.barrierfree.consult.dto.CounselorDto;
import com.choongang.univ.barrierfree.consult.service.consultServiceImpl;

@RestController
@RequestMapping("api/counselor")
public class ConsultAdminRestController {
    @Autowired
    consultServiceImpl consultService;

    @RequestMapping("getCounselorList")
    public List<Map<String, Object>> getCounselorList() {
        return consultService.getAllCounselors();
    }

    @RequestMapping("getScheduleAllList")
    public List<Map<String, Object>> getScheduleAllList() {
        return consultService.getAllSchedule();
    }

    // @PathVariable은 URL 경로 안의 값을 변수로 받아오는 방법
    @RequestMapping("getSchedulesByCounselor")
    public List<Map<String, Object>> getSchedulesByCounselor(@RequestParam("counselorId") int counselorId) {
        return consultService.getScheduleByCounselorId(counselorId);
    }

    @RequestMapping("getCounselorName")
    public List<CounselorDto> getCounselorName() {
        return consultService.getNameList();
    }

    @RequestMapping("updateCounselor")
    public Map<String, Object> updateCounselor(@ModelAttribute CounselorDto counselorDto) {
        Map<String, Object> map = new HashMap<>();
        consultService.updateCounselorById(counselorDto);
        map.put("success", true);
        return map;
    }

    @RequestMapping("detail")
    public Map<String, Object> getCounselorDetail(@RequestParam("counselorId") int id) {
        return consultService.getCounselor(id); 
    }

    @RequestMapping("getReservationAllList")
    public List<Map<String,Object>> getReservationAllList(){
        return consultService.getAllReservations();
    }

    @RequestMapping("getReservationByCounselor")
    public List<Map<String,Object>> getReservationByCounselor(@RequestParam("counselorId") int counselorId){
        return consultService.getReservationsByCounselor(counselorId);
    }

}
