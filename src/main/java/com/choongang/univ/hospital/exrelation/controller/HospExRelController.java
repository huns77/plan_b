package com.choongang.univ.hospital.exrelation.controller;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller
@RequiredArgsConstructor
@RequestMapping("exRelation/hospital/")
public class HospExRelController {

//    @RequestMapping("home")
//    public String home() {
//        return "/hospital/exrelation/exRelationHome";
//    }

    @RequestMapping("treat")
    public String treat() {
        return "/hospital/exrelation/exRelationTreat";
    }
}
