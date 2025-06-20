package com.choongang.univ.barrierfree.rental.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalMyPenaltyHistoryDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalMyRentalHistoryDto;
import com.choongang.univ.barrierfree.rental.service.BarrierfreeRentalServiceImpl;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("barrierFree")
public class BarrierfreeRentalController {

    @Autowired
    private BarrierfreeRentalServiceImpl barrierfreeRentalService;


    // 모든 기기 보유 현황 - 로그인 필요없음
    @RequestMapping("showPresentPossession")
    public String showPresentPossession(org.springframework.ui.Model model) {
        List<Map<String, Object>> groupedList = barrierfreeRentalService.getGroupedEquipmentListByCategory();
        model.addAttribute("groupedList", groupedList);
        return "barrierFree/rental/showPresentPossession"; // html 파일
    }

    
    // 기기 대여 메인페이지 - 로그인 필요
    @RequestMapping("everyListForRental")
    public String everyListForRental(HttpSession session) {
        BfRegisterDisabilityStudentDto studentDto = (BfRegisterDisabilityStudentDto) session
                .getAttribute("bfRegisterDisabilityStudentDto");


        if (studentDto == null) {
            // return "redirect:/portal/studentLoginPage";
            return "redirect:/portal/studentLoginPage?redirectUrl=/barrierFree/everyListForRental";

        }

        return "barrierFree/rental/everyListForRental";
    }

    // 기기(카테고리)별 페이지
    @RequestMapping("categoryDetail")
    public String categoryDetail(HttpSession session, @RequestParam("categoryId") int categoryId, Model model) {

        BfRegisterDisabilityStudentDto studentDto = (BfRegisterDisabilityStudentDto) session
                .getAttribute("bfRegisterDisabilityStudentDto");


        if (studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/barrierFree/categoryDetail";
        }

        List<Map<String, Object>> equipmentList = barrierfreeRentalService.findByCategoryId(categoryId);
        model.addAttribute("equipmentList", equipmentList);
        System.out.println(equipmentList);
        return "barrierFree/rental/categoryDetail";
    }

    // 특정 기기의 상세 내역 보기
    @RequestMapping("rental/detailAndRequest")
    public String detailAndRequest(HttpSession session, @RequestParam("equipment_id") int equipmentId, Model model) {

        BfRegisterDisabilityStudentDto studentDto = (BfRegisterDisabilityStudentDto) session
                .getAttribute("bfRegisterDisabilityStudentDto");


        if (studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/barrierFree/detailAndRequest";
            
        }

        Map<String, Object> equipment = barrierfreeRentalService.getDetailByEquipmentId(equipmentId);
        List<Map<String, Object>> reviewList = barrierfreeRentalService.getReviewListByEquipmentId(equipmentId);

        model.addAttribute("equipment", equipment);
        model.addAttribute("reviewList", reviewList);

        return "barrierFree/rental/detailAndRequest?redirectUrl=/barrierFree/categoryDetail";
    }

    @PostMapping("/rentalRequestProcess")
    public String requestRentalProcess(HttpSession session, @RequestParam("equipmentId") int equipmentId) {

        BfRegisterDisabilityStudentDto studentDto = (BfRegisterDisabilityStudentDto) session
                .getAttribute("bfRegisterDisabilityStudentDto");


        if (studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/barrierFree/categoryDetail";
        }

        int studentId = studentDto.getId();

        barrierfreeRentalService.insertRentalRecord(equipmentId, studentId);

        // 나중에 모달 띄우고 싶으면 리다이렉트 후 param으로 띄우기
        return "redirect:/barrierFree/myRental";
    }


    

    @RequestMapping("myRental")
    public String myRental(HttpSession session, Model model, @ModelAttribute("reviewSuccess") String reviewSuccess) {

        BfRegisterDisabilityStudentDto studentDto = (BfRegisterDisabilityStudentDto) session
                .getAttribute("bfRegisterDisabilityStudentDto");


        if (studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/barrierFree/myRental";
        }

        // 일반적인 학생 등록번호
        int studentId = studentDto.getId();

        List<BfRentalMyRentalHistoryDto> rentalList = barrierfreeRentalService.getMyRentalList(studentId);
        List<BfRentalMyPenaltyHistoryDto> penaltyList = barrierfreeRentalService.getMyPenaltyList(studentId);

        model.addAttribute("rentalList", rentalList);
        model.addAttribute("penaltyList", penaltyList);
        System.out.println(rentalList);
        System.out.println(penaltyList);

        return "barrierFree/rental/myRental";
    }

    @PostMapping("/review/writeProcess")
    public String insertReview(
                            HttpSession session,
                            @RequestParam("rentalId") int rentalId,
                            @RequestParam("content") String content,
                            @RequestParam("rate") int rate,
                            RedirectAttributes redirectAttributes) {

        BfRegisterDisabilityStudentDto studentDto = (BfRegisterDisabilityStudentDto) session
                .getAttribute("bfRegisterDisabilityStudentDto");


        if (studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/barrierFree/myRental";
        }


        barrierfreeRentalService.insertReview(rentalId, content, rate);
        // 여기서 플래시 속성으로 성공 메시지 전달
        redirectAttributes.addFlashAttribute("reviewSuccess", true);

        return "redirect:/barrierFree/myRental?redirectUrl=/barrierFree/categoryDetail";
    }

    @RequestMapping("/testUI")
    public String showTestUI() {
        return "barrierFree/rental/testUI";
    }

        @RequestMapping("/testUI2")
    public String showTestUI2() {
        return "barrierFree/rental/testUI2";
    }


}
