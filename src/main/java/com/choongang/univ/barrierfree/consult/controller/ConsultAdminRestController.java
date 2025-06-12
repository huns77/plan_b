package com.choongang.univ.barrierfree.consult.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.barrierfree.consult.service.consultServiceImpl;

@RestController
@RequestMapping("api/counselor")
public class ConsultAdminRestController {
    @Autowired consultServiceImpl consultService;

    @RequestMapping("getCounselorList")
    public List<Map<String,Object>> getCounselorList(){
        return consultService.getAllCounselors();
    }
}
