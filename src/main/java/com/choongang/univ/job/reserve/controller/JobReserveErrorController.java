package com.choongang.univ.job.reserve.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("job/reserve/err")
public class JobReserveErrorController {

    @RequestMapping("noRoomPage")
    public String noRoomPage(){
        return "job/reserve/err/noRoomPage";    
    }

}
