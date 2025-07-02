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

    // 기관별 실습만족도 점수 평균
    public List<Map<String, Object>> getAvgScore(){
        return ispStatisticsSqlMapper.getAvgScoreEachExRelation();
    }

    // 실습 모집 전공 순위
    public List<Map<String, Object>> getMajorRank(){
        return ispStatisticsSqlMapper.getMajorRank();
    }







    // ////////////

    // 총 등록된 실습 건수
    public int getTotalRecruitCount(){
        return ispStatisticsSqlMapper.getTotalRecruitCount();
    }

    // 승인 대기 중인 실습 건수
    public int getWaitingRecruitCount(){
        return ispStatisticsSqlMapper.getWaitingRecruitCount();
    }

    // 실습 종료 퍼센트
    public double getFinishedPercent(){
        return ispStatisticsSqlMapper.getFinishedPercent();
    }



}
