package com.choongang.univ.lifeedu.funding.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;

import com.choongang.univ.lifeedu.funding.dto.LeFundingDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingParticipantDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingRejectionReasonDto;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingMapper;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingMyPageMapper;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingParticipantMapper;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingRejectionReasonMapper;

@Service
public class LeFundingMyPageService {

    @Autowired
    private LeFundingMyPageMapper leFundingMyPageMapper;
    @Autowired
    private LeFundingMapper leFundingMapper;
    @Autowired
    private LeFundingRejectionReasonMapper leFundingRejectionReasonMapper;
    @Autowired
    private LeFundingParticipantMapper leFundingParticipantMapper;

    // 🔍 학생 기본 정보 조회 (relationId 사용)
    public LeStudentDto getStudentByRelationId(int relationId) {
        return leFundingMyPageMapper.selectStudentByRelationId(relationId);
    }

    // 🔍 내가 제안한 펀딩
    public List<Map<String, Object>> getFundingListByRelationId(int relationId) {
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<LeFundingDto> fundingList = leFundingMyPageMapper.selectProposedFundingList(relationId);

        for (LeFundingDto funding : fundingList) {
            Map<String, Object> map = new HashMap<>();
            int participantCount = leFundingMapper.selectParticipantCountByFundingId(funding.getId());
            LeStudentDto leStudentDto = leFundingMapper.findUserById(funding.getStudentId());

            map.put("funding", funding);
            map.put("participantCount", participantCount);
            map.put("studentName", leStudentDto != null ? leStudentDto.getName() : "이름없음");

            // 카테고리 라벨 처리
            String category = funding.getCategory();
            String categoryLabel = switch (category) {
                case "CURRICULUM" -> "교육";
                case "WELFARE" -> "복지/편의시설";
                case "SUPPORT" -> "장비/물품지원";
                case "ETC" -> "기타";
                default -> "기타";
            };
            map.put("categoryLabel", categoryLabel);

            // 상태 라벨 처리
            String status = funding.getStatus();
            String statusLabel = switch (status) {
                case "SUBMITTED" -> "제출됨";
                case "APPROVED" -> "승인됨";
                case "REJECTED" -> "반려됨";
                case "OPENED" -> "오픈됨";
                case "CLOSED" -> "마감됨";
                default -> "알 수 없음";
            };
            map.put("statusLabel", statusLabel);

            // ✅ 반려 상태일 때만 반려사유 조회 및 추가
            if ("REJECTED".equals(status)) {
                LeFundingRejectionReasonDto reasonDto = leFundingRejectionReasonMapper
                        .selectRejectionReasonByFundingId(funding.getId());
                String rejectionReason = reasonDto != null ? reasonDto.getReason() : "사유 없음";
                map.put("rejectionReason", rejectionReason);
            }

            resultList.add(map);
        }
        return resultList;
    }

    // 🔍 내가 참여한 펀딩
    public List<Map<String, Object>> getParticipatedFundingList(int relationId) {
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<LeFundingDto> fundingList = leFundingMyPageMapper.selectParticipatedFundingList(relationId);

        List<LeFundingParticipantDto> participatedList = leFundingParticipantMapper
                .selectParticipatedFundingDetailList(relationId);

        for (LeFundingDto funding : fundingList) {
            Map<String, Object> map = new HashMap<>();

            int participantCount = leFundingMapper.selectParticipantCountByFundingId(funding.getId());
            LeStudentDto leStudentDto = leFundingMapper.findUserById(funding.getStudentId());

            String participatedAt = participatedList.stream()
                    .filter(p -> p.getFundingId() == funding.getId())
                    .map(p -> p.getParticipatedAt() != null ? p.getParticipatedAt().toString() : null)
                    .findFirst()
                    .orElse(null);
            map.put("participatedAt", participatedAt);

            map.put("funding", funding);
            map.put("participantCount", participantCount);
            map.put("studentName", leStudentDto != null ? leStudentDto.getName() : "이름없음");
            String category = funding.getCategory();
            String categoryLabel;
            switch (category) {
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
            String status = funding.getStatus();
            String statusLabel;

            switch (status) {
                case "SUBMITTED":
                    statusLabel = "제출됨";
                    break;
                case "APPROVED":
                    statusLabel = "승인됨";
                    break;
                case "REJECTED":
                    statusLabel = "반려됨";
                    break;
                case "OPENED":
                    statusLabel = "오픈됨";
                    break;
                case "CLOSED":
                    statusLabel = "마감됨";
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

    // // 내가 작성한 펀딩 댓글
    // public List<Map<String, Object>> getMyFundingComments(int relationId) {
    // List<Map<String, Object>> resultList = new ArrayList<>();
    // List<LeFundingCommentDto> commentList =
    // leFundingCommentMapper.selectMyFundingComments(relationId);
    // for (LeFundingCommentDto comment : commentList) {
    // Map<String, Object> map = new HashMap<>();
    // map.put(null, dataList)

    // }
    // return resultList;
    // }

    // // 내가 작성한 Q&A (
    // public List<Map<String, Object>> getMyFundingQna(int relationId) {
    // List<Map<String, Object>> resultList = new ArrayList<>();
    // List<Map<String, Object>> dataList =
    // leFundingMyPageMapper.selectMyFundingQna(relationId);
    // for (Map<String, Object> item : dataList) {
    // Map<String, Object> map = new HashMap<>(item);
    // resultList.add(map);
    // }
    // return resultList;
    // }

    // 🔍 알림 신청한 펀딩
    // public List<Map<String, Object>> getSubscribedFundingList(int studentId) {
    // List<Map<String, Object>> resultList = new ArrayList<>();
    // List<LeFundingDto> fundingList =
    // leFundingMyPageMapper.selectSubscribedFundingList(studentId);

    // for (LeFundingDto funding : fundingList) {
    // Map<String, Object> map = new HashMap<>();
    // int participantCount =
    // leFundingMapper.selectParticipantCountByFundingId(funding.getId());
    // LeStudentDto leStudentDto =
    // leFundingMapper.findUserById(funding.getStudentId());
    // map.put("funding", funding);
    // map.put("participantCount", participantCount);
    // map.put("studentName", leStudentDto != null ? leStudentDto.getName() :
    // "이름없음");
    // resultList.add(map);
    // }
    // return resultList;
    // }

    // 🔍 알림 발송 내역
    // public List<Map<String, Object>> getFundingAlarmLogs(int studentId) {
    // List<Map<String, Object>> rawList =
    // leFundingMyPageMapper.selectFundingAlarmLogs(studentId);
    // List<Map<String, Object>> resultList = new ArrayList<>();
    // for (Map<String, Object> item : rawList) {
    // Map<String, Object> map = new HashMap<>(item);
    // resultList.add(map);
    // }
    // return resultList;
    // }

}
