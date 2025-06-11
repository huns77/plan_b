package com.choongang.univ.internship.isp.exrelation.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.internship.isp.dto.IspRecruitDto;

@Mapper
public interface InternshipSqlMapper {

    // 실습모집글 등록
    public void createRecruitInfo(IspRecruitDto ispRecruitDto);


}
