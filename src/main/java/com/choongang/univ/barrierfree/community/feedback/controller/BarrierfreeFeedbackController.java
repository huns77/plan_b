package com.choongang.univ.barrierfree.community.feedback.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("barrierFree")
public class BarrierfreeFeedbackController {

    @RequestMapping("community/feedback")
    public String feedback() {

        return "";
    }

}
