package com.choongang.univ.job.reserve.mapper;

import java.time.LocalDate;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.job.reserve.dto.JobReservationViewDto;

@Mapper
public interface JobReserveAiSqlMapper {

    public List<JobReservationViewDto> getAvailableRoomsByDate(LocalDate reserveDate);

}
