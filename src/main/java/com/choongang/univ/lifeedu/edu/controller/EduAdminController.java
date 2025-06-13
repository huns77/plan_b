package com.choongang.univ.lifeedu.edu.controller;
import com.choongang.univ.lifeedu.edu.service.LeEduAdminServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;

@Controller
@RequestMapping("exRelation/lifeEduStudent/admin")
public class EduAdminController {

    private final LeEduAdminServiceImpl leEduAdminServiceImpl;

    EduAdminController(LeEduAdminServiceImpl leEduAdminServiceImpl) {
        this.leEduAdminServiceImpl = leEduAdminServiceImpl;
    }

    @RequestMapping("registerLecture")
    public String registerLecture() {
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

    // 학생 등록
    @RequestMapping("registerStudentProcess")
    public String registerStudentProcess(
        @RequestBody LeStudentDto student,
        RedirectAttributes redirectAttributes
    ) {
        String studentAccountName = leEduAdminServiceImpl.registerStudent(student);
        redirectAttributes.addFlashAttribute("accountName", studentAccountName);
        return "redirect:/lifeedu/edu/admin/registerStudent";
    }

    // 강사 등록
    @RequestMapping("registerInstructorProcess")
    public String registerInstructorProcess(
        @ModelAttribute LeLecturerDto lecturer
    ) {
        return "redirect:/lifeedu/edu/admin/registerInstructor";
    }
}
