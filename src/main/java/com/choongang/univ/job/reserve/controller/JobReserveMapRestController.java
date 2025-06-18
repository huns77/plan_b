package com.choongang.univ.job.reserve.controller;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.reserve.dto.JobBuildingDto;
import com.choongang.univ.job.reserve.service.JobReserveMapServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("api/job/map")
public class JobReserveMapRestController {

    @Autowired
    private JobReserveMapServiceImpl jobReserveMapService;

    @GetMapping("/geo")
    public Map<String, Object> getGeo(@RequestParam("address") String address) {
        int buildingId = 6; // 진앙관 6 , 비현관 7
          System.out.println("✅ saveCoordinatesFromAddress() 진입!");
          System.out.println("✅ getGeo() 컨트롤러 진입! 주소: " + address);
        JobBuildingDto jobBuildingDto = jobReserveMapService.saveCoordinatesFromAddress(address,buildingId);

            if (jobBuildingDto == null) {
        Map<String, Object> result = new HashMap<>();
        result.put("success", false);
        result.put("message", "좌표를 찾을 수 없습니다.");
        return result;
    }

        Map<String, Object> result = new HashMap<>();
        Double latitude = jobBuildingDto.getLatitude();
        Double longitude = jobBuildingDto.getLongitude();
        result.put("result", "success");
        result.put("latitude",latitude);
        result.put("longitude", longitude);

        return result;
    }


    public String test(HttpSession session){
        StudentDto studentDto = (StudentDto)   session.getAttribute("sessionLoginInfo");
        studentDto.getId();

        return null;
    }
}
