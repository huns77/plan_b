package com.choongang.univ.job.reserve.mapper;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.job.reserve.dto.JobBuildingDto;
import com.choongang.univ.job.reserve.dto.JobCollegeDto;
import com.choongang.univ.job.reserve.dto.JobLectureReserveDto;
import com.choongang.univ.job.reserve.dto.JobRoomDto;
import com.choongang.univ.job.reserve.dto.JobRoomFullDto;
import com.choongang.univ.job.reserve.dto.JobRoomImageDto;

@Mapper
public interface JobResereveAdminSqlMapper {

    public void markAsRefunded(int id);

    /* 대시보드 */
    // 총 예약건수
    public int countReserve();

    public int sumReserve();

    public int getMonthSumReserve(@Param("startDate") LocalDate startDate,@Param("endDate") LocalDate endDate);

    /* 강의실 관련 */

    // 단과대 카테고리 가져오기
    public List<JobCollegeDto> findAllColleges();

    // 단과대기반 건물찾기
    public List<JobBuildingDto> selectBuildingsByCollegeId(int collegeId);

    // 건물 기반 단과대명 찾기
    public String selectCollegeNameByBuildingId(int buildingId);

    // 강의실 정보 입력
    public void insertRoom(JobRoomDto jobRoomDto);

    // 강의실 이미지 등록
    public void updateRoomImage(JobRoomDto jobRoomDto);

    // 강의실  상세 이미지 입력
    public void insertRoomImage(JobRoomImageDto jobRoomImageDto);

    // 건물 검색 카테고리 단과대id로 건물찾기
    public List<JobBuildingDto> getBuildingByCollegeId(int collegeId);

    // 강의실 검색 카테고리 건물id로 강의실찾기
    public List<JobRoomDto> getRoomsByBuildingMapper(int buildingId);

    // selectList
    public List<Map<String,Object>> selectRoomWithBuilding(Map<String, Object> params);

    // 타임리프로 가져올 기본 강의실 정보
    public List<Map<String,Object>> roomListAndBuildingName();

    // 강의실 정보 가져오기
    public JobRoomDto getRoomDto(int id);

    // 건물정보기반 단과대 찾기
    public int getCollegeId(int id);

    // 강의실정보 수정
    public void updateRoomDto(JobRoomDto jobRoomDto);

    // room 삭제(상태변경)
    public int softDeleteRoom(int roomId);

    // 해당 강의실 예약 자동취소
    public int cancelReservationsByRoomId(int roomId);


    /* 예약 관련 */ 

    public JobRoomFullDto getRoomFullInfo(int id);
    
    // 예약자 전체조회
    public List<JobLectureReserveDto> selectAllReservation();

    // 예약 취소 요청: 학생의 승인대기 - 예약번호로
    public void cancelReservation(int id);

    // 예약 취소 확정 - 예약번호로
    public void cancelReservationGrant(int id);

    // 예약 강의실 정보
    public List<JobRoomFullDto> getRoomFullList();

    // 예약 강의실 필터 정보
    public List<JobRoomFullDto> getRoomFilterFullList(Map<String, Object> params);
}


