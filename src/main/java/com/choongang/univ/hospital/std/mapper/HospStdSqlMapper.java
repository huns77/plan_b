package com.choongang.univ.hospital.std.mapper;

import com.choongang.univ.hospital.dto.HospResDetailDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


@Mapper
public interface HospStdSqlMapper {
    List<HospResDetailDto> selectReservationListForStudent();


}
