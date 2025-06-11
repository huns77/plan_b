package com.choongang.univ.internship.isp.admin.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;

@Mapper
public interface IspAdminSqlMapper {

    // 기관목록 가져오기
    public List<InternshipExRelationDto> getExRelationInfoList();

}
