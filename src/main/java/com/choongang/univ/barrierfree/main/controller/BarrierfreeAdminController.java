package com.choongang.univ.barrierfree.main.controller;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("admin/barrierFree")
public class BarrierfreeAdminController {

    @RequestMapping("barrierFreeAdminMain")
    public String barrierFreeAdminMain() {

    return "barrierfree/common/barrierFreeAdminMain";
    }
}
