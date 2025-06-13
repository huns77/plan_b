package com.choongang.univ.hospital.exrelation.mapper;

import com.choongang.univ.hospital.dto.HospPTDto;
import com.choongang.univ.hospital.dto.HospPTWithStudentDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface HospExRelSqlMapper {

    List<HospPTDto> selectWaitingHospPTList();

    List<HospPTWithStudentDto> selectWaitingHospPTStudentList();
}
