package com.choongang.univ.lifeedu.edu.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.portal.dto.AdministrationDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("lifeEdu/admin")
public class EduAdminController {

    @ModelAttribute
    public void addAdminInfoToModel(Model model, HttpSession session) {
        AdministrationDto admin = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (admin != null) {
            model.addAttribute("adminName", admin.getName());
            model.addAttribute("adminProfile", admin.getIdPhotoLoc());
            model.addAttribute("session", session);
        }
    }

    @RequestMapping("registerLecture")
    public String registerLecture(Model model) {
        model.addAttribute("student", new LeStudentDto());
        return "lifeedu/edu/admin/registerLecture";
    }

    @GetMapping("registerStudent")
    public String showRegisterStudentForm(Model model) {
        model.addAttribute("student", new LeStudentDto());
        return "lifeedu/edu/admin/registerStudent";
    }

    @GetMapping("registerInstructor")
    public String registerInstructor(Model model) {
        model.addAttribute("lecturer", new LeLecturerDto());
        return "lifeedu/edu/admin/registerInstructor";
    }

    @RequestMapping("registerLectureEvaluation")
    public String registerLectureEvaluation() {
        return "lifeedu/edu/admin/registerLectureEvaluation";
    }
    
    @RequestMapping("managePayment")
    public String managePayment() {
        return "lifeedu/edu/admin/managePayment";
    }

    @RequestMapping("manageRefund")
    public String manageRefund() {
        return "lifeedu/edu/admin/manageRefund";
    }

    @GetMapping("logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/portal/adminLoginPage";
    }

    @GetMapping("home")
    public String home() {
        return "lifeedu/lifeEduAdminPage";
    }

}
