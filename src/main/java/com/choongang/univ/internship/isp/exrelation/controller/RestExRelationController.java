package com.choongang.univ.internship.isp.exrelation.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.internship.isp.exrelation.service.ExRelationServiceImpl;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("api/internship/isp/exrelation")
public class RestExRelationController {
    @Autowired 
    private ExRelationServiceImpl exRelationService;

    @RequestMapping("whoAmI")
    public Map<String, Object> whoAmI(HttpSession session){
        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");
        
        Map<String, Object> map = new HashMap<>();
        map.put("exRelationLoginInfo", exRelationDto);
        return map;
    }
}
