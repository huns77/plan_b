package com.choongang.univ.internship.isp.exrelation.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.internship.isp.dto.IspRecruitDto;

@Mapper
public interface InternshipSqlMapper {

    // 실습모집글 등록
    public void createRecruitInfo(IspRecruitDto ispRecruitDto);

    // 실습모집글 리스트 가져오기
    public List<IspRecruitDto> getMyRecruitByExRelationId(@Param("exRelationId") int exRelationId);

}
