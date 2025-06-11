package com.choongang.univ.residence.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("admin/residence/manage")
public class ResidenceManageController {

    @RequestMapping("")
    public String mainPage() {
        return "residence/manage/mainPage";
    }

    @RequestMapping("/buildings")
    public String buildingsPage() {
        return "residence/manage/buildingPage";
    }

    @RequestMapping("/rooms")
    public String roomsPage() {
        return "residence/manage/roomPage";
    }

    @RequestMapping("/schedules")
    public String schedulesPage() {
        return "residence/manage/schedulePage";
    }

    @RequestMapping("/roomApplications")
    public String roomApplicationsPage() {
        return "residence/manage/roomApplicationPage";
    }

    @RequestMapping("/applications")
    public String applicationsPage() {
        return "residence/manage/applicationPage";
    }

    @RequestMapping("/admissions")
    public String admissionsPage() {
        return "residence/manage/admissionPage";
    }

    @RequestMapping("/roomAssignments")
    public String roomAssignmentsPage() {
        return "residence/manage/assignRoomPage";
    }

    @RequestMapping("/roomAssignmentsStatus")
    public String roomAssignmentsStatusPage() {
        return "residence/manage/assignRoomStatusPage";
    }

    @RequestMapping("/payments")
    public String paymentsPage() {
        return "residence/manage/paymentPage";
    }

    @RequestMapping("/cancelApplication")
    public String cancelApplicationPage() {
        return "residence/manage/cancelApplicationPage";
    }
}