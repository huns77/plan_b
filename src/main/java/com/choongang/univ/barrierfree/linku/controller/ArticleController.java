package com.choongang.univ.barrierfree.linku.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("barrierfree/linku")
public class ArticleController {

    @RequestMapping("mainBoard")
    public String mainBoard() {
        return "barrierfree/linku/mainBoard";
    }
}
