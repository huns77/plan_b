package com.choongang.univ.barrierfree.consult.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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

    @RequestMapping("counselorDetailPage")
    public String counselorDetailPage(Model model, @RequestParam("id") int id) {
        Map<String, Object> counselorData = consultStudentService.getCounselor(id);

        model.addAttribute("counselorData", counselorData);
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
            return "redirect:/portal/studentLoginPage";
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
            return "redirect:/portal/studentLoginPage";
        }

        // 여기 수정
        List<Map<String, Object>> reservationList = consultStudentService
                .getReservationListByStudentId(studentDto.getId());

        model.addAttribute("reservationList", reservationList); // 키 이름도 맞게 바꾸기
        System.out.println(reservationList);

        return "barrierFree/consult/student/reservationStatusPage";
    }

    @RequestMapping("reservationSucess")
    public String reservationSucesss() {
        return "barrierFree/consult/student/reservationSucess";
    }
}
