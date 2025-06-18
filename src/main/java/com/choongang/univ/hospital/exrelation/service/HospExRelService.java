package com.choongang.univ.hospital.exrelation.service;

import com.choongang.univ.hospital.dto.HospPtDetailDto;
import com.choongang.univ.hospital.dto.HospPtDto;
import com.choongang.univ.hospital.dto.HospPtWithStudentDto;

import java.util.List;

public interface HospExRelService {
    List<HospPtDto> getWaitingPTList();
    List<HospPtWithStudentDto> getWaitingAndTreatHospPtStudentList();

    List<HospPtWithStudentDto> getWaitingHospPtStudentList();

    List<HospPtDetailDto> getPersonalChart(int stdId);
    List<HospPtDetailDto> getPersonalSequence(String dateString);

    void enteringPt(int ptId);

    void waitingPt(int ptId);
}
