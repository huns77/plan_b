package com.choongang.univ.internship.isp.exrelation.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
import com.choongang.univ.internship.isp.dto.IspRecruitDto;

@Mapper
public interface InternshipSqlMapper {

    // 실습모집글 등록
    public void createRecruitInfo(IspRecruitDto ispRecruitDto);

    // 실습모집글 리스트 가져오기
    public List<IspRecruitDto> getMyRecruitByExRelationId(@Param("exRelationId") int exRelationId);

    // 아이디로 실습글 가져오기
    public IspRecruitDto getRecruitInfoById(@Param("id") int id);

    // 아이디로 기관 정보 가져오기
    public InternshipExRelationDto getExRelationInfoById (@Param("exRelationId") int exRelationId);

}
