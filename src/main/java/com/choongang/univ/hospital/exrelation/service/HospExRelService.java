package com.choongang.univ.hospital.exrelation.service;

import com.choongang.univ.hospital.dto.HospPTDto;
import com.choongang.univ.hospital.dto.HospPTWithStudentDto;

import java.util.List;

public interface HospExRelService {
    List<HospPTDto> getWaitingPTList();
    List<HospPTWithStudentDto> getWaitingHospPTStudentList();
}
