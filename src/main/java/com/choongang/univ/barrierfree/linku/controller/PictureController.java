package com.choongang.univ.barrierfree.linku.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("barrierFree/linku")
public class PictureController {

    @RequestMapping("picturePage")
    public String picturePage() {

        return "barrierFree/linku/picturePage";
    }

}
