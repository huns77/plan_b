package com.choongang.univ.hospital.exrelation.service;

import com.choongang.univ.hospital.dto.HospPtDetailDto;
import com.choongang.univ.hospital.dto.HospPtDto;
import com.choongang.univ.hospital.dto.HospPtWithStudentDto;
import com.choongang.univ.hospital.dto.HospResWithStudentDto;
import com.choongang.univ.hospital.exrelation.mapper.HospExRelSqlMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class HospExRelServiceImpl implements  HospExRelService{

    private final HospExRelSqlMapper hospExRelSqlMapper;

    @Override
    public List<HospPtDto> getWaitingPTList() {
        return hospExRelSqlMapper.selectWaitingHospPTList();
    }

    @Override
    public List<HospPtWithStudentDto> getWaitingAndTreatHospPtStudentList() {
        return hospExRelSqlMapper.selectWaitingAndTreatHospPTStudentList();
    }

    @Override
    public List<HospPtWithStudentDto> getWaitingHospPtStudentList() {
        return hospExRelSqlMapper.selectWaitingHospPTStudentList();
    }

    @Override
    public List<HospPtDetailDto> getPersonalChart(int stdId) {
        return hospExRelSqlMapper.selectPersonalChart(stdId);
    }

    @Override
    public List<HospPtDetailDto> getPersonalSequence(String dateString) {
        LocalDate date = LocalDate.parse(dateString);
        return hospExRelSqlMapper.selectPersonalSequence(date);
    }

    @Override
    public List<HospResWithStudentDto> getReservationList(String dateString) {
        LocalDate date = LocalDate.parse(dateString);
        return hospExRelSqlMapper.selectReservationList(date);
    }

    @Override
    public void enteringPt(int ptId) {
        hospExRelSqlMapper.updatePtEntering(ptId);
    }

    @Override
    public void waitingPt(int ptId) {
        hospExRelSqlMapper.updatePtWaiting(ptId);
    }
}
