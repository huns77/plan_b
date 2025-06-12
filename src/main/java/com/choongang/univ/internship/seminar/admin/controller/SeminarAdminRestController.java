package com.choongang.univ.internship.seminar.admin.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.internship.seminar.admin.service.SeminarAdminServiceImpl;
import com.choongang.univ.internship.seminar.admin.service.SeminarRoomImageServiceImpl;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarRoomDto;
import com.choongang.univ.internship.seminar.exrelation.service.SeminarExRelationServiceImpl;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/admin/seminar")
public class SeminarAdminRestController {

    private final SeminarRoomImageServiceImpl seminarRoomImageServiceImpl;

    @Autowired
    private SeminarAdminServiceImpl seminarAdminServiceImpl;

    SeminarAdminRestController(SeminarRoomImageServiceImpl seminarRoomImageServiceImpl) {
        this.seminarRoomImageServiceImpl = seminarRoomImageServiceImpl;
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
    // @PostMapping("/addSeminarRoom")
    // // public Map<String,Object> addSeminarRoom(){

    // // }
}
