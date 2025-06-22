package com.choongang.univ.internship.seminar.exrelation.service;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
import com.choongang.univ.internship.seminar.dto.InternshipCategoryDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDeleteDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarTempDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarUpdateDto;
import com.choongang.univ.internship.seminar.dto.SeminarReivewWithSeminarDto;
import com.choongang.univ.internship.seminar.exrelation.mapper.SeminarSqlMapper;


@Service
public class SeminarExRelationServiceImpl {
    @Autowired
    private SeminarSqlMapper seminarSqlMapper;


    public void addSeminar(InternshipSeminarDto internshipSeminarDto){
        seminarSqlMapper.createSeminar(internshipSeminarDto);
    }

    public List<InternshipCategoryDto> findCategory(){
        return seminarSqlMapper.findCategory();
    }
    // 기관별 세미나 목록 리스트
    public List<InternshipSeminarDto> findSeminarByagencyId(int agencyId){
        List<InternshipSeminarDto> list = seminarSqlMapper.findSeminarByagencyId(agencyId);
        return list;
    }

    public List<Map<String, Object>> getReservedTimeWithOwner(String date){
        return seminarSqlMapper.getReservedTimeWithOwner(date);
    }
    public int findCountSeminarStudent(Integer id){
        return seminarSqlMapper.findCountSeminarStudent(id);
    }   
    public InternshipSeminarDto getSeminarById(int id){
        return seminarSqlMapper.getSeminarById(id);
    }
    public void updateSeminar(InternshipSeminarTempDto internshipSeminarTempDto){
        seminarSqlMapper.updateSeminar(internshipSeminarTempDto);
    }
    public void insertSeminarUpdate(InternshipSeminarUpdateDto internshipSeminarUpdateDto){
        seminarSqlMapper.insertSeminarUpdate(internshipSeminarUpdateDto);
    }
    public boolean getUpdateTemp(int seminarTempId){
        if (seminarTempId == 0) return false; // id가 유효하지 않으면 무시
        return seminarSqlMapper.getUpdateTemp(seminarTempId) >= 1;
    }

    public InternshipSeminarDto selectById(int id){
        return seminarSqlMapper.selectById(id);
    }
    public InternshipExRelationDto selectByAgencyId(int agencyId){
        return seminarSqlMapper.selectByAgencyId(agencyId);
    } 
    public void updateStatusToDelete(int seminarId){
        seminarSqlMapper.updateStatusToDelete(seminarId);
    }
    public void addDeleteTable(InternshipSeminarDeleteDto internshipSeminarDeleteDto){
        seminarSqlMapper.addDeleteTable(internshipSeminarDeleteDto);
    }
    public void cancelDelete(String seminarId){
        seminarSqlMapper.cancelDelete(seminarId);
    }
    public List<SeminarReivewWithSeminarDto> findReviewListByAgencyId(int agencyId){
        return seminarSqlMapper.findReviewListByAgencyId(agencyId);
    }

    public List<Map<String,Object>> getAllRequestList(int agencyid){
        return seminarSqlMapper.getAllRequestList(agencyid);
    }
}
