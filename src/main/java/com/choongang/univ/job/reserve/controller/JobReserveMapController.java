package com.choongang.univ.job.reserve.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("job/map")
public class JobReserveMapController {

    @RequestMapping("mapTest")
    public String mapTest(){
        return "job/reserve/test/mapTest";
    }

}
