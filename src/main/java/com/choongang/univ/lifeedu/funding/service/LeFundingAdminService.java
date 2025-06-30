package com.choongang.univ.lifeedu.funding.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
                    case "CURRICULUM": categoryLabel = "교육"; break;
                    case "WELFARE": categoryLabel = "복지/편의시설"; break;
                    case "SUPPORT": categoryLabel = "장비/물품지원"; break;
                    case "ETC": categoryLabel = "기타"; break;
                    default: categoryLabel = "기타"; break;
                }

                String statusLabel;
                switch (funding.getStatus()) {
                    case "SUBMITTED": statusLabel = "제출됨"; break;
                    case "APPROVED": statusLabel = "승인됨"; break;
                    case "REJECTED": statusLabel = "반려됨"; break;
                    case "OPENED": statusLabel = "오픈됨"; break;
                    case "CLOSED": statusLabel = "마감됨"; break;
                    default: statusLabel = "알 수 없음"; break;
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
}
