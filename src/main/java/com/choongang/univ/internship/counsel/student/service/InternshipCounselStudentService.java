package com.choongang.univ.internship.counsel.student.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.counsel.administrator.mapper.InternshipCounselAdministratorMapper;

import com.choongang.univ.internship.counsel.dto.InternshipCounselChangeReasonDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselPlaceDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselResultDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselReviewDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselTimeDto;
import com.choongang.univ.internship.counsel.student.mapper.InternshipCounselStudentMapper;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.DepartmentDto;
import com.choongang.univ.portal.dto.StudentDto;



@Service
public class InternshipCounselStudentService {

    @Autowired
    InternshipCounselStudentMapper internshipCounselStudentMapper;
    @Autowired
    InternshipCounselAdministratorMapper internshipCounselAdministratorMapper;

    public void registerCounselService(InternshipCounselDto internshipCounselDto){
        internshipCounselStudentMapper.registerCounsel(internshipCounselDto);
    }

    public List<Map<String,Object>>  findCounselByStudentIdService(int studentId){
        List<Map<String,Object>> dataList = new ArrayList<>(); 
        StudentDto studentDto =internshipCounselStudentMapper.findStudentDtoByStudentId(studentId);
        List<InternshipCounselDto> internshipCounselList = internshipCounselStudentMapper.findCounselByStudentId(studentId);
        
       for(InternshipCounselDto e : internshipCounselList){
        Map<String,Object> map = new HashMap<>();
        InternshipCounselChangeReasonDto internshipCounselChangeReasonDto = internshipCounselAdministratorMapper.findCancelReasonByCancelId(e.getId());
        InternshipCounselTimeDto internshipCounselTimeDto = internshipCounselAdministratorMapper.findCounselTimeByCounselTimeId(e.getCounselTimeId());
        InternshipCounselPlaceDto internshipChoiceCounselPlaceDto = internshipCounselAdministratorMapper.findCounselPlaceByCounselId(e.getId());
        InternshipCounselResultDto internshipCounselResultDto =internshipCounselAdministratorMapper.findCounselResultByCounselId(e.getId());
        InternshipCounselReviewDto internshipCounselReviewDto = internshipCounselStudentMapper.findCounselReviewByCounselId(e.getId());
         AdministrationDto administrationDto = internshipCounselAdministratorMapper.findAdminInfo(internshipCounselTimeDto.getAdministratorId());
        map.put("review", internshipCounselReviewDto);
        map.put("result",internshipCounselResultDto);
        map.put("cancel", internshipCounselChangeReasonDto);
        map.put("time",internshipCounselTimeDto);
        map.put("counsel", e);
        map.put("student", studentDto);
        map.put("place",internshipChoiceCounselPlaceDto);
        map.put("admin", administrationDto);
        dataList.add(map);

       }
       return dataList;
        
    }

    public void updateCounselService(InternshipCounselDto internshipCounselDto){
        internshipCounselStudentMapper.updateCounsel(internshipCounselDto);}

    public void cancelCounselService(int counselId){
        internshipCounselStudentMapper.cancelCounsel(counselId);
    }

    public  List<Map<String,Object>> findWaitCounselByAdministratorIdService(int administratorId){
        List<Map<String,Object>> datalist = new ArrayList<>();
        List<InternshipCounselDto> counselList =internshipCounselStudentMapper.findWaitCounselByAdministratorId(administratorId);
        for(InternshipCounselDto e : counselList){
            Map<String,Object> map = new HashMap<>();
            InternshipCounselTimeDto timeDto = internshipCounselAdministratorMapper.findCounselTimeByCounselTimeId(e.getCounselTimeId());
            StudentDto studentDto = internshipCounselStudentMapper.findStudentDtoByStudentId(e.getStudentId());
            map.put("counsel", e);
            map.put("time",timeDto);
            map.put("student", studentDto);
            datalist.add(map);

        }
        return datalist;
    }

    public List<Map<String,Object>> findSuccessCounselByAdministratorIdService(int administratorId){
        List<Map<String,Object>> datalist = new ArrayList<>();
        List<InternshipCounselDto> counselList =internshipCounselStudentMapper.findSuccessCounselByAdministratorId(administratorId);
        for(InternshipCounselDto e : counselList){
            Map<String,Object> map = new HashMap<>();
            InternshipCounselTimeDto timeDto = internshipCounselAdministratorMapper.findCounselTimeByCounselTimeId(e.getCounselTimeId());
            StudentDto studentDto = internshipCounselStudentMapper.findStudentDtoByStudentId(e.getStudentId());
            Double studentEnrollSemester = internshipCounselStudentMapper.findGpa(studentDto.getId());
            InternshipCounselPlaceDto internshipChoiceCounselPlaceDto = internshipCounselAdministratorMapper.findCounselPlaceByCounselId(e.getId());
            DepartmentDto departmentDto = internshipCounselStudentMapper.findpartmentByMajorId(studentDto.getMajor());
            map.put("major", departmentDto);
            map.put("counsel", e);
            map.put("time",timeDto);
            map.put("student", studentDto);
            map.put("gpa",studentEnrollSemester);
            map.put("place",internshipChoiceCounselPlaceDto);
            datalist.add(map);

        }
        return datalist;
    }

    public List<StudentDto> findallStudentService(){
        return internshipCounselStudentMapper.findallStudent();
    }

    public void registerReviewService(InternshipCounselReviewDto internshipCounselReviewDto){
        internshipCounselStudentMapper.registerReview(internshipCounselReviewDto);
    }

    public Map<String,Object> selectCounselService(int counselId){
        Map<String,Object> datalist = new HashMap<>();
        InternshipCounselDto internshipCounselDto = internshipCounselStudentMapper.selectCounsel(counselId);
        InternshipCounselTimeDto internshipCounselTimeDto = internshipCounselAdministratorMapper.findCounselTimeByCounselTimeId(internshipCounselDto.getCounselTimeId());
        datalist.put("time", internshipCounselTimeDto);
        datalist.put("counsel",internshipCounselDto);
        return datalist;

    };

    public List<Map<String,Object>> searchService(String findCategory,String findProcess,LocalDateTime findStartTime,LocalDateTime findEndTime,int studentId){
        List<Map<String,Object>> dataList = new ArrayList<>();

        StudentDto studentDto =internshipCounselStudentMapper.findStudentDtoByStudentId(studentId);
        List<InternshipCounselDto> internshipCounselList = internshipCounselStudentMapper.searchCounselByStudentId(studentId,findCategory,findProcess,findStartTime,findEndTime);
        
       for(InternshipCounselDto e : internshipCounselList){
        Map<String,Object> map = new HashMap<>();
        InternshipCounselChangeReasonDto internshipCounselChangeReasonDto = internshipCounselAdministratorMapper.findCancelReasonByCancelId(e.getId());
        InternshipCounselTimeDto internshipCounselTimeDto = internshipCounselAdministratorMapper.findCounselTimeByCounselTimeId(e.getCounselTimeId());
        InternshipCounselPlaceDto internshipChoiceCounselPlaceDto = internshipCounselAdministratorMapper.findCounselPlaceByCounselId(e.getId());
        InternshipCounselResultDto internshipCounselResultDto =internshipCounselAdministratorMapper.findCounselResultByCounselId(e.getId());
        InternshipCounselReviewDto internshipCounselReviewDto = internshipCounselStudentMapper.findCounselReviewByCounselId(e.getId());
        AdministrationDto administrationDto = internshipCounselAdministratorMapper.findAdminInfo(internshipCounselTimeDto.getAdministratorId());
        map.put("review", internshipCounselReviewDto);
        map.put("result",internshipCounselResultDto);
        map.put("cancel", internshipCounselChangeReasonDto);
        map.put("time",internshipCounselTimeDto);
        map.put("counsel", e);
        map.put("student", studentDto);
        map.put("place",internshipChoiceCounselPlaceDto);
        map.put("admin",administrationDto);
        dataList.add(map);

       }
       return dataList;

    }
    
    public Map<String,Object> findStudentByStudentId(int studentId){
        StudentDto studentDto = internshipCounselStudentMapper.findStudentDtoByStudentId(studentId);
        Map<String,Object> map = new HashMap<>();
        map.put("student", studentDto);
        map.put("gpa",internshipCounselStudentMapper.findpartmentByMajorId(studentDto.getMajor()));
        map.put("major", internshipCounselStudentMapper.findpartmentByMajorId(studentDto.getMajor()));
        return map;
    }

   

}
