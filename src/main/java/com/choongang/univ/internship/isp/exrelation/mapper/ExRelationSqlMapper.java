package com.choongang.univ.internship.isp.exrelation.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;

@Mapper
public interface ExRelationSqlMapper {

    // 외부업체 정보등록
    public void registerExRelationInfo(InternshipExRelationDto internshipExRelationDto);

    // 외부업체 정보 불러오기
    public InternshipExRelationDto getMyExRelationInfoByExRelationId(@Param("id") int id);

    // 외부업체 정보 수정
    public void updateMyExRelationInfoByExRelationId(InternshipExRelationDto internshipExRelationDto);

    // 정보 입력했는지 int로 확인
    public int confirmMyInfoByExRelationId(@Param("exRelationId") int exRelationId);

}
