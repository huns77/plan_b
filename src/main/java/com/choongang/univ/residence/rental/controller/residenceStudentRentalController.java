package com.choongang.univ.residence.rental.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.portal.dto.StudentDto;
import com.choongang.univ.residence.main.dto.ResidenceStudentDto;
import com.choongang.univ.residence.rental.dto.residencePointLogDTO;
import com.choongang.univ.residence.rental.service.residenceRentalService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("residence/student/rental")
public class residenceStudentRentalController {
    @Autowired
    private residenceRentalService rentalService;

    @RequestMapping("studentRentalMainPage")
    public String studentRentalMainPage(Model model, HttpServletRequest request){
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/studentRentalMainPage";
    }

    @RequestMapping("detailedItemPage")
    public String detailedItemPage(@RequestParam("itemId")int itemId, Model model, HttpServletRequest request){
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/detailedItemPage";
    }

    @RequestMapping("itemCategoryPage")
    public String stCateRentalItemList(Model model, HttpServletRequest request){
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/itemCategoryPage";
    }
    @RequestMapping("myPage")
    public String myPage(Model model, HttpServletRequest request){
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/myPage";
    }
    // 카카오페이 결제 후 마이페이지 
    @RequestMapping("pointChargeSuccess")
    public String pointChargeSuccess(Model model, HttpServletRequest request, HttpSession session){
        model.addAttribute("currentUri", request.getRequestURI());

        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto != null){
            int studentId = studentDto.getId();
            ResidenceStudentDto residenceStudentDto = rentalService.getResidenceStudentDtoByStId(studentId);
            if(residenceStudentDto != null){
               int resiStuId = residenceStudentDto.getId();
               residencePointLogDTO pointLogDTO = new residencePointLogDTO();
               pointLogDTO.setAmount(500);
               pointLogDTO.setResidenceStudentId(resiStuId);
               pointLogDTO.setReason("카카오페이 충전");
               rentalService.createNewRentalPointLog(pointLogDTO);
            }
        }

        return "redirect:/residence/student/rental/myPage?charge=success";

    }
    @RequestMapping("myBookmark")
    public String myBookmark(Model model, HttpServletRequest request){
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/myBookmark";
    }
    @RequestMapping("return")
    public String returnRentalItem(Model model, HttpServletRequest request){
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/returnRentalItem";
    }
}
