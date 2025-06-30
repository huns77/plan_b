package com.choongang.univ.lifeedu.funding.controller;

import com.choongang.univ.lifeedu.funding.dto.LeFundingDto;
import com.choongang.univ.lifeedu.funding.service.LeFundingAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/lifeEdu/admin/funding")
public class LeFundingAdminController {

    @Autowired
    private LeFundingAdminService fundingAdminService;

    @GetMapping
    public String fundingList(@RequestParam(required = false) String status,
                              @RequestParam(required = false) String keyword,
                              Model model) {
        List<Map<String, Object>> fundingList = fundingAdminService.getFundingList(status, keyword);
        model.addAttribute("fundingList", fundingList);
        return "lifeedu/funding/admin/fundingAdmin";
    }

    @GetMapping("/{id}")
    public String fundingDetail(@PathVariable int id, Model model) {
        LeFundingDto funding = fundingAdminService.getFundingDetail(id);
        model.addAttribute("funding", funding);
        return "admin/funding/detail";
    }

    @PostMapping("/update-status")
    public String updateFundingStatus(@RequestParam int id,
                                      @RequestParam String status) {
        fundingAdminService.updateFundingStatus(id, status);
        return "redirect:/lifeEdu/admin/funding";
    }

    @PostMapping("/delete")
    public String deleteFunding(@RequestParam int id) {
        fundingAdminService.deleteFunding(id);
        return "redirect:/lifeEdu/admin/funding";
    }
}
