package com.choongang.univ.barrierfree.linku.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/barrierFree")
public class AdminController {

    @RequestMapping("linkuStudentManagement")
    public String linkuStudentManagement() {

        return "barrierFree/linku/admin/linkuStudentManagement";
    }

    @RequestMapping("linkuNoticeRegistration")
    public String linkuNoticeRegistration() {

        return "barrierFree/linku/admin/linkuNoticeRegistration";
    }

    @RequestMapping("linkuNoticeRegistrationProcess")
    public String linkuNoticeRegistrationProcess() {

        return "redirect:/admin/barrierFree";
    }

    @RequestMapping("linkuProgramRegistration")
    public String linkuProgramRegistration() {

        return "barrierFree/linku/admin/linkuProgramRegistration";
    }

}
