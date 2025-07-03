package com.choongang.univ.lifeedu.funding.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.lifeedu.funding.dto.LeFundingParticipantDto;

@Mapper
public interface LeFundingParticipantMapper {
    // 펀딩 참여 인원 리스트업
    public List<LeFundingParticipantDto> selectParticipantsByFundingId(int fundingId);

    // 펀딩 참여자 수 조회
    public int selectParticipantCountByFundingId(int fundingId);

    // 로그인한 학생이 특정 펀딩에 참여했는지 여부
    public boolean isStudentParticipated(LeFundingParticipantDto dto);

    // 펀딩 참여 등록
    public void insertFundingParticipant(LeFundingParticipantDto dto);

    // 펀딩 참여 취소
    public void deleteFundingParticipant(LeFundingParticipantDto dto);

    // 펀딩 참여 취소
    public void deleteParticipation(@Param("fundingId") int fundingId, @Param("studentId") int studentId);

    // 내가 참여한 펀딩 리스트에서 날짜 조회
    public List<LeFundingParticipantDto> selectParticipatedFundingDetailList(@Param("relationId") int relationId);
}
