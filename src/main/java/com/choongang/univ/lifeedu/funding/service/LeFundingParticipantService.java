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
import com.choongang.univ.lifeedu.funding.mapper.LeFundingParticipantMapper;

@Service
public class LeFundingParticipantService {

    @Autowired
    private LeFundingParticipantMapper leFundingParticipantMapper;

    //펀딩 참여자 리스트업
    public List<Map<String, Object>> etParticipantsByFundingId(int fundingId) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeFundingParticipantDto> fundingParticipantDtoList = leFundingParticipantMapper.selectParticipantsByFundingId(fundingId);
        for(LeFundingParticipantDto fundingParticipantDto : fundingParticipantDtoList) {
            Map<String, Object> map = new HashMap<>();
            LeStudentDto leStudentDto = 
        }
    }
}-->