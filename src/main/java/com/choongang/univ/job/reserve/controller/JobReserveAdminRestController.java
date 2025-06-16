package com.choongang.univ.job.reserve.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.reserve.dto.JobBuildingDto;
import com.choongang.univ.job.reserve.dto.JobRoomDto;
import com.choongang.univ.job.reserve.service.JobReserveAdminServiceImpl;

@RestController
@RequestMapping("api/job/reserve/admin")
public class JobReserveAdminRestController {

    @Autowired
    private JobReserveAdminServiceImpl jobReserveAdminService;

    // 단과대 선택 기반으로 학교 건물리스트 가져오기
    @RequestMapping("getBuildings")
    public List<JobBuildingDto> getBuildingsByCollege(@RequestParam("collegeId") int collegeId){
        return jobReserveAdminService.getBuildingsByCollege(collegeId);
    }

    //건물명으로 강의실리스트 가져오기
    @RequestMapping("getRooms")
    public List<JobRoomDto> getRoomsByBuilding(@RequestParam("buildingId") int buildingId){
        return jobReserveAdminService.getRoomsByBuildingService(buildingId);
    }

//     // 카테고리 select한결과 가져오기
// @RequestMapping("selectList")
// @ResponseBody
// public Map<String, Object> selectList(
//     @RequestParam(value = "collegeId", required = false) String collegeId,
//     @RequestParam(value = "buildingId", required = false) String buildingId,
//     @RequestParam(value = "roomId", required = false) String roomId,
//     @RequestParam(value = "status", required = false) String status,
//     @RequestParam(value = "page", defaultValue = "1") int page,
//     @RequestParam(value = "size", defaultValue = "12") int size
// ) {
//     Map<String, Object> params = new HashMap<>();
//     if (collegeId != null && !collegeId.isEmpty()) params.put("collegeId", collegeId);
//     if (buildingId != null && !buildingId.isEmpty()) params.put("buildingId", buildingId);
//     if (roomId != null && !roomId.isEmpty()) params.put("roomId", roomId);
//     if (status != null && !status.isEmpty()) params.put("status", status);

//     List<Map<String, Object>> all = jobReserveAdminService.getFilteredRooms(params);

//     int total = all.size();
//     int start = (page - 1) * size;
//     int end = Math.min(start + size, total);
//     List<Map<String, Object>> paged = all.subList(start, end);

//     Map<String, Object> result = new HashMap<>();
//     result.put("list", paged);
//     result.put("total", total);
//     return result;
// }

    @RequestMapping("selectList")
    public List<Map<String,Object>>  selectList(
        @RequestParam( value="collegeId", required = false) String collegeId,
        @RequestParam(value ="buildingId",  required = false) String buildingId,
        @RequestParam(value = "roomId", required = false) String roomId,
        @RequestParam(value = "status", required = false) String status
    ) {
        Map<String, Object> params = new HashMap<>();
        if (collegeId != null && !collegeId.isEmpty()) params.put("collegeId", collegeId);
        if (buildingId != null && !buildingId.isEmpty()) params.put("buildingId", buildingId);
        if (roomId != null && !roomId.isEmpty()) params.put("roomId", roomId);
        if (status != null && !status.isEmpty()) params.put("status", status);

        List<Map<String,Object>> list= jobReserveAdminService.getFilteredRooms(params);
        return list; 
    }


    // 기본 listRendering
    @RequestMapping("getList")
    public Map<String, Object> getList(
        @RequestParam(value = "page",defaultValue = "1") int page,
        @RequestParam(value = "size",defaultValue = "12") int size
    ){
        // 전체 데이터
        List<Map<String, Object>> allRooms = jobReserveAdminService.getRooms();

        // 전체 개수
        int total = allRooms.size();

        // 페이징 계산
        int start = (page - 1) * size;
        int end = Math.min(start + size, total);

        // 현재 페이지에 보여줄 리스트 추출
        List<Map<String, Object>> pagedRooms = allRooms.subList(start, end);

        // 응답 데이터 구성
        Map<String, Object> result = new HashMap<>();
        result.put("list", pagedRooms);
        result.put("total", total); // ← 페이지 수 계산용

        return result;
    }
}    

