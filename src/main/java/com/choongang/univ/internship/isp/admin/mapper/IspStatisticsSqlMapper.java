package com.choongang.univ.internship.isp.admin.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface IspStatisticsSqlMapper {

    // 기관별 실습모집글 개수
    public List<Map<String, Object>> getTotalRecruitCountEachExRelation();


}
