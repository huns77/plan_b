package com.choongang.univ.lifeedu.funding.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Comparator;
import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingDto;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingAdminMapper;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingMapper;

@Service
public class LeFundingAdminService {

    @Autowired
    private LeFundingAdminMapper leFundingAdminMapper;
    @Autowired
    private LeFundingMapper leFundingMapper;

    public List<Map<String, Object>> getFundingList(String status, String keyword) {
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<LeFundingDto> fundingList = leFundingAdminMapper.selectFundingList(status, keyword);

        for (LeFundingDto funding : fundingList) {
            Map<String, Object> map = new HashMap<>();
            int participantCount = leFundingMapper.selectParticipantCountByFundingId(funding.getId());
            map.put("funding", funding);
            map.put("participantCount", participantCount);

            // 학생 이름 가져오기
            LeStudentDto student = leFundingMapper.findUserById(funding.getStudentId());
            map.put("studentName", student != null ? student.getName() : "이름없음");

            String categoryLabel;
            switch (funding.getCategory()) {
                case "CURRICULUM":
                    categoryLabel = "교육";
                    break;
                case "WELFARE":
                    categoryLabel = "복지/편의시설";
                    break;
                case "SUPPORT":
                    categoryLabel = "장비/물품지원";
                    break;
                case "ETC":
                    categoryLabel = "기타";
                    break;
                default:
                    categoryLabel = "기타";
                    break;
            }

            String statusLabel;
            switch (funding.getStatus()) {
                case "SUBMITTED":
                    statusLabel = "제출";
                    break;
                case "APPROVED":
                    statusLabel = "승인";
                    break;
                case "REJECTED":
                    statusLabel = "반려";
                    break;
                case "OPENED":
                    statusLabel = "오픈";
                    break;
                case "CLOSED":
                    statusLabel = "마감";
                    break;
                case "CLOSED_SUCCESS":
                    statusLabel = "펀딩 성공";
                    break;
                case "CLOSED_FAIL":
                    statusLabel = "펀딩 실패";
                    break;
                default:
                    statusLabel = "알 수 없음";
                    break;
            }

            map.put("statusLabel", statusLabel);
            map.put("categoryLabel", categoryLabel);

            resultList.add(map);
        }
        return resultList;
    }

    public LeFundingDto getFundingDetail(int id) {
        return leFundingAdminMapper.selectFundingDetail(id);
    }

    public int updateFundingStatus(int id, String status) {
        return leFundingAdminMapper.updateFundingStatus(id, status);
    }

    public int deleteFunding(int id) {
        return leFundingAdminMapper.deleteFunding(id);
    }

    public LeStudentDto getStudentById(int id) {
        return leFundingMapper.findUserById(id);
    }

    // 승인된 펀딩 중 오픈 날짜 지난 항목 자동 오픈 처리
    public void updateApprovedToOpened() {
        leFundingAdminMapper.updateApprovedToOpened();
    }

    // 오픈된 펀딩 중 마감 날짜 지난 항목 자동 마감 처리
    public void updateOpenedToClosed() {
        leFundingAdminMapper.updateOpenedToClosed();
    }

    // 마감된 펀딩 중 목표 인원 달성한 경우 성공 처리
    public void updateClosedToSuccess() {
        leFundingAdminMapper.updateClosedToSuccess();
    }

    // 마감된 펀딩 중 목표 인원 미달인 경우 실패 처리
    public void updateClosedToFail() {
        leFundingAdminMapper.updateClosedToFail();
    }

    // 펀딩 상태에 따른 개수 조회
    public List<Map<String, Object>> countFundingByStatus() {
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<Map<String, Object>> statusList = leFundingAdminMapper.countFundingByStatus();

        for (Map<String, Object> statusMap : statusList) {
            Map<String, Object> resultMap = new HashMap<>();
            String status = (String) statusMap.get("status");
            long count = (long) statusMap.get("count");

            String statusLabel;
            switch (status) {
                case "SUBMITTED":
                    statusLabel = "제출";
                    break;
                case "APPROVED":
                    statusLabel = "승인";
                    break;
                case "REJECTED":
                    statusLabel = "반려";
                    break;
                case "OPENED":
                    statusLabel = "오픈";
                    break;
                case "CLOSED":
                    statusLabel = "마감";
                    break;
                case "CLOSED_SUCCESS":
                    statusLabel = "펀딩 성공";
                    break;
                case "CLOSED_FAIL":
                    statusLabel = "펀딩 실패";
                    break;
                default:
                    statusLabel = "알 수 없음";
                    break;
            }

            resultMap.put("status", status);
            resultMap.put("statusLabel", statusLabel);
            resultMap.put("count", count);

            resultList.add(resultMap);
        }

        return resultList;
    }

    // 전체 펀딩 수
    public int countTotalFunding() {
        return leFundingAdminMapper.countTotalFunding();
    }

    // 선택된 월 기준 펀딩 수 조회
    public List<Map<String, Object>> countFundingByMonth(String month) {
        return leFundingAdminMapper.countFundingByMonth(month);
    }

    // 카테고리별 펀딩 수
    public List<Map<String, Object>> countFundingByCategory() {
        List<Map<String, Object>> resultList = leFundingAdminMapper.countFundingByCategoryByMonth(null);

        // 정렬 기준 정의
        Map<String, Integer> orderMap = Map.of(
            "CURRICULUM", 1,
            "SUPPORT", 2,
            "WELFARE", 3,
            "ETC", 4
        );

        // 정렬 수행
        resultList.sort(Comparator.comparingInt(
            m -> orderMap.getOrDefault((String) m.get("category"), 999)
        ));

        return resultList;
    }

    // 펀딩 성공률 계산
    public Map<String, Object> getFundingSuccessRate() {
        Map<String, Object> result = new HashMap<>();
        Map<String, Object> rawData = leFundingAdminMapper.getFundingSuccessRate();

        long successCount = (rawData.get("success_count") != null) ? (long) rawData.get("success_count") : 0L;
        long totalClosed = (rawData.get("total_closed") != null) ? (long) rawData.get("total_closed") : 0L;

        double successRate = 0.0;
        double failRate = 0.0;

        if (totalClosed > 0) {
            successRate = (double) successCount * 100.0 / totalClosed;
            failRate = 100.0 - successRate;
        }

        result.put("successRate", successRate);
        result.put("failRate", failRate);
        result.put("successCount", successCount);
        result.put("totalClosed", totalClosed);

        return result;
    }

    // 월별 전체 펀딩 수 조회
    public int countTotalFundingByMonth(String month) {
        return leFundingAdminMapper.countTotalFundingByMonth(month);
    }

    // 월별 펀딩 성공률 계산
    public Map<String, Object> getFundingSuccessRateByMonth(String month) {
        Map<String, Object> result = new HashMap<>();
        Map<String, Object> rawData = leFundingAdminMapper.getFundingSuccessRateByMonth(month);

        BigDecimal successCountDecimal = (rawData.get("success_count") != null)
            ? new BigDecimal(String.valueOf(rawData.get("success_count")))
            : BigDecimal.ZERO;
        BigDecimal totalClosedDecimal = (rawData.get("total_closed") != null)
            ? new BigDecimal(String.valueOf(rawData.get("total_closed")))
            : BigDecimal.ZERO;

        long successCount = successCountDecimal.longValue();
        long totalClosed = totalClosedDecimal.longValue();

        double successRate = 0.0;
        double failRate = 0.0;

        if (totalClosed > 0) {
            successRate = (double) successCount * 100.0 / totalClosed;
            failRate = 100.0 - successRate;
        }

        result.put("successRate", successRate);
        result.put("failRate", failRate);
        result.put("successCount", successCount);
        result.put("totalClosed", totalClosed);

        return result;
    }

    // 월별 카테고리별 펀딩 수 조회
    public List<Map<String, Object>> countFundingByCategoryByMonth(String month) {
        List<Map<String, Object>> resultList = leFundingAdminMapper.countFundingByCategoryByMonth(month);

        // 정렬 기준 정의
        Map<String, Integer> orderMap = Map.of(
            "CURRICULUM", 1,
            "SUPPORT", 2,
            "WELFARE", 3,
            "ETC", 4
        );

        // 정렬 수행
        resultList.sort(Comparator.comparingInt(
            m -> orderMap.getOrDefault((String) m.get("category"), 999)
        ));

        return resultList;
    }

    // 월별 상태별 펀딩 수 조회
   public List<Map<String, Object>> countFundingByStatusByMonth(String month) {
    List<Map<String, Object>> resultList = new ArrayList<>();
    List<Map<String, Object>> statusList = leFundingAdminMapper.countFundingByStatusByMonth(month);

    for (Map<String, Object> statusMap : statusList) {
        Map<String, Object> resultMap = new HashMap<>();
        String status = (String) statusMap.get("status");
        long count = (long) statusMap.get("count");

        String statusLabel;
        switch (status) {
            case "SUBMITTED":
                statusLabel = "제출";
                break;
            case "APPROVED":
                statusLabel = "승인";
                break;
            case "REJECTED":
                statusLabel = "반려";
                break;
            case "OPENED":
                statusLabel = "오픈";
                break;
            case "CLOSED":
                statusLabel = "마감";
                break;
            case "CLOSED_SUCCESS":
                statusLabel = "펀딩 성공";
                break;
            case "CLOSED_FAIL":
                statusLabel = "펀딩 실패";
                break;
            default:
                statusLabel = "알 수 없음";
                break;
        }

        resultMap.put("status", status);
        resultMap.put("statusLabel", statusLabel);
        resultMap.put("count", count);

        resultList.add(resultMap);
    }

    return resultList;
}
}
