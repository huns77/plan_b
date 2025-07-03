package com.choongang.univ.internship.isp.student.controller;

import com.choongang.univ.internship.isp.dto.IspApplicationDto;
import com.choongang.univ.internship.isp.dto.IspStudentApplicationDto;
import com.choongang.univ.internship.isp.student.service.IspApplicationServiceImpl;
import com.choongang.univ.internship.isp.student.service.IspStudentServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/internship/isp/student")
public class RestIspStudentController {
    @Autowired
    private IspStudentServiceImpl ispStudentService;
    @Autowired
    private IspApplicationServiceImpl ispApplicationService;

    // 로그인 확인
    @RequestMapping("mySessionId")
    public Map<String, Object> mySessionId(HttpSession session) {
        Map<String, Object> map = new HashMap<>();
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (studentDto != null) {
            map.put("result", studentDto.getId());
        } else {
            map.put("result", 0);
        }
        return map;
    }

    // 신청서 리스트 가져오기
    @RequestMapping("myApplication")
    public Map<String, Object> myApplication(
        HttpSession session, 
        @RequestParam("id") int id,
        @RequestParam("recruitId") int recruitId) {
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        List<IspStudentApplicationDto> list = ispStudentService.getMyApplicationList(studentDto.getId());
        int check = ispApplicationService.countApplications(studentDto.getId(), recruitId);
        Map<String, Object> map = new HashMap<>();
        map.put("result", list);
        map.put("check", check);
        return map;
    }

    // 신청서 선택하고 실습신청
    @PostMapping("/confirmApplication")
//    @ResponseBody
    public Map<String, Object> confirmApplication(
        @RequestParam("recruitId") int recruitId,
        @RequestParam("studentApplicationId") int studentApplicationId
    ){
        Map<String, Object> map = new HashMap<>();
        
        ispApplicationService.applyToInternship(recruitId, studentApplicationId);
        map.put("result", "success");
        
        return map;
    }

    // (학생) 실습기업 만족도 평가
    @RequestMapping("submitEvaluation")
    public  Map<String, Object> submitEvaluation(
            @RequestParam("studentId") int studentId,
            @RequestParam("recruitId") int recruitId,
            @RequestParam("score") int score
    ){
        Map<String, Object> map = new HashMap<>();
        ispStudentService.createInternshipEvaluation(studentId, recruitId, score);
        map.put("result", "success");
        return map;
    }

    // 내 실습신청서 자세히 보기
    @RequestMapping("detailStudentApplicationInfo")
    public Map<String, Object> detailStudentApplicationInfo(
        HttpSession session,
        @RequestParam("studentApplicationId") int studentApplicationId
    ){
        Map<String, Object> map = new HashMap<>();

        List<Map<String, Object>> studentApplicationData = ispApplicationService.getStudentApplicationInfoAllData(studentApplicationId);
        map.put("result", studentApplicationData);

        return map;
    }


    // 날짜필터
    @RequestMapping("yearList")
    public List<Integer> getYearList (HttpSession session){
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        return ispStudentService.recruitEndYear(studentDto.getId());
    }

    // 날짜대로 리스트 불러오기
    @RequestMapping("getYearList")
    public Map<String, Object> getYearList (
        HttpSession session,
        @RequestParam("year") int year){
            Map<String, Object> map = new HashMap<>();
            StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
            List<Map<String,Object>> list;
            if (year == 0) {
                list = ispStudentService.getMyGradeInfo(studentDto.getId());
            } else {
                list = ispStudentService.getMyGradeInfoToFilter(studentDto.getId(), year);
            }
            map.put("result", list);
            return map;
    }



    // 학생 신청서 삭제
    @RequestMapping("deleteApplication")
    public Map<String, Object> deleteApplication(@RequestParam("studentApplicationId") int studentApplicationId){
        Map<String, Object> map = new HashMap<>();
        ispApplicationService.deleteStudentApplication(studentApplicationId);
        map.put("result", "success");
        return map;
    }


    // 실습신청취소
    @RequestMapping("cancelApplication")
    public Map<String, Object> cancelApplication(@RequestParam("applicationId") int applicationId){
        Map<String, Object> map = new HashMap<>();
        ispApplicationService.cancelApplication(applicationId);
        map.put("result", "success");
        return map;
    }





}
