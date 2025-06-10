package com.choongang.univ.lifeedu.funding.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingParticipantDto;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingMapper;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingParticipantMapper;

@Service
public class LeFundingParticipantService {

    @Autowired
    private LeFundingParticipantMapper leFundingParticipantMapper;
    @Autowired
    private LeFundingMapper leFundingMapper;

    // 펀딩참여자 불러오기
   public List<Map<String, Object>> getParticipantsByFundingId(int fundingId) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        // 1. 펀딩 ID로 참여자 리스트 가져오기
        List<LeFundingParticipantDto> leFundingParticipantDtoList = leFundingParticipantMapper.selectParticipantsByFundingId(fundingId);

        for (LeFundingParticipantDto leFundingParticipantDto : leFundingParticipantDtoList) {
            Map<String, Object> map = new HashMap<>();

            // 🔧 2. 참여자의 student_id를 통해 학생 정보 조회
            int studentId = leFundingParticipantDto.getStudentId();
            LeStudentDto leStudentDto = leFundingMapper.findUserById(studentId);

            // 3. Map에 담아서 리턴용 리스트에 추가
            map.put("leFundingParticipantDto", leFundingParticipantDto);
            map.put("leStudentDto", leStudentDto);

            dataList.add(map);
        }

        return dataList;
    }
}