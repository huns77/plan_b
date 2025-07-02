package com.choongang.univ.hospital.exrelation.controller;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller
@RequiredArgsConstructor
@RequestMapping("exRelation/hospital/")
public class HospExRelController {

//    @RequestMapping("home")
//    public String home() {
//        return "/hospital/exrelation/exRelationHome";
//    }

    @RequestMapping("treat")
    public String treatPage() {
        return "hospital/exrelation/exRelationTreat";
    }

    @RequestMapping("reservation")
    public String reservationPage() {
        return "hospital/exrelation/exRelationReservation";
    }

    @RequestMapping("billing")
    public String billingPage() {
        return "hospital/exrelation/exRelationBilling";
    }

    @RequestMapping("reservationCheck")
    public String reservationCheck() {
        return "hospital/exrelation/exRelationReservationCheck";
    }

    @RequestMapping("statistic")
    public String statistic() {
        return "hospital/exrelation/exRelationStatistic";
    }

}
