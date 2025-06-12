package com.choongang.univ.internship.seminar.exrelation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("internship/seminar/admin")
public class SeminarAdminController {

    @RequestMapping("seminarApprovalPage")
    public String seminarApprovalPage(){
        return "internship/seminar/admin/seminarApprovalList";
    }
    @RequestMapping("seminarRoomPage")
    public String seminarRoomPage(){
        return "internship/seminar/admin/seminarRoomList";
    }
}
