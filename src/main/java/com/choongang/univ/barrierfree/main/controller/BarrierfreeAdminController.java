package com.choongang.univ.barrierfree.main.controller;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("admin/barrierFree")
public class BarrierfreeAdminController {

    @RequestMapping("test_adminmain")
    public String test_adminmain() {

    return "barrierfree/common/test_adminmain";
    }
}
