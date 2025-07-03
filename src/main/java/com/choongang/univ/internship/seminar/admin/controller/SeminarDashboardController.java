package com.choongang.univ.internship.seminar.admin.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.internship.seminar.admin.service.SeminarAdminServiceImpl;
import com.choongang.univ.internship.seminar.dto.InternshipDashboardDto;
import com.choongang.univ.internship.seminar.dto.InternshipDashboardResponseDto;

@RestController
@RequestMapping("/api/admin/dashboard")
public class SeminarDashboardController {

    @Autowired
    private SeminarAdminServiceImpl seminarAdminServiceImpl;

    @GetMapping("allDashboard")
    public Map<String, Object> getDashboards(
        @RequestParam(value = "startMonth", required = false) String startMonth,
        @RequestParam(value = "endMonth", required = false) String endMonth,
        @RequestParam(value = "categoryName", required = false) String categoryName,
        @RequestParam(value = "keyword", required = false) String keyword,
        @RequestParam(value = "keywordType", required = false)String keywordType
    ) {
        LocalDate start = null;
        LocalDate end = null;

        if (startMonth != null && !startMonth.isEmpty()) {
            start = LocalDate.parse(startMonth + "-01");
        }

        if (endMonth != null && !endMonth.isEmpty()) {
            end = LocalDate.parse(endMonth + "-01");
        }

        if (categoryName != null && (categoryName.equals("전체") || categoryName.trim().isEmpty())) {
            categoryName = null;
        }

        InternshipDashboardDto internshipDashboardDto = new InternshipDashboardDto();
        internshipDashboardDto.setStartMonth(start);
        internshipDashboardDto.setEndMonth(end);
        internshipDashboardDto.setCategoryName(categoryName);
        internshipDashboardDto.setKeyword(keyword);
        internshipDashboardDto.setKeywordType(keywordType);
        List<Map<String,Object>> list = seminarAdminServiceImpl.getTotalSeminarCount(internshipDashboardDto);

        Map<String, Object> map = new HashMap<>();
        map.put("countList", list);
        return map;
    }
    @GetMapping("/getMonthly")
    public List<Map<String, Object>> getMonthly(
        @RequestParam(value = "startMonth", required = false) String startMonth,
        @RequestParam(value = "endMonth", required = false) String endMonth,
        @RequestParam(value = "keyword", required = false) String keyword,
        @RequestParam(value = "keywordType", required = false)String keywordType) {
        InternshipDashboardDto internshipDashboardDto = new InternshipDashboardDto();
        LocalDate start = null;
        LocalDate end = null;

        if (startMonth != null && !startMonth.isEmpty()) {
            start = LocalDate.parse(startMonth + "-01");
        }

        if (endMonth != null && !endMonth.isEmpty()) {
            end = LocalDate.parse(endMonth + "-01");
        }
        internshipDashboardDto.setStartMonth(start);
        internshipDashboardDto.setEndMonth(end);
        internshipDashboardDto.setKeyword(keyword);
        internshipDashboardDto.setKeywordType(keywordType);
        return seminarAdminServiceImpl.getMonthly(internshipDashboardDto);
}
    @GetMapping("getApplicationStatus")
    public List<Map<String,Object>> getApplicationStatusCounts(
        @RequestParam(value = "startMonth", required = false) String startMonth,
        @RequestParam(value = "endMonth", required = false) String endMonth,
        @RequestParam(value = "keyword", required = false) String keyword,
        @RequestParam(value = "keywordType", required = false)String keywordType){
        LocalDate start = null;
        LocalDate end = null;

        if (startMonth != null && !startMonth.isEmpty()) {
            start = LocalDate.parse(startMonth + "-01");
        }

        if (endMonth != null && !endMonth.isEmpty()) {
            end = LocalDate.parse(endMonth + "-01");
        }
        InternshipDashboardDto internshipDashboardDto = new InternshipDashboardDto();
        internshipDashboardDto.setStartMonth(start);
        internshipDashboardDto.setEndMonth(end);
        internshipDashboardDto.setKeyword(keyword);
        internshipDashboardDto.setKeywordType(keywordType);

        return seminarAdminServiceImpl.getApplicationStatusCounts(internshipDashboardDto);

    }
    @GetMapping("categorySeminarByAgencyCount")
    public List<Map<String,Object>> categorySeminarByAgencyCount(
        @RequestParam(value = "startMonth", required = false) String startMonth,
        @RequestParam(value = "endMonth", required = false) String endMonth,
        @RequestParam(value = "categoryName", required = false) String categoryName,
        @RequestParam(value = "keyword", required = false) String keyword,
        @RequestParam(value = "keywordType", required = false)String keywordType){
        InternshipDashboardDto internshipDashboardDto = new InternshipDashboardDto();
        LocalDate start = null;
        LocalDate end = null;

        if (startMonth != null && !startMonth.isEmpty()) {
            start = LocalDate.parse(startMonth + "-01");
        }

        if (endMonth != null && !endMonth.isEmpty()) {
            end = LocalDate.parse(endMonth + "-01");
        }
        internshipDashboardDto.setCategoryName(categoryName);
        internshipDashboardDto.setStartMonth(start);
        internshipDashboardDto.setEndMonth(end);
        internshipDashboardDto.setKeyword(keyword);
        internshipDashboardDto.setKeywordType(keywordType);

        return seminarAdminServiceImpl.getCategoryAgencyCount(internshipDashboardDto);
    }

    @GetMapping("getParticipatingAgencyCount")
    public int getParticipatingAgencyCount(        
        @RequestParam(value = "startMonth", required = false) String startMonth,
        @RequestParam(value = "endMonth", required = false) String endMonth){
        InternshipDashboardDto internshipDashboardDto = new InternshipDashboardDto();
        LocalDate start = null;
        LocalDate end = null;

        if (startMonth != null && !startMonth.isEmpty()) {
            start = LocalDate.parse(startMonth + "-01");
        }

        if (endMonth != null && !endMonth.isEmpty()) {
            end = LocalDate.parse(endMonth + "-01");
        }
        internshipDashboardDto.setStartMonth(start);
        internshipDashboardDto.setEndMonth(end);
        return seminarAdminServiceImpl.getParticipatingAgencyCount(internshipDashboardDto);
    }
}
