package com.choongang.univ.job.reserve.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class JobTestController {

    @RequestMapping("test222")
    public String test(){
        return "job/reserve/test/jobMainTest";
    }

    @RequestMapping("test3333")
    public String test2(){

        return  "job/reserve/test/mainmainTest";
    }
}
