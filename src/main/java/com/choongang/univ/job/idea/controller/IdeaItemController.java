package com.choongang.univ.job.idea.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("job/idea")
@Controller
public class IdeaItemController {
    // 아이디어 항목을 등록하는 페이지로 이동
    @RequestMapping("ideaMainPage")
    public String ideaMainPage() {
        return "job/idea/ideaMainPage";
    }
}


