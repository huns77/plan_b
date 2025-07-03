package com.choongang.univ.lifeedu.funding.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingDto;

@Mapper
public interface LeFundingMapper {
    // 학생 정보 가져오기
    public LeStudentDto findUserById(int id);

    // 최근 등록된 펀딩 리스트 조회
    public List<LeFundingDto> selectRecentFundingList();

    // 참여자 수 기준 상위 3개 인기 펀딩 조회
    public List<LeFundingDto> selectTop3PopularFunding();

    // 오픈 예정 펀딩 리스트 조회
    public List<LeFundingDto> selectUpcomingFundingList();

    // 특정 펀딩의 참여자 수 조회
    public int selectParticipantCountByFundingId(int fundingId);

    // 키워드(제목 등)로 펀딩 검색
  // ✅ 수정된 방식
    public List<LeFundingDto> selectFundingListByKeyword(Map<String, Object> params);

    // 특정 펀딩 상세 정보 조회
    public LeFundingDto selectFundingDetailById(int id);

    // 특정 학생이 등록한 펀딩 리스트 조회
    public List<LeFundingDto> selectFundingListByStudentId(int studentId);

    // 펀딩 만들기 (등록)
    public void insertFunding(LeFundingDto leFundingDto);

    // 종료 된 펀딩 리스트 조회
    public List<LeFundingDto> selectClosedFundingList();

    public void updateFundingStatus(int id, String status);

    public void updateParticipantCount(int fundingId, int participantCount);

    // 펀딩 수정
    public int updateFundingById (LeFundingDto leFundingDto);
}
