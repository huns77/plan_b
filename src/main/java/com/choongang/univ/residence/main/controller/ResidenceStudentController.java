package com.choongang.univ.residence.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("residence/student")
public class ResidenceStudentController {

    @RequestMapping("residenceStudentMyPage")
    public String residenceStudentmyPage(){

        return "residence/student/residenceStudentMyPage";
    }

    @RequestMapping("residenceStudentReadBuildingPage")
    public String residenceStudentReadBuildingPage(){

        return "residence/student/residenceStudentReadBuildingPage";
    }

    @RequestMapping("residenceStudentReadRoomPage")
    public String residenceStudentReadRoomPage(){

        return "residence/student/residenceStudentReadRoomPage";
    }

    @RequestMapping("residenceStudentReadSpacePage")
    public String residenceStudentReadSpacePage(){

        return "residence/student/residenceStudentReadSpacePage";
    }


    @RequestMapping("residenceStudentReadArticlePage")
    public String residenceStudentReadFeePage(){

        return "residence/student/residenceStudentReadFeePage";
    }


}
