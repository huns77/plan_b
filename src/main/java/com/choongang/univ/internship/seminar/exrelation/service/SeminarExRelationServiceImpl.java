package com.choongang.univ.internship.seminar.exrelation.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.seminar.dto.InternshipCategoryDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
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

    public List<String> getReservedTimesByDate(String date){
        return seminarSqlMapper.getReservedTimesByDate(date);
    }
    public int findCountSeminarStudent(Integer id){
        return seminarSqlMapper.findCountSeminarStudent(id);
    }   
    public InternshipSeminarDto getSeminarById(int id){
        return seminarSqlMapper.getSeminarById(id);
    }
}
