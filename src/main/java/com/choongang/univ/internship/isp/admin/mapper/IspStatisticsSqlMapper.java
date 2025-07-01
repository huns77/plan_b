package com.choongang.univ.internship.isp.admin.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface IspStatisticsSqlMapper {

    //////////////////// 통계

    // 기관별 실습모집글 개수
    public List<Map<String, Object>> getTotalRecruitCountEachExRelation();

    // 기관별 실습만족도 점수 평균
    public List<Map<String, Object>> getAvgScoreEachExRelation();

    // 실습학과 모집 순위
    public List<Map<String, Object>> getMajorRank();






    // 총 등록된 실습 건수
    public int getTotalRecruitCount();

    // 승인 대기 중인 실습 건수
    public int getWaitingRecruitCount();

    // 실습종료 퍼센트
    public double getFinishedPercent();


}
