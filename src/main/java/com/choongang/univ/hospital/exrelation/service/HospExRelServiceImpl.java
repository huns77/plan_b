package com.choongang.univ.hospital.exrelation.service;

import com.choongang.univ.hospital.dto.HospPtDto;
import com.choongang.univ.hospital.dto.HospPTWithStudentDto;
import com.choongang.univ.hospital.exrelation.mapper.HospExRelSqlMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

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
    public List<HospPTWithStudentDto> getWaitingHospPTStudentList() {
//        return hospExRelSqlMapper.selectWaitingHospPTStudentList();
        return List.of();
    }
}
