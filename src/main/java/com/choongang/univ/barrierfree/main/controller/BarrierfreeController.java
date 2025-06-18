package com.choongang.univ.barrierfree.main.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.barrierfree.rental.service.BarrierfreeRentalServiceImpl;


@Controller
@RequestMapping("barrierFree")
public class BarrierfreeController {

    @Autowired
    private BarrierfreeRentalServiceImpl barrierfreeRentalService;

    @RequestMapping("centerinform")
    public String centerinform(){
        return "barrierFree/centerinform";
    }

    @RequestMapping("barrierFreeLocation")
    public String barrerFreeLocation(){
        return "barrierFree/barrierFreeLocation";
    }


}
