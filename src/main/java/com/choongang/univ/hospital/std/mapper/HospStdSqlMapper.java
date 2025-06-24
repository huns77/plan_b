package com.choongang.univ.hospital.std.mapper;

import com.choongang.univ.hospital.dto.HospPtWithStudentDto;
import com.choongang.univ.hospital.dto.HospResDetailDto;
import com.choongang.univ.hospital.dto.HospResDto;
import com.choongang.univ.hospital.dto.HospResTimeDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface HospStdSqlMapper {
    List<HospResDetailDto> selectReservationListForStudent();

    List<HospResDetailDto> selectStudentReservation(@Param("id") int id);

    void deleteStudentReservation(@Param("id") int id);

    List<HospPtWithStudentDto> selectStudentChart(@Param("id") int id);

    HospResTimeDto selectHospResTimeDto(HospResTimeDto hospResTimeDto);

    void insertHospResForReservation(HospResDto hospResDto);
}
