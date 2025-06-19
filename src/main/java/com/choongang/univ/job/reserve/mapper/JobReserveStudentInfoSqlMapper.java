package com.choongang.univ.job.reserve.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.job.reserve.dto.JobReservationViewDto;
import com.choongang.univ.portal.dto.StudentDto;

@Mapper
public interface JobReserveStudentInfoSqlMapper {

    // 학생 정보 조회
    public StudentDto getStudentInfoById(int id);

    public List<JobReservationViewDto> getReservationInfo();
}
