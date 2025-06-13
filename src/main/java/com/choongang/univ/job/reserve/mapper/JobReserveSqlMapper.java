package com.choongang.univ.job.reserve.mapper;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface JobReserveSqlMapper {

    // 예약 일정 기반으로 예약 시간 조회 
    public List<LocalTime> getReservedTimes(@Param("roomId") int roomId, @Param("date") LocalDate date);

    public void testRecord(@Param("date")LocalDate date,@Param("time") LocalTime time );

}
