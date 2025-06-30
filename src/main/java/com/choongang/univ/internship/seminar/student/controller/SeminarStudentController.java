package com.choongang.univ.internship.seminar.student.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("internship/seminar/student")
public class SeminarStudentController {


    @RequestMapping("seminarListStudent")
    public String seminarListStudent(){
        return "internship/seminar/student/seminarListStudent";
    }
    
    @RequestMapping("seminarApplicationStudent")
    public String seminarApplicationStudent(){
        return "internship/seminar/student/seminarApplicationStudent";
    }
    @RequestMapping("seminarHistoryStudent")
    public String seminarHistoryStudent(){
        return "internship/seminar/student/seminarHistoryStudent";
    }
    @RequestMapping("seminarNotificationStudent")
    public String seminarNotificationStudent(){
        return "internship/seminar/student/seminarNotificationStudent";
    }
    @RequestMapping("seminarDetailStudent")
    public String seminarDetailStudent(){
        return "internship/seminar/student/seminarDetailStudent";
    }
}
