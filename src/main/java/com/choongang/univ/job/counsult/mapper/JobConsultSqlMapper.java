package com.choongang.univ.job.counsult.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.job.consult.dto.CounselRequestSaveDto;

@Mapper
public interface JobConsultSqlMapper {
    public void interestConsultSqlMapper(CounselRequestSaveDto counselRequestSaveDto);
}
