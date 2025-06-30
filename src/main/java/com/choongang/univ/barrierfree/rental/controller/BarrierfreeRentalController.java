package com.choongang.univ.barrierfree.rental.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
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
        return "barrierfree/rental/showPresentPossession"; // html 파일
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

        return "barrierfree/rental/everyListForRental";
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
        return "barrierfree/rental/categoryDetail";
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

        return "barrierfree/rental/detailAndRequest";
    }

    // @PostMapping("/rentalRequestProcess")
    // public String requestRentalProcess(HttpSession session, @RequestParam("equipmentId") int equipmentId) {

    //     BfRegisterDisabilityStudentDto studentDto = (BfRegisterDisabilityStudentDto) session
    //             .getAttribute("bfRegisterDisabilityStudentDto");


    //     if (studentDto == null) {
    //         return "redirect:/portal/studentLoginPage?redirectUrl=/barrierFree/categoryDetail";
    //     }

    //     int studentId = studentDto.getId();

    //     barrierfreeRentalService.insertRentalRecord(equipmentId, studentId);

    //     return "redirect:/barrierFree/myRental";
    // }


    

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

        return "barrierfree/rental/myRental";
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

        return "redirect:/?redirectUrl=/barrierfree/categoryDetail";
    }

    @RequestMapping("/testUI")
    public String showTestUI() {
        return "barrierfree/rental/testUI";
    }

        @RequestMapping("/testUI2")
    public String showTestUI2() {
        return "barrierfree/rental/testUI2";
    }




    


    // ✅ 결제 성공 처리 - 이 메서드를 다음과 같이 수정합니다.
    @GetMapping("/rental/success") // ✅ 이 메서드는 /barrierFree/rental/success URL을 처리합니다.
    public String kakaoPaySuccess(@RequestParam("pg_token") String pgToken, HttpSession session, Model model) {
        String tid = (String) session.getAttribute("tid");

        if (tid == null) {
            // TID가 없는 경우, 에러 메시지를 모델에 담아 실패 페이지로 포워드
            model.addAttribute("error", "결제 준비가 선행되지 않았습니다.");
            return "barrierfree/payDeposit/donationMain"; // 실제 실패/에러 페이지 경로로 변경
        }

        try {
            // 1. 카카오페이 결제 승인 요청
            // 이 호출이 성공하면 (예외가 발생하지 않으면), 결제 처리는 완료된 것입니다.
            // 이 메서드에서 Map을 반환하더라도, 여기서는 직접 사용하지 않을 수 있습니다.
            // 다만, paySuccess.html에서 result 객체를 사용한다면 model에 추가하는 것이 맞습니다.
            Map<String, Object> approveResponse = barrierfreeRentalService.kakaoPayApprove(tid, pgToken);
            // 필요한 경우 approveResponse에서 추가 데이터를 추출하여 모델에 추가할 수 있습니다.
            // model.addAttribute("result", approveResponse); // 필요한 경우 주석 해제

            // 2. 대여 기록 저장
            BfRegisterDisabilityStudentDto studentDto = (BfRegisterDisabilityStudentDto) session.getAttribute("bfRegisterDisabilityStudentDto");
            Integer equipmentId = (Integer) session.getAttribute("selectedEquipmentId");

            // 로그 출력 (디버깅용)
            System.out.println("✅ kakaoPaySuccess 진입");
            System.out.println("📦 TID: " + tid);
            System.out.println("📦 EquipmentID: " + equipmentId);
            System.out.println("📦 Student: " + (studentDto != null ? studentDto.getId() : "null"));

            if (studentDto == null || equipmentId == null) {
                System.out.println("❌ 세션 정보 없음: student=" + studentDto + ", equipmentId=" + equipmentId);
                model.addAttribute("error", "학생 또는 장비 정보가 세션에 없습니다.");
                return "barrierfree/payDeposit/donationMain"; // 정보 누락 시 실패/에러 페이지로 포워드
            }

            int studentId = studentDto.getId();
            System.out.println("🤖 대여신청 시도: equipmentId=" + equipmentId + ", studentId=" + studentId);
            barrierfreeRentalService.insertRentalRecord(equipmentId, studentId); // 대여 처리 완료

            // 모든 처리가 성공했으니, Thymeleaf 템플릿을 직접 렌더링
            System.out.println("✅ 결제 및 대여 신청 완료. 성공 페이지를 렌더링합니다.");
            // 이 경로는 src/main/resources/templates/barrierfree/rental/paySuccess.html 파일을 가리킵니다.
            return "barrierfree/rental/paySuccess"; // ✨✨✨ 이 부분이 최종 성공 페이지입니다! ✨✨✨

        } catch (Exception e) {
            System.err.println("❌ 서버 오류 발생 (kakaoPaySuccess): " + e.getMessage());
            e.printStackTrace(); // 자세한 오류 스택 트레이스 출력
            model.addAttribute("error", "결제 및 대여 처리 중 오류 발생: " + e.getMessage());
            return "barrierfree/payDeposit/donationMain"; // 오류 발생 시 실패/에러 페이지로 포워드
        }
    }
}
