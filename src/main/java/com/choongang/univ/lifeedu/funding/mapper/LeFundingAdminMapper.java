package com.choongang.univ.lifeedu.funding.mapper;

import java.util.List;
import java.util.Map;

import com.choongang.univ.lifeedu.funding.dto.LeFundingDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface LeFundingAdminMapper {

    public List<LeFundingDto> selectFundingList(@Param("status") String status, @Param("keyword") String keyword);

    public LeFundingDto selectFundingDetail(@Param("id") int id);

    public int updateFundingStatus(@Param("id") int id, @Param("status") String status);

    public int deleteFunding(@Param("id") int id);

    public void updateApprovedToOpened();

    public void updateOpenedToClosed();

    public void updateClosedToSuccess();

    public void updateClosedToFail();

    public List<Map<String, Object>> countFundingByStatus();

    public int countTotalFunding();

    public List<Map<String, Object>> countFundingByMonth(@Param("month") String month);

    public List<Map<String, Object>> countFundingByCategory();

    public Map<String, Object> getFundingSuccessRate();

    // 특정 월의 전체 펀딩 수
    public int countTotalFundingByMonth(@Param("month") String month);

    // 특정 월의 펀딩 성공률
    public Map<String, Object> getFundingSuccessRateByMonth(@Param("month") String month);

    // 특정 월의 카테고리별 펀딩 수
    public List<Map<String, Object>> countFundingByCategoryByMonth(@Param("month") String month);

    // 특정 월의 상태별 펀딩 수
    public List<Map<String, Object>> countFundingByStatusByMonth(@Param("month") String month);
}
