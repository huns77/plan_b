package com.choongang.univ.lifeedu.funding.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.lifeedu.funding.dto.LeFundingParticipantDto;

@Mapper
public interface LeFundingParticipantMapper {
    // 펀딩 참여 인원 리스트업
    public List<LeFundingParticipantDto> selectParticipantsByFundingId(int fundingId);
}
