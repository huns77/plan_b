package com.choongang.univ.job.reserve.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.job.reserve.dto.JobBuildingDto;

@Mapper
public interface JobReserveMapSqlMapper {

    public void updateCoordinates(JobBuildingDto jobBuildingDto);
    
}
