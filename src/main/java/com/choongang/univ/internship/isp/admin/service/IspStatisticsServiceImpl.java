package com.choongang.univ.internship.isp.admin.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.isp.admin.mapper.IspStatisticsSqlMapper;

@Service
public class IspStatisticsServiceImpl {
    @Autowired
    private IspStatisticsSqlMapper ispStatisticsSqlMapper;

    // 실습업체별 실습모집공고글 개수
    public List<Map<String, Object>> getTotalRecruitCountEachExRelation(){
        return ispStatisticsSqlMapper.getTotalRecruitCountEachExRelation();
    }



}
