package com.choongang.univ.job.reserve.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.job.reserve.dto.JobPaySelectDto;

@Mapper
public interface JobPaymentSqlMapper {

    public void insertReservation(JobPaySelectDto JobPaySelectDto);

    public int getLastInsertId();

    public JobPaySelectDto getReservationById(int id);
    
    public void updateStatus(@Param("id") int id, @Param("status") String status);    
}
