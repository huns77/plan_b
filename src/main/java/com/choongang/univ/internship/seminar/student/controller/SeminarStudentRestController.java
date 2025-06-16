package com.choongang.univ.internship.seminar.student.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarApplicationDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarReviewDto;
import com.choongang.univ.internship.seminar.student.service.SeminarListStudentService;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/student")
public class SeminarStudentRestController {

    @Autowired
    private SeminarListStudentService seminarListStudentService;

    @GetMapping("getSeminarList")
    public List<Map<String, Object>> getSeminarList() {
    List<Map<String, Object>> list = seminarListStudentService.getSeminarListWithCategory();
        return list;
    }

    @GetMapping("getDetailSeminar")
    public Map<String, Object> getDetailSeminar(@RequestParam("id") int id, HttpSession session) {
        Map<String, Object> map = new HashMap<>();

        // 세미나 여부 확인
        InternshipSeminarDto detailSeminar = seminarListStudentService.findSeminarByid(id);
        if (detailSeminar == null) {
            map.put("result", "notFound");
            return map;
        }

        // 데이터 담기
        map.put("seminar", detailSeminar);
        map.put("count", seminarListStudentService.getApplicationCountBySeminarId(id));
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        // 역할 구분
        if (session.getAttribute("studentLoginInfo") != null) {
            map.put("userRole", "student");
            map.put("studentId", studentDto.getId());
            map.put("currentCount",seminarListStudentService.findCountSeminarCheck(studentDto.getId(), id));
        } else if (session.getAttribute("exRelationLoginInfo") != null) {
            map.put("userRole", "agency");
        } else if (session.getAttribute("adminLoginInfo") != null) {
            map.put("userRole", "admin");
        } else {
            map.put("userRole", "guest");
        }

        map.put("result", "success");
        return map;
    }

    @PostMapping("addSeminarStudent")
    public Map<String,Object> addSeminarStudent(@RequestBody InternshipSeminarApplicationDto dto, HttpSession session){
        Map<String,Object> map = new HashMap<>();
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto == null){
            map.put("result","loginFail");
            return map;
        }
        map.put("student", studentDto);
        dto.setStatus("신청완료");
        System.out.println("id" + dto.getSeminarId() + "," + "status" + dto.getStatus());
        seminarListStudentService.addSeminarStudent(dto);
        return map;
    }
    @GetMapping("studentCheck")
    public Map<String,Object> studentCheck(HttpSession session){
        Map<String,Object> map = new HashMap<>();
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto == null){
            map.put("result", "loginFail");
            return map;
        }
        map.put("result","success");
        return map;
    }

    @GetMapping("getSeminarStudentList")
    public Map<String,Object> getSeminarStudentList(HttpSession session){
        Map<String,Object> map = new HashMap<>();
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        List<Map<String,Object>> seminarList = seminarListStudentService.findSeminarSutdentById(studentDto.getId());
        map.put("seminarList", seminarList);
        return map;
    }
    
    @GetMapping("getSeminarHistoryList")
    public Map<String,Object> getSeminarHistoryList(HttpSession session){
        Map<String,Object> map = new HashMap<>();
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        List<Map<String,Object>> seminarHistoryList = seminarListStudentService.seminarHistoryStudent(studentDto.getId());
        map.put("seminarHistoryList",seminarHistoryList);
        return map;
    }

    @PostMapping("addReviewStudent")
    public Map<String,Object> addReivewStudent(HttpSession session, @RequestBody InternshipSeminarReviewDto dto){
        Map<String,Object> map = new HashMap<>();
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto == null){
            map.put("result", "loginFail");
        }
        System.out.println(dto);
        map.put("result","success");
        dto.setStatus("작성완료");
        seminarListStudentService.addReivewStudent(dto);
        return map;
    }
}
