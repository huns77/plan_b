package com.choongang.univ.residence.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.residence.main.dto.ResidenceBuildingDto;
import com.choongang.univ.residence.main.service.ResidenceStudentServiceImpl;

@Controller
@RequestMapping("residence/student")
public class ResidenceStudentController {

    @Autowired
    private ResidenceStudentServiceImpl residenceStudentService;


    @RequestMapping("residenceStudentMyPage")
    public String residenceStudentmyPage(){

        return "residence/student/residenceStudentMyPage";
    }

    @RequestMapping("residenceStudentReadBuildingPage")
    public String residenceStudentReadBuildingPage(){
        
        List<ResidenceBuildingDto> buildingList = residenceStudentService.getBuildings();

        for(ResidenceBuildingDto residenceBuildingDto : buildingList){
            residenceBuildingDto.
        }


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
