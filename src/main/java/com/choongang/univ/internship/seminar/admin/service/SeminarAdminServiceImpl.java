package com.choongang.univ.internship.seminar.admin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.seminar.admin.mapper.SeminarAdminSqlMapper;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;

@Service
public class SeminarAdminServiceImpl {
    @Autowired
    private SeminarAdminSqlMapper seminarAdminSqlMapper;
    public List<InternshipSeminarDto> findSeminarByStatus(String status){
        
        List<InternshipSeminarDto> seminarList = seminarAdminSqlMapper.findSeminarByStatus(status);
        return seminarList;
    }
    public void updateSeminarStatus(String status, int id){
        seminarAdminSqlMapper.updateSeminarStatus(status, id);
        seminarAdminSqlMapper.seminarUpdatedAt(id);
    }
    public List<InternshipSeminarDto> findSeminarByStatusList(List<String> statusList){
        return seminarAdminSqlMapper.findSeminarByStatusList(statusList);
    }
}
