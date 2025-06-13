package com.choongang.univ.internship.seminar.admin.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.choongang.univ.barrierfree.linku.controller.AdminController;
import com.choongang.univ.barrierfree.rental.service.BarrierfreeRentalServiceImpl;
import com.choongang.univ.internship.seminar.admin.service.SeminarAdminServiceImpl;
import com.choongang.univ.internship.seminar.admin.service.SeminarRoomImageServiceImpl;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarRoomDto;
import com.choongang.univ.portal.dto.AdministrationDto;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/admin/seminar")
public class SeminarAdminRestController {

    private final AdminController adminController;

    private final SeminarRoomImageServiceImpl seminarRoomImageServiceImpl;

    @Autowired
    private SeminarAdminServiceImpl seminarAdminServiceImpl;

    @Autowired
    private BarrierfreeRentalServiceImpl barrierfreeRentalServiceImpl;

    SeminarAdminRestController(SeminarRoomImageServiceImpl seminarRoomImageServiceImpl, AdminController adminController) {
        this.seminarRoomImageServiceImpl = seminarRoomImageServiceImpl;
        this.adminController = adminController;
    }
    //승인대기 목록 리스트
    @GetMapping("/approvalList")
    public List<InternshipSeminarDto> getSeminarList(HttpSession session){
        AdministrationDto admin = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(admin == null){
            return List.of();
        }
        List<InternshipSeminarDto> list = seminarAdminServiceImpl.findSeminarByStatus("승인대기");
        return list;
    }
    //승인대기 이외 목록 리스트
    @GetMapping("/approvedList")
    public List<InternshipSeminarDto> getSeminarList2(HttpSession session){
        AdministrationDto admin = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(admin == null){
            return List.of();
        }
        List<InternshipSeminarDto> statusList = seminarAdminServiceImpl.findSeminarByStatusList(List.of("승인", "승인거절", "접수시작", "접수마감", "세미나진행중", "세미나끝남","삭제"));
        return statusList;
    }
    //상태 업데이트 처리
    @PostMapping("/updateSeminarStatus")
    public Map<String,Object> updateSeminarStatus(HttpSession session, @RequestBody Map<String,String> request){
        AdministrationDto admin = (AdministrationDto) session.getAttribute("adminLoginInfo");
        Map<String,Object> map = new HashMap<>();
        if(admin == null){
            map.put("result","fail");
            return map;
        }
        int id = Integer.parseInt(request.get("id"));
        String status = request.get("status");
        map.put("result", "success");
        System.out.println(status + "," + id);
        seminarAdminServiceImpl.updateSeminarStatus(status, id);
        return map;
    }
    // 세미나실 목록
    @GetMapping("/getSeminarRoomList")
    public List<InternshipSeminarRoomDto> getSeminarRoomList(){
        return seminarRoomImageServiceImpl.getAllSeminarRooms();
    }
   @PostMapping("/addSeminarRoom")
    public Map<String,Object> addSeminarRoom(
        @RequestPart("data") InternshipSeminarRoomDto dto,
        @RequestPart("files") List<MultipartFile> files,
        HttpSession session) {

        Map<String,Object> map = new HashMap<>();
        AdministrationDto admin = (AdministrationDto) session.getAttribute("adminLoginInfo");

        if (admin == null) {
            map.put("result", "fail");
            return map;
        }

        dto.setAdminId(admin.getId());

        String firstImagePath = null;

        try {
            if (files != null) {
                for (MultipartFile file : files) {
                    if (file.isEmpty()) continue;

                    String path = barrierfreeRentalServiceImpl.makePhotoLocation(
                        file.getBytes(),
                        file.getOriginalFilename(),
                        0
                    );

                    if (firstImagePath == null) {
                        firstImagePath = path;
                    }

                
                }
            }

            // 대표 이미지 먼저 DTO에 세팅
            if (firstImagePath != null) {
                dto.setRoomImg(firstImagePath);
            }

            int seminarId = seminarRoomImageServiceImpl.saveRoom(dto); 
            System.out.println("seminarId : " + seminarId);
            // 이미지 insert
            if (files != null) {
                for (MultipartFile file : files) {
                    if (file.isEmpty()) continue;

                    String path = barrierfreeRentalServiceImpl.makePhotoLocation(
                        file.getBytes(),
                        file.getOriginalFilename(),
                        seminarId
                    );

                    seminarRoomImageServiceImpl.saveImage(seminarId, path);
                }
            }

            map.put("result", "success");

        } catch (Exception e) {
            e.printStackTrace();
            map.put("result", "fail");
        }

        return map;
    }

}
