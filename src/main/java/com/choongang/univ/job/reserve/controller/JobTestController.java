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

    @RequestMapping("3333")
    public String test3(){

        return  "job/copy/jobStudentCopyReal";
    }


    @RequestMapping("kkk")
    public String kkk(){
        return "job/reserve/test/adminTest";
    }

    @RequestMapping("0701")
    public String test0701(){
        return "job/reserve/test/0701test";
    }

    @RequestMapping("success")
    public String success(){

        return "job/reserve/test/success";
    }
}
