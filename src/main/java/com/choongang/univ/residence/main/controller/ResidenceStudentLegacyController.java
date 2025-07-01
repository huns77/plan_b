package com.choongang.univ.residence.main.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.choongang.univ.kakao.pay.dto.KakaoPayApproveResponseDto;
import com.choongang.univ.kakao.pay.dto.KakaoPayReadyResponseDto;
import com.choongang.univ.portal.dto.StudentDto;
import com.choongang.univ.residence.main.dto.*;
import com.choongang.univ.residence.main.service.ResidenceArticleServiceImpl;
import com.choongang.univ.residence.main.service.ResidenceFacilityServiceImpl;
import com.choongang.univ.residence.main.service.ResidencePaymentServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.residence.main.service.ResidenceStudentServiceImpl;


@Controller
@RequestMapping("residence/student")
public class ResidenceStudentLegacyController {

    @Autowired
    private ResidenceStudentServiceImpl residenceStudentService;

    @Autowired
    private ResidenceFacilityServiceImpl facilityService;

    @Autowired
    private ResidenceArticleServiceImpl articleService;

    @Autowired
    private ResidencePaymentServiceImpl paymentService;

    @RequestMapping("residenceStudentMyPage")
    public String residenceStudentmyPage(HttpSession session, Model model, HttpServletRequest request) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");

        model.addAttribute("student", student);

        if (student != null) {
            Map<String, Object> studentInfo = residenceStudentService.getStudentMyPageInfo(student.getId());
            model.addAttribute("studentInfo", studentInfo);
        }

        model.addAttribute("currentUri", request.getRequestURI());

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
            if (gender.contains("M") & gender.contains("F")) {
                dto.setGenderDisplay("남학생과 여학생");
            } else if (gender.contains("M")) {
                dto.setGenderDisplay("남학생");
            } else if (gender.contains("F")) {
                dto.setGenderDisplay("여학생");
            }

            dto.setTotalStudentByBuilding(totalStudentByBuilding);
            totalList.add(dto);
        }

        List<ResidenceRoomTypeDto> roomTypeList = facilityService.getRoomTypes();

        ResidenceRoomTypeDto room2 = roomTypeList.get(3);
        ResidenceRoomTypeDto room3 = roomTypeList.get(4);
        ResidenceRoomTypeDto room4 = roomTypeList.get(5);


        // Room 2
        String content2 = room2.getRoomContent();
        String size2 = room2.getRoomSize();
        model.addAttribute("content2", content2);
        model.addAttribute("size2", size2);

        // Room 3
        String content3 = room3.getRoomContent();
        String size3 = room3.getRoomSize();
        model.addAttribute("content3", content3);
        model.addAttribute("size3", size3);

        // Room 4
        String content4 = room4.getRoomContent();
        String size4 = room4.getRoomSize();
        model.addAttribute("content4", content4);
        model.addAttribute("size4", size4);

        model.addAttribute("buildingList", buildingList);
        model.addAttribute("totalList", totalList);
        model.addAttribute("selectedId", buildingId);

        return "residence/student/residenceStudentReadBuildingPage";
    }

    @RequestMapping("residenceStudentReadRoomPage")
    public String residenceStudentReadRoomPage(Model model) {

        List<ResidenceRoomTypeDto> roomTypeList = facilityService.getRoomTypes();

        ResidenceRoomTypeDto room2 = roomTypeList.get(3);
        ResidenceRoomTypeDto room3 = roomTypeList.get(4);
        ResidenceRoomTypeDto room4 = roomTypeList.get(5);


        // Room 2
        String content2 = room2.getRoomContent();
        String size2 = room2.getRoomSize();
        String pyeong1 = String.format("%.1f", Double.parseDouble(size2) / 3.30579);
        model.addAttribute("content2", content2);
        model.addAttribute("size2", size2);
        model.addAttribute("pyeong1", pyeong1);


        // Room 3
        String content3 = room3.getRoomContent();
        String size3 = room3.getRoomSize();
        String pyeong2 = String.format("%.1f", Double.parseDouble(size2) / 3.30579);

        model.addAttribute("content3", content3);
        model.addAttribute("size3", size3);
        model.addAttribute("pyeong2", pyeong2);


        // Room 4
        String content4 = room4.getRoomContent();
        String size4 = room4.getRoomSize();
        String pyeong3 = String.format("%.1f", Double.parseDouble(size3) / 3.30579);

        model.addAttribute("content4", content4);
        model.addAttribute("size4", size4);
        model.addAttribute("pyeong3", pyeong3);

        return "residence/student/residenceStudentReadRoomPage";
    }

    @RequestMapping("residenceStudentReadSpacePage")
    public String residenceStudentReadSpacePage(Model model) {

        List<ResidenceSpaceDto> spaceList = facilityService.findAllSpaces();

        for (ResidenceSpaceDto space : spaceList) {
            int id = space.getId();
            space.setImagePath("/residence/student/space" + id + ".jpg");
        }

        model.addAttribute("spaceList", spaceList);
        return "residence/student/residenceStudentReadSpacePage";
    }


    @RequestMapping("residenceStudentReadArticlePage")
    public String residenceStudentReadArticlePage(Model model, @RequestParam("id") int id) {

        ResidenceArticleDto residenceArticleDto = articleService.getArticleByCategoryId(id);

        if (residenceArticleDto != null) {
            String content = residenceArticleDto.getContent();
            int categoryId = residenceArticleDto.getCategoryId();

            Map<Integer, String> categoryMap = articleService.categoryMap;

            String category = categoryMap.get(categoryId);

            model.addAttribute("category", category);
            model.addAttribute("content", content);
        }

        return "residence/student/residenceStudentReadArticlePage";
    }

    @RequestMapping("residenceStudentApplicationPage")
    public String residenceStudentApplicationPage(HttpSession session, Model model) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");

        if (student == null) {
            return "residence/student/residenceStudentErrorPage";
        }

        List<Map<String, Object>> recruits = residenceStudentService.getRoomRecruits(student.getId());

        model.addAttribute("student", student);
        model.addAttribute("recruits", recruits);

        return "residence/student/residenceStudentApplicationPage";
    }

    @RequestMapping("residenceStudentApplicationProcess")
    public String residenceStudentApplicationProcess(
            HttpSession session,
            @ModelAttribute ResidenceApplicationDto residenceApplicationDto) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");

        if (student == null) {
            return "residence/student/residenceStudentErrorPage";
        }

        residenceApplicationDto.setStudentId(student.getId());
        residenceStudentService.createApplication(residenceApplicationDto);

        return "redirect:/residence/student/residenceStudentMyPage";
    }

    @RequestMapping("residenceStudentCancelApplicationPage")
    public String residenceStudentApplicationCancelPage(HttpSession session, Model model) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");

        if (student == null) {
            return "residence/student/residenceStudentErrorPage";
        }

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

    @RequestMapping("residenceStudentPaymentPage")
    public String residenceStudentPaymentPage(HttpSession session, Model model) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");

        if (student == null) {
            return "residence/student/residenceStudentErrorPage";
        }

        Map<String, Object> payable = residenceStudentService.getRecentPayableApplication(student.getId());

        model.addAttribute("payable", payable);

        return "residence/student/residenceStudentPaymentPage";
    }

    @RequestMapping("residenceStudentPaymentProcess")
    public String residenceStudentPaymentProcess(@RequestParam("applicationId") int applicationId) {
        KakaoPayReadyResponseDto response = paymentService.kakaoPayReadyProcess(applicationId);

        return "redirect:" + response.getNext_redirect_pc_url();
    }

    @RequestMapping("residenceStudentPaymentApproveProcess")
    public String residenceStudentPaymentApproveProcess(
            @RequestParam("applicationId") int applicationId,
            @RequestParam("pg_token") String pgToken) {

        KakaoPayApproveResponseDto response = paymentService.kakaoPayApproveProcess(applicationId, pgToken);

        if (response == null) {
            return "residence/student/residenceStudentErrorPage";
        }

        return "residence/student/residenceStudentPaymentSuccessPage";
    }

    @RequestMapping("residenceStudentPaymentProcessCancelPage")
    public String residenceStudentPaymentProcessCancel() {
        return "residence/student/residenceStudentPaymentCancelPage";
    }

    @RequestMapping("residenceStudentPaymentProcessFailPage")
    public String residenceStudentPaymentProcessFail() {
        return "residence/student/residenceStudentPaymentFailPage";
    }
}
