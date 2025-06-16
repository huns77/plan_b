package com.choongang.univ.hospital.exrelation.mapper;

import com.choongang.univ.hospital.dto.HospPtDto;
import com.choongang.univ.hospital.dto.HospPTWithStudentDto;
import com.choongang.univ.hospital.dto.HospStdDetailDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface HospExRelSqlMapper {

    List<HospPtDto> selectWaitingHospPTList();

//    List<HospPTWithStudentDto> selectWaitingHospPTStudentList();

//    HospStdDetailDto selectStdDetailDtoResChartList(
//            @Param("stdId") int stdId);
//
//    HospStdDetailDto selectStdDetailDtoRegChartList(
//            @Param("stdId") int stdId);
}
