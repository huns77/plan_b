package com.choongang.univ.internship.isp.admin.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.choongang.univ.internship.isp.admin.service.IspAdminServiceImpl;

@RestController
@RequestMapping("api/internship/isp/admin")
public class RestIspAdminController {
    @Autowired
    private IspAdminServiceImpl ispAdminService;

    // 실습모집글 상태변경
    @RequestMapping("changeState")
    public Map<String, Object> changeState(
        @RequestParam("state") String state,
        @RequestParam("recruitId") int recruitId
    ){
        ispAdminService.changeRecruitState(state, recruitId);
        Map<String, Object> map = new HashMap<>();
        map.put("result", map);
        return map;
    }

    // 지도교수 선택
    @RequestMapping("selectProf")
    public Map<String, Object> selectProf(
        @RequestParam("professorId") int professorId,
        @RequestParam("recruitId") int recruitId
    ){
        ispAdminService.selectProfLeader(professorId, recruitId);
        Map<String, Object> map = new HashMap<>();
        map.put("result", map);
        return map;

    }

    //     학생 선발 저장
    @RequestMapping("selectStudents")
    public ResponseEntity<?> selectStudents(@RequestBody Map<String, Object> data) {
        Long recruitId = Long.parseLong(data.get("recruitId").toString());

        List<Integer> applicationIds = new ArrayList<>();
        Object raw = data.get("applicationId");

        if (raw instanceof List<?>) {
            for (Object o : (List<?>) raw) {
                // 안전하게 문자열로 변환 후 int로 파싱
                applicationIds.add(Integer.parseInt(o.toString()));
            }
        } else if (raw != null) {
            // 단일 값도 처리 가능
            applicationIds.add(Integer.parseInt(raw.toString()));
        }

        System.out.println("recruitId = " + recruitId);
        System.out.println("applicationIds = " + applicationIds);

        ispAdminService.updateStudentSelection(recruitId, applicationIds);

        return ResponseEntity.ok().build();
    }




    // 각 실습모집글에 학생정보
    @RequestMapping("applyStudent")
    public Map<String, Object> applyStudent(Model model, @RequestParam("recruitId") int recruitId){
        Map<String, Object> map = new HashMap<>();

        List<Map<String, Object>> list = ispAdminService.applyStudentInfo(recruitId);
        map.put("result", list);
        return map;
    }


}
