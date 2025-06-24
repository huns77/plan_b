package com.choongang.univ.hospital.std.service;

import com.choongang.univ.hospital.dto.HospPtWithStudentDto;
import com.choongang.univ.hospital.dto.HospResDetailDto;
import com.choongang.univ.hospital.dto.HospResRequestDto;
import com.choongang.univ.portal.dto.StudentDto;

import java.util.List;

public interface HospStdService {
    List<HospResDetailDto> getReservationListForStudent();

    List<HospResDetailDto> getStudentReservation(int id);

    void removeStudentReservation(int id);

    List<HospPtWithStudentDto> getStudentChart(int id);

    void reservationStudent(HospResRequestDto hospResRequestDto);
}
