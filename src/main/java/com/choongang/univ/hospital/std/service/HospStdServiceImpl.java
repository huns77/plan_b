package com.choongang.univ.hospital.std.service;

import com.choongang.univ.hospital.dto.*;
import com.choongang.univ.hospital.std.mapper.HospStdSqlMapper;
import com.choongang.univ.portal.dto.StudentDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class HospStdServiceImpl implements  HospStdService{

    private final HospStdSqlMapper hospStdSqlMapper;

    @Override
    public List<HospResDetailDto> getReservationListForStudent() {
        return hospStdSqlMapper.selectReservationListForStudent();
    }

    @Override
    public List<HospResDetailDto> getStudentReservation(int id) {
//        System.out.println("id = " + id);
        return hospStdSqlMapper.selectStudentReservation(id);
    }

    @Override
    public void reservationStudent(HospResRequestDto hospResRequestDto) {
//        System.out.println("hospResRequestDto = " + hospResRequestDto);

        HospResTimeDto hospResTimeDto = new HospResTimeDto();
        hospResTimeDto.setDate(LocalDate.parse(hospResRequestDto.getDate()));
        hospResTimeDto.setTime(LocalTime.parse(hospResRequestDto.getTime()));
        hospResTimeDto = hospStdSqlMapper.selectHospResTimeDto(hospResTimeDto);

//        System.out.println("hospResTimeDto = " + hospResTimeDto);
        
        HospResDto hospResDto = new HospResDto();
        hospResDto.setStdId(hospResRequestDto.getStdId());
        hospResDto.setComment(hospResRequestDto.getSymptom());
        hospResDto.setTimeId(hospResTimeDto.getId());

        hospStdSqlMapper.insertHospResForReservation(hospResDto);
    }

    @Override
    public void removeStudentReservation(int id) {
        hospStdSqlMapper.deleteStudentReservation(id);
    }



    @Override
    public List<HospPtWithStudentDto> getStudentChart(int id) {
        return hospStdSqlMapper.selectStudentChart(id);
    }
}
