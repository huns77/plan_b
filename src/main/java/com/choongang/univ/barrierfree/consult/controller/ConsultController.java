package com.choongang.univ.barrierfree.consult.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.barrierfree.consult.dto.CounselorDto;
import com.choongang.univ.barrierfree.consult.dto.ReservationDto;
import com.choongang.univ.barrierfree.consult.service.consultServiceImpl;
import com.choongang.univ.barrierfree.consult.service.consultStudentServiceImpl;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;

import jakarta.servlet.http.HttpSession;

import org.springframework.ui.Model;

@Controller
@RequestMapping("barrierFree")
public class ConsultController {

    @Autowired
    private consultServiceImpl consultService;
    @Autowired
    private consultStudentServiceImpl consultStudentService;

    @RequestMapping("counselorListpage")
    public String counselorListpage(Model model) {
        // System.out.println(searchOption);
        // System.out.println(searchWord);
        model.addAttribute("typeList", consultService.getTypeList());
        return "barrierFree/consult/student/counselorListpage";
    }

    // @RequestMapping("counselorDetailPage")
    // public String counselorDetailPage(Model model,
    // @RequestParam("id") int id
    // // @RequestParam("counselorId") int counselorId
    // ) {
    // Map<String, Object> counselorData = consultStudentService.getCounselor(id);
    // // List<Map<String, Object>> reviews =
    // consultService.getReviewsByCounselor(counselorId);

    // model.addAttribute("counselorData", counselorData);
    // // model.addAttribute("reviews", reviews);

    // return "barrierFree/consult/student/counselorDetailPage";
    // }
    @RequestMapping("counselorDetailPage")
    public String counselorDetailPage(Model model, @RequestParam("id") int id) {
        // 상담사 정보 가져오기
        Map<String, Object> counselorData = consultStudentService.getCounselor(id);

        // 상담사 ID
        CounselorDto counselorDto = (CounselorDto) counselorData.get("counselorDto");
        int counselorId = counselorDto.getId();

        // Map 형태로 리뷰 리스트 받기 (MyBatis 쿼리 결과 그대로)
        List<Map<String, Object>> reviewList = consultService.getReviewsByCounselor(counselorId);
        for (Map<String, Object> review : reviewList) {
            System.out.println("student_name: " + review.get("student_name"));
            System.out.println("counselor_rating: " + review.get("counselor_rating"));
            System.out.println("content: " + review.get("content"));
            System.out.println("counseling_date: " + review.get("counseling_date") + " | type: "
                    + review.get("counseling_date").getClass());
        }
        model.addAttribute("counselorData", counselorData);
        model.addAttribute("reviewList", reviewList);
        System.out.println("counselorTypeDto = " + counselorData.get("counselorTypeDto"));
        return "barrierFree/consult/student/counselorDetailPage";
    }

    @RequestMapping("reservationFormPage")
    public String reservationFormPage(HttpSession session, @RequestParam("counselorId") int counselorId, Model model) {

        BfRegisterDisabilityStudentDto bfRegisterDisabilityStudentDto = (BfRegisterDisabilityStudentDto) session
                .getAttribute("bfRegisterDisabilityStudentDto");
        if (bfRegisterDisabilityStudentDto == null) {
            return "redirect:/portal/studentLoginPage";
        }
        Map<String, Object> counselorData = consultService.getCounselor(counselorId);
        model.addAttribute("counselorData", counselorData);
        return "barrierFree/consult/student/reservationFormPage";
    }

    @RequestMapping("reservationProcess")
    public String reservationProcess(HttpSession session, @ModelAttribute ReservationDto reservationDto) {
        BfRegisterDisabilityStudentDto studentDto = (BfRegisterDisabilityStudentDto) session
                .getAttribute("bfRegisterDisabilityStudentDto");

        if (studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/barrierFree/reservationProcess";
        }

        // 학생 ID를 수동으로 세팅
        reservationDto.setRegisterDisabilityStudentId(studentDto.getId());

        consultStudentService.registerReservation(reservationDto);
        System.out.println("예약 정보: " + reservationDto);

        return "barrierFree/consult/student/reservationSucess";
    }

    @RequestMapping("reservationStatusPage")
    public String reservationStatusPage(HttpSession session, Model model) {
        BfRegisterDisabilityStudentDto studentDto = (BfRegisterDisabilityStudentDto) session
                .getAttribute("bfRegisterDisabilityStudentDto");
        
        if (studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/barrierFree/reservationStatusPage";
        }

        // 여기 수정
        List<Map<String, Object>> reservationList = consultStudentService
                .getReservationListByStudentId(studentDto.getId());

        model.addAttribute("reservationList", reservationList); // 키 이름도 맞게 바꾸기
        System.out.println(reservationList);
        System.out.println("불러온 예약 개수: " + reservationList.size());
        return "barrierFree/consult/student/reservationStatusPage";
    }

    @RequestMapping("reservationSucess")
    public String reservationSucesss() {
        return "barrierFree/consult/student/reservationSucess";
    }
}
