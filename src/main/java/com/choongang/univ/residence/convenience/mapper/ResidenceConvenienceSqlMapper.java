package com.choongang.univ.residence.convenience.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.residence.convenience.dto.ResidenceConvenienceDto;

@Mapper
public interface ResidenceConvenienceSqlMapper {
    public void uploadConvenience(@Param("adminId") int adminId, @Param("params") ResidenceConvenienceDto params);
}
