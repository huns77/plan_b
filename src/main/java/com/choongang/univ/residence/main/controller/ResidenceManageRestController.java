package com.choongang.univ.residence.main.controller;

import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.residence.main.dto.ResidenceBuildingDto;
import com.choongang.univ.residence.main.service.ResidenceManageServiceImpl;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("api/residence/manage")
public class ResidenceManageRestController {
    @Autowired
    private ResidenceManageServiceImpl residenceManageService;

    @GetMapping("buildings")
    public Map<String, Object> getBuildings(
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {
        List<ResidenceBuildingDto> buildings = residenceManageService.getBuildings(page);
        
        return Map.of("result", buildings);
    }

    @PostMapping("building")
    public Map<String, Object> postBuilding(
            HttpSession session,
            @RequestBody ResidenceBuildingDto request) {
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");

        request.setAdministratorId(administrationDto.getId());
        residenceManageService.assignBuilding(request);

        log.info(request.toString());

        return Map.of();
    }
}
