package com.choongang.univ.lifeedu.funding.service;

import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingRejectionReasonDto;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingMapper;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingRejectionReasonMapper;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class LeFundingRejectionReasonService {

    @Autowired
    private LeFundingRejectionReasonMapper leFundingRejectionReasonMapper;
    @Autowired
    private LeFundingMapper leFundingMapper;

    public List<Map<String, Object>> getRejectionReasonListByRelationId(int relationId) {
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<LeFundingRejectionReasonDto> reasonList = leFundingRejectionReasonMapper.selectRejectionReasonByRelationId(relationId);

        for (LeFundingRejectionReasonDto reason : reasonList) {
            Map<String, Object> map = new HashMap<>();
            LeStudentDto leStudentDto = leFundingMapper.findUserById(reason.getStudentId());
            map.put("id", reason.getId());
            map.put("fundingId", reason.getFundingId());
            map.put("studentName", leStudentDto != null ? leStudentDto.getName() : "이름없음");
            map.put("reason", reason.getReason());
            map.put("createdAt", reason.getCreatedAt());
            resultList.add(map);
        }
        return resultList;
    }

    public int insertRejectionReason(LeFundingRejectionReasonDto leFundingRejectionReasonDto) {
        return leFundingRejectionReasonMapper.insertRejectionReason(leFundingRejectionReasonDto);
    }

    public LeFundingRejectionReasonDto getRejectionReasonByFundingId(int fundingId) {
        return leFundingRejectionReasonMapper.selectRejectionReasonByFundingId(fundingId);
    }
}
