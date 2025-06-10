package com.choongang.univ.lifeedu.edu.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.lifeedu.edu.service.LeEduServiceImpl;


@Controller
@RequestMapping("exRelation/lifeEduStudent")
public class EduController {

    @Autowired
    private LeEduServiceImpl leEduService;

    @RequestMapping("education")
    public String education(
        Model model,
        @RequestParam("id") int id) {

            Map<String, Object> enrollmentCountData = leEduService.getEnrollmentCountData(id);
            
            model.addAttribute("enrollmentCountData", enrollmentCountData);

        return "lifeedu/edu/mainPage"; 
    }


    
    // @RequestMapping("education")
    // public String education() {
    //     return "lifeedu/edu/mainPage"; 
    // }

    // @RequestMapping("education")
    // public String education() {
    //     return "lifeedu/edu/mainPage"; 
    // }

    // @RequestMapping("education")
    // public String education() {
    //     return "lifeedu/edu/mainPage"; 
    // }
}
