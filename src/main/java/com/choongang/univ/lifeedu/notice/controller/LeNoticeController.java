package com.choongang.univ.lifeedu.notice.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("exRelation/lifeEduStudent")
public class LeNoticeController {

    @RequestMapping("notice")
    public String notice() {
        return "lifeedu/notice/noticePage";
    }
}
