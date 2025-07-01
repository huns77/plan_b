package com.choongang.univ.internship.isp.admin.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.choongang.univ.internship.isp.dto.IspStudentApplicationDto;
import com.choongang.univ.portal.dto.DepartmentDto;
import com.choongang.univ.portal.dto.ProfessorDto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.choongang.univ.internship.isp.admin.service.IspAdminServiceImpl;
import com.choongang.univ.internship.isp.admin.service.IspStatisticsServiceImpl;

@RestController
@RequestMapping("api/internship/isp/admin")
public class RestIspAdminController {
    @Autowired
    private IspAdminServiceImpl ispAdminService;
    @Autowired
    private IspStatisticsServiceImpl ispStatisticsService;


    // 실습모집글 상태변경
    @RequestMapping("changeState")
    public Map<String, Object> changeState(
        @RequestParam("state") String state,
        @RequestParam("progress") String progress,
        @RequestParam("recruitId") int recruitId
    ){
        ispAdminService.changeRecruitState(state, recruitId);
        ispAdminService.changeRecruitProgress(progress, recruitId);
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

    // 지도교수 선택2
    @RequestMapping("selectMajor")
    public Map<String, Object> chooseMajor(){
        Map<String, Object> map = new HashMap<>();
        List<DepartmentDto> departmentDto = ispAdminService.getProfDepartmentDto();
        map.put("departmentDto", departmentDto);
        return map;
    }

    // 지도교수 전공에 따른 리스트
    @RequestMapping("selectProfList")
    public Map<String, Object> selectProfList(@RequestParam("departmentId") int departmentId){
        Map<String, Object> map = new HashMap<>();
        List<ProfessorDto> profList = ispAdminService.getProfList(departmentId);
        map.put("profList", profList);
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
        System.out.println(map);
        map.put("result", list);
        return map;
    }


    // 각 실습글에 학생 정보
    @RequestMapping("studentList")
    public Map<String, Object> studentList(Model model, @RequestParam("recruitId") int recruitId){
        Map<String, Object> map = new HashMap<>();

        List<Map<String, Object>> list = ispAdminService.getStudentList(recruitId);
        map.put("result", list);
        return map;
    }

    // 오프캔버스에 신청서 띄우기
    @RequestMapping("confirmApplication")
    public Map<String, Object> confirmApplication(
            Model model,
            @RequestParam("studentApplicationId") int studentApplicationId
    ){
        Map<String, Object> map = new HashMap<>();
        IspStudentApplicationDto dto = ispAdminService.getStudentApplicationDto(studentApplicationId);
        map.put("result", dto);
        return map;
    }





    // ////////////////////////////////////////////////// 통계 ///////////////////////////////////////////////////////////
    
    // 1번 통계(각 실습기관별 실습모집글 개수)
    @RequestMapping("totalRecruitCount")
    public Map<String, Object> totalRecruitCount(){
        
        Map<String, Object> map = new HashMap<>();
        List<Map<String, Object>> result = ispStatisticsService.getTotalRecruitCountEachExRelation();
        map.put("result", result);

        return map;
    }

    // 2번 통계(각 실습기관별 만족도 점수 평균)
    @RequestMapping("getAvgScore")
    public Map<String, Object> getAvgScore(){
        
        Map<String, Object> map = new HashMap<>();
        List<Map<String, Object>> result = ispStatisticsService.getAvgScore();
        map.put("result", result);

        return map;

    }

    // 3번 통계(실습모집글 전공 순위)
    @RequestMapping("majorRank")
    public Map<String, Object> majorRank(){
        Map<String, Object> map = new HashMap<>();
        List<Map<String, Object>> result = ispStatisticsService.getMajorRank();
        map.put("result", result);

        return map;
    }















}
