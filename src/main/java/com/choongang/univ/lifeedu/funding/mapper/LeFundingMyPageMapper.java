package com.choongang.univ.lifeedu.funding.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingDto;

@Mapper
public interface LeFundingMyPageMapper {

    // 릴레이션 아이디로 회원정보 조회(로그인세션 때문에)
    public LeStudentDto selectStudentByRelationId(@Param("relationId") int relationId);

    // 학생 ID로 회원 정보 조회
    // public List<LeStudentDto> selectStudentByStudentId(@Param("studentId") int studentId);

    // 🔍 내가 제안한 펀딩
    public List<LeFundingDto> selectProposedFundingList(@Param("relationId") int relationId);

    // 🔍 내가 참여한 펀딩
    public List<LeFundingDto> selectParticipatedFundingList(@Param("relationId") int relationId);

}
