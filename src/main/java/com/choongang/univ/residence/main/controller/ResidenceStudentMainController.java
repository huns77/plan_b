// src/main/java/com/choongang/univ/residence/main/controller/ResidenceStudentMainController.java

package com.choongang.univ.residence.main.controller;

import com.choongang.univ.residence.main.dto.common.ResidencePageResponseDto;
import com.choongang.univ.residence.main.dto.student.ResidencePaginationParamsDto;
import com.choongang.univ.residence.main.service.ResidenceStudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;

@Controller
@RequestMapping("/residence/student")
public class ResidenceStudentMainController {

    @Autowired
    private ResidenceStudentService residenceStudentService;

    @GetMapping("/main")
    public String getApplicationPage(
            @ModelAttribute ResidencePaginationParamsDto params,
            Model model
    ) {
        if (params.getPage() <= 0) {
            params.setPage(1);
        }
        if (params.getPageSize() <= 0) {
            params.setPageSize(1);
        }
        
        params.setPageSize(1);

        ResidencePageResponseDto<Map<String, Object>> pageResponse =
                residenceStudentService.getAllSchedulesWithRoomTypes(params);

        model.addAttribute("pageResponse", pageResponse);

        return "residence/student/applicationList";
    }
}