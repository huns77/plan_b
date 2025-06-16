package com.choongang.univ.hospital.exrelation.service;

import com.choongang.univ.hospital.dto.HospPtDto;
import com.choongang.univ.hospital.dto.HospPTWithStudentDto;

import java.util.List;

public interface HospExRelService {
    List<HospPtDto> getWaitingPTList();
    List<HospPTWithStudentDto> getWaitingHospPTStudentList();
}
