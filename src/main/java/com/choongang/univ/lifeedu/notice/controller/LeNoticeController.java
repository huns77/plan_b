package com.choongang.univ.lifeedu.notice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.lifeedu.notice.service.LeNoticeService;

@Controller
@RequestMapping("exRelation/lifeEduStudent")
public class LeNoticeController {

    @Autowired
    private LeNoticeService leNoticeService;

    @RequestMapping("notice")
    public String notice() {
        return "lifeedu/notice/noticePage";
    }
}
