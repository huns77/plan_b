package com.choongang.univ.internship.counsel.student.controller;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.internship.counsel.administrator.service.InternshipCounselAdministratorService;
import com.choongang.univ.internship.counsel.dto.InternshipCounselDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselReviewDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselTimeDto;
import com.choongang.univ.internship.counsel.student.service.InternshipCounselStudentService;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.RequestMethod;





@RestController
@RequestMapping("api/internship/counsel/student")
public class InternshipCounselStudentRestController {

    @Autowired
    InternshipCounselAdministratorService internshipCounselAdministratorService;

    @Autowired
    InternshipCounselStudentService internshipCounselStudentService; 
    
    @RequestMapping("availableAllTimeProcess")
    public List<InternshipCounselTimeDto> availableAllTimeProcess() {
        List<InternshipCounselTimeDto> internshipCounselTimeList = internshipCounselAdministratorService.availableAllTimeService();
        return internshipCounselTimeList;
    }

    @RequestMapping("registerCounselProcess")
    public Map<String,Object> registerCounselProcess(HttpSession session,@RequestParam("counselCategory") String counselCategory, @RequestParam("counselTimeId") Integer counselTimeId , @RequestParam("content") String content){
        InternshipCounselDto internshipCounselDto = new InternshipCounselDto();
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        internshipCounselDto.setStudentId(studentDto.getId());
        
        internshipCounselDto.setContent(content);
        internshipCounselDto.setCounselCategory(counselCategory);
        internshipCounselDto.setCounselTimeId(counselTimeId);
        
        // internshipCounselDto.setStudentId(1);
        internshipCounselStudentService.registerCounselService(internshipCounselDto);
        Map<String,Object> map = new HashMap<>();
        map.put("result", "sucess");
        return map;
    }

    @RequestMapping("findCounselByStudentIdProcess")
    public List<Map<String,Object>> findCounselByStudentIdProcess(HttpSession session) {
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        List<Map<String,Object>> datalist = internshipCounselStudentService.findCounselByStudentIdService(studentDto.getId());
        return datalist;

    }

    @RequestMapping("updateCounselProcess")
    public Map<String,Object> updateCounselProcess(@RequestParam("counselCategory") String counselCategory, @RequestParam("counselTimeId") Integer counselTimeId , @RequestParam("content") String content, @RequestParam("counselId") Integer counselId) {
       InternshipCounselDto internshipCounselDto = new InternshipCounselDto();
        internshipCounselDto.setContent(content);
        internshipCounselDto.setCounselCategory(counselCategory);
        internshipCounselDto.setCounselTimeId(counselTimeId);
        internshipCounselDto.setId(counselId);
        internshipCounselStudentService.updateCounselService(internshipCounselDto);
        Map<String,Object> map = new HashMap<>();
        map.put("result", "sucess");
        return map;
    }
    
    @RequestMapping("cancelCounselProcess")
    public Map<String,Object> cancelCounselProcess( @RequestParam("counselId") Integer counselId) {
        internshipCounselStudentService.cancelCounselService(counselId);
        Map<String,Object> map = new HashMap<>();
        map.put("result", "sucess");
        return map;
    }

  
    @RequestMapping("studentListProcess")
    public List<StudentDto> studentListProcess() {
        return internshipCounselStudentService.findallStudentService();
    }
    
    @RequestMapping("registerReview")
    public Map<String,Object> registerReview(@RequestParam("counselId") int counselId,@RequestParam("review") String review,@RequestParam("score") int score) {
       InternshipCounselReviewDto internshipCounselReviewDto = new InternshipCounselReviewDto();
       internshipCounselReviewDto.setCounselId(counselId);
       internshipCounselReviewDto.setReview(review);
       internshipCounselReviewDto.setScore(score);
       internshipCounselStudentService.registerReviewService(internshipCounselReviewDto);
        Map<String,Object> map = new HashMap<>();
        map.put("result", "sucess");
        return map;
    }

    @RequestMapping("availablefirstTimeProcess")
    public InternshipCounselTimeDto availablefirstTimeProcess() {
        List<InternshipCounselTimeDto> internshipCounselTimeList = internshipCounselAdministratorService.availableAllTimeService();
        List<InternshipCounselTimeDto> list = new ArrayList<>();
        LocalDate now = LocalDate.now();
        
         for(InternshipCounselTimeDto e : internshipCounselTimeList){
            if(now.isBefore(e.getCounselDate()) || now.equals(e.getCounselDate())){
                
                list.add(e);
                // System.out.println("d" +list.get(0));
            }
         }
        InternshipCounselTimeDto availableFristTime = list.get(0);
        return availableFristTime; 
        
    }

    @RequestMapping("selectCounselProcess")
    public Map<String,Object> selectCounselProcess(@RequestParam("counselId") int counselId) {
        Map<String,Object> dataList = internshipCounselStudentService.selectCounselService(counselId);
        
        return dataList;
    }


    @RequestMapping("searchProcess")
    public List<Map<String,Object>> searchProcess(HttpSession session, @RequestParam("findCategory") String findCategory, @RequestParam("findProcess") String findProcess,
    @RequestParam("findStartTime")LocalDateTime findStartTime,@RequestParam("findEndTime") LocalDateTime findEndTime) {
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        int studentId = studentDto.getId();
        List<Map<String,Object>> datalList = internshipCounselStudentService.searchService(findCategory,findProcess,findStartTime,findEndTime,studentId);
        return datalList;
    }
    
    @RequestMapping("login")
    public Map<String,Object> login(HttpSession session) {
        Map<String,Object> map = new HashMap<>();
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto==null){
            map.put("loginFail", "loginFail");
        }else{map.put("loginSuccess", "loginSuccess");}

        return map;
    }
    
    
    
}
