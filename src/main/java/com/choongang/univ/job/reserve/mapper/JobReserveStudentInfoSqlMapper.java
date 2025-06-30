package com.choongang.univ.job.reserve.mapper;

import java.time.LocalDate;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.job.reserve.dto.JobReservationViewDto;
import com.choongang.univ.job.reserve.dto.JobStudentInfoDto;
import com.choongang.univ.portal.dto.StudentDto;

@Mapper
public interface JobReserveStudentInfoSqlMapper {

    // 학생 정보 조회
    public StudentDto getStudentInfoById(int id);

    // 전체 예약 조회
    public List<JobReservationViewDto> getReservationInfo();

    // 학생 예약 정보조회
    public List<JobReservationViewDto> getReservationStudentInfo(int studentId);

    // 학생 예약일 기반 정보 조회

    // 학생 예약일 예약시간 기반 정보 조회

    // 학과명 가져오기
    public String getDepartmentNameById(int id);


    public JobReservationViewDto getReservationInfoByParams(JobReservationViewDto param);

    // 나의 가장 가까운 예약 - 마이페이지용
    public JobReservationViewDto getNearestReservation(@Param("studentId") int studentId);

    // 학생의 예약일자 조회
    public List<LocalDate> getReservedDatesForStudent(int stuendtId);

    // 학생의 해당 날짜에 대한 예약 기록조회
    public List<JobReservationViewDto> getReservationInfoByDate(    @Param("studentId") int studentId,@Param("reserveDate") LocalDate reserveDate);

    // 학생 학과 정보조회
    public JobStudentInfoDto getStudentInfoByStudentId(int studentId);

    // 예약 id기반 학생 정보 조회 - 취소 
    public JobReservationViewDto getReservationFullInfo(int id);

    // 월별 학생 예약 조회 0630
    public List<JobReservationViewDto> selectByUserAndDateRange(@Param("studentId") int studentId,
                                               @Param("startDate") String startDate,
                                               @Param("endDate") String endDate);
}
