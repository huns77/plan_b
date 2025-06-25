package com.choongang.univ.residence.main.controller;

import com.choongang.univ.residence.main.dto.ResidencePaymentHistoryDto;
import com.choongang.univ.residence.main.dto.search.ResidencePaymentHistorySearchDto;
import com.choongang.univ.residence.main.service.ResidencePaymentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/residence/manage")
public class ResidencePaymentRestController {
    @Autowired
    private ResidencePaymentServiceImpl paymentService;

    @GetMapping("payments")
    public Map<String, Object> getPayments(
            @ModelAttribute ResidencePaymentHistorySearchDto request,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {

        List<Map<String, Object>> payments = paymentService.getPayments(request, page);
        int totalPages = paymentService.countPayments(request);

        return Map.of("result", Map.of(
                "items", payments,
                "totalPages", (int) Math.ceil(totalPages / (double) ResidencePaymentServiceImpl.PAGE_COUNT)
        ));
    }

    @PutMapping("payments")
    public Map<String, Object> putPayments(@RequestBody List<ResidencePaymentHistoryDto> request) {
        paymentService.completePaymentAndRegisterStudent(request);

        return Map.of();
    }
}
