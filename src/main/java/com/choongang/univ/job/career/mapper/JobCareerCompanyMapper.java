package com.choongang.univ.job.career.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.portal.dto.ExRelationDto;

@Mapper
public interface JobCareerCompanyMapper {

    public ExRelationDto findCompanyByAccountNameAndPassword(@Param("accountName") String accountName, @Param("password") String password);
}
