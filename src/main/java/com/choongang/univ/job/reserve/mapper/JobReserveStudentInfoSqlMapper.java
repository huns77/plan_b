package com.choongang.univ.job.reserve.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.job.reserve.dto.JobReservationViewDto;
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

}
