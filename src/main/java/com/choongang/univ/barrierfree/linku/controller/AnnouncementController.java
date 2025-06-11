package com.choongang.univ.barrierfree.linku.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("barrierFree/linku")
public class AnnouncementController {

    @RequestMapping("announcementPage")
    public String announcementPage() {

        return "barrierFree/linku/announcementPage";
    }

}
