package com.choongang.univ.internship.counsel.administrator.controller;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.internship.counsel.administrator.service.InternshipCounselAdministratorService;
import com.choongang.univ.internship.counsel.dto.InternshipCounselDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselPlaceDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselPlaceImageDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselScheduleDto;
import com.choongang.univ.internship.counsel.student.service.InternshipCounselStudentService;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarRoomDto;
import com.choongang.univ.portal.dto.AdministrationDto;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;





@RestController
@RequestMapping("api/internship/counsel/admin")
public class InternshipCounselAdministratorRestController {
    @Autowired
    private InternshipCounselAdministratorService administratorService;
    @Autowired
    private InternshipCounselStudentService internshipCounselStudentService;


    @RequestMapping("findCounselScheduleByAdministratorIdProcess")
    public List<InternshipCounselScheduleDto> findCounselScheduleByAdministratorIdProcess(HttpSession session) {
        // AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
        // List<InternshipCounselScheduleDto> administratorList = administratorService.findAdministratorScheduleByAdministratorIdService(administrationDto.getId());
        List<InternshipCounselScheduleDto> administratorList = administratorService.findAdministratorScheduleByAdministratorIdService(3);
        return administratorList;
    }

    @RequestMapping("findWaitCounselByAdministratorIdProcess")
    public List<Map<String,Object>> findWaitCounselByAdministratorIdProcess() {
        // AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
        // List<InternshipCounselDto> dataList = internshipCounselStudentService.findWaitCounselByAdministratorIdService(administrationDto.getId());
         List<Map<String,Object>> dataList = internshipCounselStudentService.findWaitCounselByAdministratorIdService(3);
        return dataList;
    }

    @PostMapping("registerCounselRoom")
    public Map<String, Object> raegisterCounselRoom(
        @RequestPart("data") InternshipCounselPlaceDto dto,
        @RequestPart("files") List<MultipartFile> image,
        HttpSession session
    ) {
        Map<String, Object> map = new HashMap<>();

        AdministrationDto admin = (AdministrationDto) session.getAttribute("adminLoginInfo");

        dto.setAdministratorId(admin.getId());
        List<InternshipCounselPlaceImageDto> imageList = new ArrayList<>();

        try {

            if (image != null) {
                for (MultipartFile e:image) {
                    
                    if (e.isEmpty()) {
                        continue;
                    }
                    InternshipCounselPlaceImageDto internshipCounselPlaceImageDto = administratorService.saveImageProcessService(e.getBytes(),e.getOriginalFilename());
                    imageList.add(internshipCounselPlaceImageDto);
                    
                }
            }
            map.put("result", "success");
        } catch (Exception e) {
            e.printStackTrace();
            map.put("result", "fail");
        }

        dto.setImageLink(imageList.get(0).getImageLink());        
        administratorService.registerplaceService(dto,imageList);
        return map;
    }   
    
    @RequestMapping("allPlaceProcess")
    public List<InternshipCounselPlaceDto> allPlaceProcess() {
        List<InternshipCounselPlaceDto> placeList = administratorService.allplaceService();
        return placeList;
    }
    
    @RequestMapping("updatePlaceProcess")
public Map<String, Object> updatePlaceProcess(
    @RequestParam("id") int id,
    @RequestParam("name") String name,
    @RequestParam("address") String address,
    @RequestPart(value = "files", required = false) List<MultipartFile> image, // 수정 포인트
    HttpSession session
) {
    Map<String, Object> map = new HashMap<>();
    List<InternshipCounselPlaceImageDto> imageList = new ArrayList<>();

    InternshipCounselPlaceDto dto = new InternshipCounselPlaceDto();
    dto.setId(id);
    dto.setName(name);
    dto.setAddress(address);

    try {
        if (image != null && !image.isEmpty()) {
            for (MultipartFile e : image) {
                if (e.isEmpty()) continue;

                InternshipCounselPlaceImageDto imageDto =
                    administratorService.saveImageProcessService(e.getBytes(), e.getOriginalFilename());

                imageList.add(imageDto);
            }

            // 대표 이미지 1개 지정
            if (!imageList.isEmpty()) {
                dto.setImageLink(imageList.get(0).getImageLink());
            }

            administratorService.registerplaceService(dto, imageList);
        } else {
            administratorService.updatePlaceServiceExctionimage(dto);
        }

        map.put("result", "success");
    } catch (Exception e) {
        e.printStackTrace();
        map.put("result", "fail");
    }

    return map;
}

@RequestMapping("deletePlaceProcess")
public Map<String, Object> deletePlaceProcess(@RequestParam("id") int placeId) {
    administratorService.deleteplaceService(placeId);
    Map<String, Object> map = new HashMap<>();
     map.put("result", "success");
     return map;
}

    

}
