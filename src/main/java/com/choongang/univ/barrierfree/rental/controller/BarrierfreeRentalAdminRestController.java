package com.choongang.univ.barrierfree.rental.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.barrierfree.rental.service.BarrierfreeRentalServiceImpl;

@RestController
@RequestMapping("admin/barrierFree")
public class BarrierfreeRentalAdminRestController {

    @Autowired
    private BarrierfreeRentalServiceImpl barrierfreeRentalService;

    @RequestMapping("getEquipmentByDisabledId")
    public List<Map<String, Object>> getEquipmentByDisabledId(@RequestParam("categoryId") int categoryId) {
        return barrierfreeRentalService.getEquipmentByCategory(categoryId);
    }

}
