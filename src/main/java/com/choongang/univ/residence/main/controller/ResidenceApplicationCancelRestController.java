package com.choongang.univ.residence.main.controller;

import com.choongang.univ.residence.main.dto.ResidenceApplicationCancelDto;
import com.choongang.univ.residence.main.dto.search.ResidenceApplicationCancelSearchDto;
import com.choongang.univ.residence.main.service.ResidenceApplicationCancelServiceImpl;
import com.choongang.univ.residence.main.service.ResidenceApplicationServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/residence/manage")
public class ResidenceApplicationCancelRestController {
    @Autowired
    private ResidenceApplicationCancelServiceImpl applicationCancelService;

    @GetMapping("applicationCancels")
    public Map<String, Object> getApplicationCancels(
            @ModelAttribute ResidenceApplicationCancelSearchDto request,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {
        List<Map<String, Object>> cancels = applicationCancelService.getApplicationCancels(request, page);
        int totalPages = applicationCancelService.countApplicationCancels(request);

        return Map.of("result", Map.of(
                "items", cancels,
                "totalPages", (int) Math.ceil(totalPages / (double) ResidenceApplicationServiceImpl.PAGE_COUNT)
        ));
    }

    // 사용자 입장에선 post가 맞지만 관리자 입장에선 put?
    @PutMapping("applicationCancel")
    public Map<String, Object> putApplicationCancel(@RequestBody List<ResidenceApplicationCancelDto> request) {
        applicationCancelService.doApplicationCancels(request);

        return Map.of();
    }
}
