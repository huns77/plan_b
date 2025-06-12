package com.choongang.univ.internship.isp.professor.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.isp.professor.mapper.IspProfessorSqlMapper;
import com.choongang.univ.portal.dto.ProfessorDto;

@Service
public class IspProfessorServiceImpl {
    @Autowired
    private IspProfessorSqlMapper ispProfessorSqlMapper;

    // 교수 목록 최신순으로 다 가져오기
    public List<ProfessorDto> getProfList(){
        return ispProfessorSqlMapper.getProfList();
    }
}
