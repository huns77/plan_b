package com.choongang.univ.internship.seminar.exrelation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("internship/seminar/exrelation")
public class SeminarController {

    @RequestMapping("seminarRegister")
    public String seminarRegister(){
        return "internship/seminar/exrelation/seminarRegister";
    }
}
