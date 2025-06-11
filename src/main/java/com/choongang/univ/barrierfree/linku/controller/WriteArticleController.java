package com.choongang.univ.barrierfree.linku.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("barrierFree/linku/")
public class WriteArticleController {

    @RequestMapping("linkuWriteArticlePage")
    public String linkuWriteArticlePage() {
        
        return "barrierFree/linku/linkuWriteArticlePage";
    }

}
