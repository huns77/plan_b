package com.choongang.univ.internship.isp.professor.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.portal.dto.ProfessorDto;

@Mapper
public interface IspProfessorSqlMapper {

    // 교수목록 최신순으로 다 가져오기
    public List<ProfessorDto> getProfList();


    
}
