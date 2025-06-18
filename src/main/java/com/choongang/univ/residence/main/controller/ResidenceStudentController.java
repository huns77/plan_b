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
    public String residenceStudentReadBuildingPage(Model model, @RequestParam("id") int buildingId) {
    List<ResidenceBuildingDto> buildingList = residenceStudentService.getBuildings();
    List<ResidenceRoomByBuildingDto> totalList = new ArrayList<>();

    for (ResidenceBuildingDto building : buildingList) {
        int currentBuildingId = building.getId();
        List<ResidenceRoomDto> roomList = residenceStudentService.getAllRoomsByBuildingId(currentBuildingId);
        int totalStudentByBuilding = 0;
        String gender = "";
        
        ResidenceRoomByBuildingDto dto = new ResidenceRoomByBuildingDto();
        dto.setBuildingId(currentBuildingId);
        for (ResidenceRoomDto room : roomList) {
            if (room.getRoomTypeId() == 2) {
                totalStudentByBuilding += 1;
                gender = gender.concat("M");
            } else if (room.getRoomTypeId() == 3) {
                totalStudentByBuilding += 2;
                gender = gender.concat("M");
            } else if (room.getRoomTypeId() == 4) {
                totalStudentByBuilding += 4;
                gender = gender.concat("M");
            } else if (room.getRoomTypeId() == 5) {
                totalStudentByBuilding += 1;
                gender = gender.concat("F");
            } else if (room.getRoomTypeId() == 6) {
                totalStudentByBuilding += 2;
                gender = gender.concat("F");
            } else if (room.getRoomTypeId() == 7) {
                totalStudentByBuilding += 4;
                gender = gender.concat("F");
            }
        }
        if(gender.contains("M") & gender.contains("F")){
            dto.setGenderDisplay("남/여");
        } else if(gender.contains("M")) {
            dto.setGenderDisplay("남");
        } else if(gender.contains("F")) {
            dto.setGenderDisplay("여");
        }


        dto.setTotalStudentByBuilding(totalStudentByBuilding);
        totalList.add(dto);
    }

    model.addAttribute("buildingList", buildingList);
    model.addAttribute("totalList", totalList);
    model.addAttribute("selectedId", buildingId); 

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
