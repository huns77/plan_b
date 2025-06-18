package com.choongang.univ.residence.main.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.choongang.univ.portal.dto.StudentDto;
import com.choongang.univ.residence.main.dto.ResidenceApplicationCancelDto;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.residence.main.dto.ResidenceApplicationDto;
import com.choongang.univ.residence.main.dto.ResidenceBuildingDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomByBuildingDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomDto;
import com.choongang.univ.residence.main.dto.ResidenceSpaceDto;
import com.choongang.univ.residence.main.service.ResidenceStudentServiceImpl;
import com.choongang.univ.residence.main.service.ResidenceManageServiceImpl;


@Controller
@RequestMapping("residence/student")
public class ResidenceStudentController {

    @Autowired
    private ResidenceStudentServiceImpl residenceStudentService;

    @Autowired
    private ResidenceManageServiceImpl residenceManageServiceImpl;


    @RequestMapping("residenceStudentMyPage")
    public String residenceStudentmyPage(HttpSession session, Model model) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");

        model.addAttribute("student", student);

        return "residence/student/residenceStudentMyPage";
    }

    @RequestMapping("residenceStudentReadBuildingPage")
    public String residenceStudentReadBuildingPage(Model model) {

        List<ResidenceBuildingDto> buildingList = residenceStudentService.getBuildings();

        for(ResidenceBuildingDto building : buildingList){
            int buildingId = building.getId();
            List<ResidenceRoomDto> roomList = residenceStudentService.getAllRoomsByBuildingId(buildingId);
            int totalStudentByBuilding = 0;
            List<ResidenceRoomByBuildingDto> totalList = new ArrayList<>();


            ResidenceRoomByBuildingDto residenceRoomByBuildingDto = new ResidenceRoomByBuildingDto();
            residenceRoomByBuildingDto.setBuildingId(buildingId);
            for(ResidenceRoomDto room : roomList){
                if(room.getRoomTypeId() == 2 | room.getRoomTypeId() == 5){
                    totalStudentByBuilding += 1;
                }
                if(room.getRoomTypeId() == 3 | room.getRoomTypeId() == 6){
                    totalStudentByBuilding += 2;
                }
                if(room.getRoomTypeId() == 4 | room.getRoomTypeId() == 7){
                    totalStudentByBuilding += 4;
                }
                
            } 
            residenceRoomByBuildingDto.setTotalStudentByBuilding(totalStudentByBuilding);

            totalList.add(residenceRoomByBuildingDto);
        }
        
        model.addAttribute("buildingList", buildingList);


        return "residence/student/residenceStudentReadBuildingPage";
    }

    @RequestMapping("residenceStudentReadRoomPage")
    public String residenceStudentReadRoomPage() {

        return "residence/student/residenceStudentReadRoomPage";
    }

    @RequestMapping("residenceStudentReadSpacePage")
    public String residenceStudentReadSpacePage(Model model) {
        List<ResidenceSpaceDto> spaceList = residenceStudentService.getSpaces();

        // 더미뭐시기
        ResidenceSpaceDto Dummy = new ResidenceSpaceDto();
        Dummy.setContent("떡보끼");
        Dummy.setId(0);
        Dummy.setName("죠스떡볶이");
        Dummy.setLocation("바나나관 1층");

        spaceList.add(Dummy);

        ResidenceSpaceDto Dummy2 = new ResidenceSpaceDto();
        Dummy2.setContent("떡보끼");
        Dummy2.setId(0);
        Dummy2.setName("죠스떡볶이");
        Dummy2.setLocation("바나나관 1층");

        spaceList.add(Dummy2);


        model.addAttribute("spaceList", spaceList);
        return "residence/student/residenceStudentReadSpacePage";
    }


    @RequestMapping("residenceStudentReadArticlePage")
    public String residenceStudentReadFeePage() {

        return "residence/student/residenceStudentReadFeePage";
    }

    @RequestMapping("residenceStudentApplicationPage")
    public String residenceStudentApplicationPage(HttpSession session, Model model) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");
        List<Map<String,Object>> recruits = residenceStudentService.getRoomRecruits(student.getId());

        model.addAttribute("student", student);
        model.addAttribute("recruits", recruits);

        return "residence/student/residenceStudentApplicationPage";
    }

    @RequestMapping("residenceStudentApplicationProcess")
    public String residenceStudentApplicationProcess(@ModelAttribute ResidenceApplicationDto residenceApplicationDto) {
        residenceStudentService.createApplication(residenceApplicationDto);
        return "redirect:/residence/student/residenceStudentMyPage";
    }

    @RequestMapping("residenceStudentCancelApplicationPage")
    public String residenceStudentApplicationCancelPage(HttpSession session, Model model) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");
        List<Map<String, Object>> apps = residenceStudentService.getCancelableApplications(student.getId());

        model.addAttribute("student", student);
        model.addAttribute("apps", apps);

        return "residence/student/residenceStudentCancelApplicationPage";
    }

    @RequestMapping("residenceStudentApplicationCancelProcess")
    public String residenceStudentApplicationCancelProcess(@ModelAttribute ResidenceApplicationCancelDto applicationCancelDto) {
        residenceStudentService.doApplicationCancel(applicationCancelDto);

        return "redirect:/residence/student/residenceStudentMyPage";
    }

    @RequestMapping("residenceStudentRoomAssignmentPage")
    public String residenceStudentRoomAssignmentPage(HttpSession session, Model model) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");
        List<Map<String, Object>> assignments = residenceStudentService.getRoomAssignments(student.getId());

        model.addAttribute("assignments", assignments);

        return "residence/student/residenceStudentRoomAssignmentPage";
    }
}
