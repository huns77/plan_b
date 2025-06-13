package com.choongang.univ.internship.isp.admin.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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


}
