package com.choongang.univ.job.reserve.mapper;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.job.reserve.dto.JobBuildingDto;
import com.choongang.univ.job.reserve.dto.JobLectureReserveDto;
import com.choongang.univ.job.reserve.dto.JobPaySelectDto;
import com.choongang.univ.job.reserve.dto.JobRoomDto;
import com.choongang.univ.job.reserve.dto.ReservationCheckDto;

@Mapper
public interface JobReserveSqlMapper {

    // 강의실 선택정보 임시저장
    public void insertPreReserve(JobPaySelectDto jobPaySelectDto);

    // 선택정보 임시저장 - tid 저장
    public void updateTidById(@Param("id") int id, @Param("tid") String tid);

    public int updateStatusToSuccess(@Param("id") int id);

    public int getFacilityFee(int id);

    // 예약 일정 기반으로 예약 시간 조회 
    public List<LocalTime> getReservedTimes(@Param("roomId") int roomId, @Param("date") LocalDate date);

    // 예약 등록 확인용 테스트코드 - 제출시 삭제
    public void testRecord(@Param("date")LocalDate date,@Param("time") LocalTime time );

    // 강의실 정보 가져오기
    public JobRoomDto getRoomDto(int id);

    // 강의실에 대한 건물Dto , room의 buildingId로 부터 찾기
    public JobBuildingDto getBuildingDto(int id);

    // 단과대명 byBuilding
    public String getCollegeDto(int id);

    // 강의실의 상세이미지
    public List<String> getImgLink(int roomId);

    // 강의실 예약 등록
    public void lectureReserve(JobLectureReserveDto jobLectureReserveDto);

    // 학생의 예약정보 확인 - 해당날짜에 대해 예약이 있나, 취소대기 포함
    public int countReservationByUser(ReservationCheckDto reservationCheckDto);

    

}
